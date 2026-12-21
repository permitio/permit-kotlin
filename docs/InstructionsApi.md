# InstructionsApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**listLanguageInstructions**](InstructionsApi.md#listLanguageInstructions) | **GET** /v2/{proj_id}/{env_id}/get_instructions | List Language Instructions

<a name="listLanguageInstructions"></a>
## `listLanguageInstructions`
List Language Instructions

Lists pending organization invites

### Kotlin signature

```kotlin
fun listLanguageInstructions(
    projId: String,
    envId: String,
): List<LanguageInstructions>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |

### Return type

[**kotlin.collections.List&lt;LanguageInstructions&gt;**](LanguageInstructions.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json
