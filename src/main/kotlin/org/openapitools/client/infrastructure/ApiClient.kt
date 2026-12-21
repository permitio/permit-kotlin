package org.openapitools.client.infrastructure

import com.squareup.moshi.adapter
import okhttp3.FormBody
import okhttp3.Headers.Companion.toHeaders
import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.ResponseBody
import java.io.File
import java.net.URLConnection
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.OffsetDateTime

open class ApiClient(
    val baseUrl: String,
    val client: OkHttpClient = defaultClient,
) {
    companion object {
        protected const val CONTENT_TYPE = "Content-Type"
        protected const val ACCEPT = "Accept"
        protected const val AUTHORIZATION = "Authorization"
        protected const val JSON_MEDIA_TYPE = "application/json"
        protected const val FORM_DATA_MEDIA_TYPE = "multipart/form-data"
        protected const val FORM_URL_ENC_MEDIA_TYPE = "application/x-www-form-urlencoded"
        protected const val XML_MEDIA_TYPE = "application/xml"

        val apiKey: MutableMap<String, String> = mutableMapOf()
        val apiKeyPrefix: MutableMap<String, String> = mutableMapOf()
        var username: String? = null
        var password: String? = null

        @Volatile
        var accessToken: String? = null

        // Generated API clients and consumers reference this public property by name.
        @Suppress("ktlint:standard:property-naming")
        const val baseUrlKey = "org.openapitools.client.baseUrl"

        @JvmStatic
        val defaultClient: OkHttpClient by lazy {
            builder.build()
        }

        @JvmStatic
        val builder: OkHttpClient.Builder = OkHttpClient.Builder()
    }

    /** Encode one identifier without allowing OkHttp to collapse it into a different route. */
    protected fun encodeURIComponent(uriComponent: String): String {
        require(uriComponent.isNotBlank() && uriComponent != "." && uriComponent != "..") {
            "Path identifiers must be nonempty and cannot be dot segments"
        }
        val origin = HttpUrl.Builder().scheme("https").host("localhost")
        return origin
            .addPathSegment(uriComponent)
            .build()
            .encodedPathSegments
            .single()
    }

    /**
     * Guess Content-Type header from the given file (defaults to "application/octet-stream").
     *
     * @param file The given file
     * @return The guessed Content-Type
     */
    protected fun guessContentTypeFromFile(file: File): String {
        val contentType = URLConnection.guessContentTypeFromName(file.name)
        return contentType ?: "application/octet-stream"
    }

    @OptIn(ExperimentalStdlibApi::class)
    protected inline fun <reified T> requestBody(
        content: T,
        mediaType: String?,
    ): RequestBody =
        when {
            content is File -> {
                content.asRequestBody(
                    (mediaType ?: guessContentTypeFromFile(content)).toMediaTypeOrNull(),
                )
            }

            mediaType == FORM_DATA_MEDIA_TYPE -> {
                MultipartBody
                    .Builder()
                    .setType(MultipartBody.FORM)
                    .apply {
                        // content's type *must* be Map<String, PartConfig<*>>
                        @Suppress("UNCHECKED_CAST")
                        (content as Map<String, PartConfig<*>>).forEach { (name, part) ->
                            if (part.body is File) {
                                val partHeaders =
                                    part.headers.toMutableMap() +
                                        (
                                            "Content-Disposition" to
                                                "form-data; name=\"$name\"; filename=\"${part.body.name}\""
                                        )
                                val fileMediaType =
                                    guessContentTypeFromFile(
                                        part.body,
                                    ).toMediaTypeOrNull()
                                addPart(
                                    partHeaders.toHeaders(),
                                    part.body.asRequestBody(fileMediaType),
                                )
                            } else {
                                val partHeaders =
                                    part.headers.toMutableMap() +
                                        ("Content-Disposition" to "form-data; name=\"$name\"")
                                addPart(
                                    partHeaders.toHeaders(),
                                    parameterToString(part.body).toRequestBody(null),
                                )
                            }
                        }
                    }.build()
            }

            mediaType == FORM_URL_ENC_MEDIA_TYPE -> {
                FormBody
                    .Builder()
                    .apply {
                        // content's type *must* be Map<String, PartConfig<*>>
                        @Suppress("UNCHECKED_CAST")
                        (content as Map<String, PartConfig<*>>).forEach { (name, part) ->
                            add(name, parameterToString(part.body))
                        }
                    }.build()
            }

            mediaType == null ||
                (mediaType.startsWith("application/") && mediaType.endsWith("json")) -> {
                if (content == null) {
                    ByteArray(0).toRequestBody()
                } else {
                    Serializer.moshi
                        .adapter<T>()
                        .toJson(content)
                        .toRequestBody((mediaType ?: JSON_MEDIA_TYPE).toMediaTypeOrNull())
                }
            }

            mediaType == XML_MEDIA_TYPE -> {
                throw UnsupportedOperationException("xml not currently supported.")
            }

            else -> {
                throw UnsupportedOperationException(
                    "requestBody currently only supports JSON body and File body.",
                )
            }
        }

    @OptIn(ExperimentalStdlibApi::class)
    protected inline fun <reified T : Any?> responseBody(
        body: ResponseBody?,
        mediaType: String? = JSON_MEDIA_TYPE,
    ): T? {
        if (body == null || T::class == Unit::class) {
            return null
        }
        if (T::class.java == File::class.java) {
            val tempFile =
                java.nio.file.Files
                    .createTempFile(
                        "tmp.org.openapitools.client",
                        null,
                    ).toFile()
            tempFile.deleteOnExit()
            body.byteStream().use { inputStream ->
                tempFile.outputStream().use { tempFileOutputStream ->
                    inputStream.copyTo(tempFileOutputStream)
                }
            }
            return tempFile as T
        }
        val bodyContent = body.string()
        if (bodyContent.isEmpty()) {
            return null
        }
        return when {
            mediaType == null || (
                mediaType.startsWith(
                    "application/",
                ) && mediaType.endsWith("json")
            ) -> {
                Serializer.moshi.adapter<T>().fromJson(bodyContent)
            }

            else -> {
                throw UnsupportedOperationException(
                    "responseBody currently only supports JSON body.",
                )
            }
        }
    }

    protected fun <T> updateAuthParams(requestConfig: RequestConfig<T>) {
        if (requestConfig.headers.keys.none { it.equals(AUTHORIZATION, ignoreCase = true) }) {
            accessToken?.let { accessToken ->
                requestConfig.headers[AUTHORIZATION] = "Bearer $accessToken"
            }
        }
    }

    protected inline fun <reified I, reified T : Any?> request(
        requestConfig: RequestConfig<I>,
    ): ApiResponse<T?> {
        val httpUrl =
            baseUrl.toHttpUrlOrNull() ?: throw IllegalStateException("baseUrl is invalid.")

        // Keep credentials out of caller-owned request configs, including when reused.
        val headers = requestConfig.headers.toMutableMap()
        updateAuthParams(requestConfig.copy(headers = headers))

        val url =
            httpUrl
                .newBuilder()
                .addEncodedPathSegments(requestConfig.path.trimStart('/'))
                .apply {
                    requestConfig.query.forEach { query ->
                        query.value.forEach { queryValue ->
                            addQueryParameter(query.key, queryValue)
                        }
                    }
                }.build()

        if (requestConfig.body != null && headers[CONTENT_TYPE].isNullOrEmpty()) {
            headers[CONTENT_TYPE] = JSON_MEDIA_TYPE
        }
        if (headers[ACCEPT].isNullOrEmpty()) {
            headers[ACCEPT] = JSON_MEDIA_TYPE
        }
        val contentType = headers[CONTENT_TYPE]?.substringBefore(";")?.lowercase()

        val request =
            when (requestConfig.method) {
                RequestMethod.DELETE -> {
                    Request
                        .Builder()
                        .url(
                            url,
                        ).delete(requestBody(requestConfig.body, contentType))
                }

                RequestMethod.GET -> {
                    Request.Builder().url(url)
                }

                RequestMethod.HEAD -> {
                    Request.Builder().url(url).head()
                }

                RequestMethod.PATCH -> {
                    Request
                        .Builder()
                        .url(
                            url,
                        ).patch(requestBody(requestConfig.body, contentType))
                }

                RequestMethod.PUT -> {
                    Request
                        .Builder()
                        .url(
                            url,
                        ).put(requestBody(requestConfig.body, contentType))
                }

                RequestMethod.POST -> {
                    Request
                        .Builder()
                        .url(
                            url,
                        ).post(requestBody(requestConfig.body, contentType))
                }

                RequestMethod.OPTIONS -> {
                    Request.Builder().url(url).method("OPTIONS", null)
                }
            }.apply {
                headers.forEach { header -> addHeader(header.key, header.value) }
            }.build()

        return client.newCall(request).execute().use { response ->

            val accept = response.header(CONTENT_TYPE)?.substringBefore(";")?.lowercase()

            // TODO: handle specific mapping types. e.g. Map<int, Class<?>>
            when {
                response.isRedirect -> {
                    Redirection(
                        response.code,
                        response.headers.toMultimap(),
                    )
                }

                response.isInformational -> {
                    Informational(
                        response.message,
                        response.code,
                        response.headers.toMultimap(),
                    )
                }

                response.isSuccessful -> {
                    Success(
                        responseBody(response.body, accept),
                        response.code,
                        response.headers.toMultimap(),
                    )
                }

                response.isClientError -> {
                    ClientError(
                        response.message,
                        response.body.string(),
                        response.code,
                        response.headers.toMultimap(),
                    )
                }

                else -> {
                    ServerError(
                        response.message,
                        response.body.string(),
                        response.code,
                        response.headers.toMultimap(),
                    )
                }
            }
        }
    }

    protected fun parameterToString(value: Any?): String =
        when (value) {
            null -> {
                ""
            }

            is Array<*> -> {
                toMultiValue(value, "csv").single()
            }

            is Iterable<*> -> {
                toMultiValue(value, "csv").single()
            }

            is OffsetDateTime -> {
                parseDateToQueryString(value)
            }

            is LocalDateTime -> {
                parseDateToQueryString(value)
            }

            is LocalDate -> {
                parseDateToQueryString(value)
            }

            else -> {
                value.toString()
            }
        }

    protected inline fun <reified T : Any> parseDateToQueryString(value: T): String {
        /*
        .replace("\"", "") converts the json object string to an actual string for the query parameter.
        The moshi or gson adapter allows a more generic solution instead of trying to use a native
        formatter. It also easily allows to provide a simple way to define a custom date format pattern
        inside a gson/moshi adapter.
         */
        return Serializer.moshi
            .adapter(T::class.java)
            .toJson(value)
            .replace("\"", "")
    }
}
