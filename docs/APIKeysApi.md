# APIKeysApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**createApiKey**](APIKeysApi.md#createApiKey) | **POST** /v2/api-key | Create Api Key
[**deleteApiKey**](APIKeysApi.md#deleteApiKey) | **DELETE** /v2/api-key/{api_key_id} | Delete Api Key
[**getApiKey**](APIKeysApi.md#getApiKey) | **GET** /v2/api-key/{api_key_id} | Get Api Key
[**getApiKeyScope**](APIKeysApi.md#getApiKeyScope) | **GET** /v2/api-key/scope | Get Api Key Scope
[**getEnvironmentApiKey**](APIKeysApi.md#getEnvironmentApiKey) | **GET** /v2/api-key/{proj_id}/{env_id} | Get Environment Api Key
[**listApiKeys**](APIKeysApi.md#listApiKeys) | **GET** /v2/api-key | List Api Keys

<a name="createApiKey"></a>
## `createApiKey`
Create Api Key

Creates a new api_key under the active organization.

### Kotlin signature

```kotlin
fun createApiKey(apIKeyCreate: APIKeyCreate): APIKeyRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **apIKeyCreate** | [**APIKeyCreate**](APIKeyCreate.md)|  |

### Return type

[**APIKeyRead**](APIKeyRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteApiKey"></a>
## `deleteApiKey`
Delete Api Key

Deletes the api_key and all its related data.

### Kotlin signature

```kotlin
fun deleteApiKey(apiKeyId: String)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **apiKeyId** | **kotlin.String**| The unique id of the API key |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getApiKey"></a>
## `getApiKey`
Get Api Key

Gets a single api_key matching the given api_key_id, if such api_key exists.

### Kotlin signature

```kotlin
fun getApiKey(apiKeyId: String): APIKeyRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **apiKeyId** | **kotlin.String**| The unique id of the API key |

### Return type

[**APIKeyRead**](APIKeyRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getApiKeyScope"></a>
## `getApiKeyScope`
Get Api Key Scope

### Kotlin signature

```kotlin
fun getApiKeyScope(): APIKeyScopeRead
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**APIKeyScopeRead**](APIKeyScopeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getEnvironmentApiKey"></a>
## `getEnvironmentApiKey`
Get Environment Api Key

### Kotlin signature

```kotlin
fun getEnvironmentApiKey(
    projId: String,
    envId: String,
): APIKeyRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |

### Return type

[**APIKeyRead**](APIKeyRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listApiKeys"></a>
## `listApiKeys`
List Api Keys

Lists all the api_keys under the active organization.

### Kotlin signature

```kotlin
fun listApiKeys(
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): PaginatedResultAPIKeyRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**PaginatedResultAPIKeyRead**](PaginatedResultAPIKeyRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json
