# ElementsConfigsApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**createElementsConfig**](ElementsConfigsApi.md#createElementsConfig) | **POST** /v2/elements/{proj_id}/{env_id}/config | Create Elements Config
[**deleteElementsConfig**](ElementsConfigsApi.md#deleteElementsConfig) | **DELETE** /v2/elements/{proj_id}/{env_id}/{elements_config_id} | Delete Elements Config
[**getElementsConfig**](ElementsConfigsApi.md#getElementsConfig) | **GET** /v2/elements/{proj_id}/{env_id}/config/{elements_config_id} | Get Elements Config
[**getElementsConfigRuntime**](ElementsConfigsApi.md#getElementsConfigRuntime) | **GET** /v2/elements/{proj_id}/{env_id}/config/{elements_config_id}/runtime | Get Elements Config Runtime
[**getElementsTypeConfig**](ElementsConfigsApi.md#getElementsTypeConfig) | **GET** /v2/elements/{proj_id}/{env_id}/{element_type} | Get Elements Type Config
[**listElementsConfigs**](ElementsConfigsApi.md#listElementsConfigs) | **GET** /v2/elements/{proj_id}/{env_id}/config | List Elements Configs
[**updateElementsConfig**](ElementsConfigsApi.md#updateElementsConfig) | **PATCH** /v2/elements/{proj_id}/{env_id}/config/{elements_config_id} | Update Elements Config
[**updateElementsTypePermissions**](ElementsConfigsApi.md#updateElementsTypePermissions) | **PATCH** /v2/elements/{proj_id}/{env_id}/{element_type} | Update Elements Type Permissions

<a name="createElementsConfig"></a>
## `createElementsConfig`
Create Elements Config

Creates a new elements_config under the active organization.

### Kotlin signature

```kotlin
fun createElementsConfig(
    projId: String,
    envId: String,
    elementsConfigCreate: ElementsConfigCreate,
): ElementsConfigRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **elementsConfigCreate** | [**ElementsConfigCreate**](ElementsConfigCreate.md)|  |

### Return type

[**ElementsConfigRead**](ElementsConfigRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteElementsConfig"></a>
## `deleteElementsConfig`
Delete Elements Config

Deletes the elements_config and all its related data.

### Kotlin signature

```kotlin
fun deleteElementsConfig(
    elementsConfigId: String,
    projId: String,
    envId: String,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **elementsConfigId** | **kotlin.String**| Either the unique id of the elements_config, or the URL-friendly key of the elements_config (i.e: the \&quot;slug\&quot;). |
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getElementsConfig"></a>
## `getElementsConfig`
Get Elements Config

Gets a single elements_config matching the given elements_config_id, if such elements_config exists.

### Kotlin signature

```kotlin
fun getElementsConfig(
    projId: String,
    envId: String,
    elementsConfigId: String,
): ElementsConfigRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **elementsConfigId** | **kotlin.String**| Either the unique id of the elements_config, or the URL-friendly key of the elements_config (i.e: the \&quot;slug\&quot;). |

### Return type

[**ElementsConfigRead**](ElementsConfigRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getElementsConfigRuntime"></a>
## `getElementsConfigRuntime`
Get Elements Config Runtime

Gets a single elements_config matching the given elements_config_id, if such elements_config exists.

### Kotlin signature

```kotlin
fun getElementsConfigRuntime(
    projId: String,
    envId: String,
    elementsConfigId: String,
): ElementsConfigRuntimeRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **elementsConfigId** | **kotlin.String**| Either the unique id of the elements_config, or the URL-friendly key of the elements_config (i.e: the \&quot;slug\&quot;). |

### Return type

[**ElementsConfigRuntimeRead**](ElementsConfigRuntimeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getElementsTypeConfig"></a>
## `getElementsTypeConfig`
Get Elements Type Config

### Kotlin signature

```kotlin
fun getElementsTypeConfig(
    projId: String,
    envId: String,
    elementType: ElementsType,
): ElementsEnvTypeRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
**elementType** | **ElementsType** | ID or URL-friendly key. |

### Return type

[**ElementsEnvTypeRead**](ElementsEnvTypeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listElementsConfigs"></a>
## `listElementsConfigs`
List Elements Configs

Lists all the elements_configs under the active organization.

### Kotlin signature

```kotlin
fun listElementsConfigs(
    projId: String,
    envId: String,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): PaginatedResultElementsConfigRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**PaginatedResultElementsConfigRead**](PaginatedResultElementsConfigRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="updateElementsConfig"></a>
## `updateElementsConfig`
Update Elements Config

Updates the elements_config.

### Kotlin signature

```kotlin
fun updateElementsConfig(
    elementsConfigId: String,
    projId: String,
    envId: String,
    elementsConfigUpdate: ElementsConfigUpdate,
): ElementsConfigRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **elementsConfigId** | **kotlin.String**| Either the unique id of the elements_config, or the URL-friendly key of the elements_config (i.e: the \&quot;slug\&quot;). |
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **elementsConfigUpdate** | [**ElementsConfigUpdate**](ElementsConfigUpdate.md)|  |

### Return type

[**ElementsConfigRead**](ElementsConfigRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="updateElementsTypePermissions"></a>
## `updateElementsTypePermissions`
Update Elements Type Permissions

### Kotlin signature

```kotlin
fun updateElementsTypePermissions(
    elementType: ElementsType,
    projId: String,
    envId: String,
    elementsEnvTypeUpdate: ElementsEnvTypeUpdate,
): ElementsEnvTypeRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
**elementType** | **ElementsType** | ID or URL-friendly key. |
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **elementsEnvTypeUpdate** | [**ElementsEnvTypeUpdate**](ElementsEnvTypeUpdate.md)|  |

### Return type

[**ElementsEnvTypeRead**](ElementsEnvTypeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
