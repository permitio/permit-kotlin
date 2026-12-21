package org.openapitools.client.infrastructure

import com.squareup.moshi.Moshi
import com.squareup.moshi.adapters.PolymorphicJsonAdapterFactory
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import org.openapitools.client.models.Actor
import org.openapitools.client.models.AuthnMeAPIKeyRead
import org.openapitools.client.models.AuthnMeMemberRead
import org.openapitools.client.models.AuthnMeUserRead

object Serializer {
    @JvmStatic
    val moshiBuilder: Moshi.Builder =
        Moshi
            .Builder()
            .add(OffsetDateTimeAdapter())
            .add(LocalDateTimeAdapter())
            .add(LocalDateAdapter())
            .add(UUIDAdapter())
            .add(ByteArrayAdapter())
            .add(URIAdapter())
            .add(
                PolymorphicJsonAdapterFactory
                    .of(Actor::class.java, "actor_type")
                    .withSubtype(AuthnMeUserRead::class.java, "user")
                    .withSubtype(AuthnMeMemberRead::class.java, "member")
                    .withSubtype(AuthnMeAPIKeyRead::class.java, "api_key"),
            ).addLast(KotlinJsonAdapterFactory())
            .add(BigDecimalAdapter())
            .add(BigIntegerAdapter())

    @JvmStatic
    val moshi: Moshi by lazy {
        moshiBuilder.build()
    }
}
