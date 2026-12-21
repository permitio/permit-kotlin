# ResourcesApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**createResource**](ResourcesApi.md#createResource) | **POST** /v2/schema/{proj_id}/{env_id}/resources | Create Resource
[**deleteResource**](ResourcesApi.md#deleteResource) | **DELETE** /v2/schema/{proj_id}/{env_id}/resources/{resource_id} | Delete Resource
[**getResource**](ResourcesApi.md#getResource) | **GET** /v2/schema/{proj_id}/{env_id}/resources/{resource_id} | Get Resource
[**listResources**](ResourcesApi.md#listResources) | **GET** /v2/schema/{proj_id}/{env_id}/resources | List Resources
[**replaceResource**](ResourcesApi.md#replaceResource) | **PUT** /v2/schema/{proj_id}/{env_id}/resources/{resource_id} | Replace Resource
[**updateResource**](ResourcesApi.md#updateResource) | **PATCH** /v2/schema/{proj_id}/{env_id}/resources/{resource_id} | Update Resource

<a name="createResource"></a>
## `createResource`
Create Resource

Creates a new resource (a type of object you may protect with permissions).

### Kotlin signature

```kotlin
fun createResource(
    projId: String,
    envId: String,
    resourceCreate: ResourceCreate,
): ResourceRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceCreate** | [**ResourceCreate**](ResourceCreate.md)|  |

### Return type

[**ResourceRead**](ResourceRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteResource"></a>
## `deleteResource`
Delete Resource

Deletes the resource and all its related data.

### Kotlin signature

```kotlin
fun deleteResource(
    projId: String,
    envId: String,
    resourceId: String,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getResource"></a>
## `getResource`
Get Resource

Gets a single resource, if such resource exists.

### Kotlin signature

```kotlin
fun getResource(
    projId: String,
    envId: String,
    resourceId: String,
): ResourceRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |

### Return type

[**ResourceRead**](ResourceRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listResources"></a>
## `listResources`
List Resources

Lists all the resources defined in your schema.

### Kotlin signature

```kotlin
fun listResources(
    projId: String,
    envId: String,
    includeBuiltIn: kotlin.Boolean? = false,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<ResourceRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **includeBuiltIn** | **kotlin.Boolean**| Whether to include or exclude built-in resources, default is False | [optional] [default to false]
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;ResourceRead&gt;**](ResourceRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="replaceResource"></a>
## `replaceResource`
Replace Resource

Completely replaces the resource definition.  - If the resource key is changed, all role and permissions assignments for the the resource will be revoked. - If the resource key is unchanged, but some actions are removed or renamed from the resource definition, role and permissions assignments for these actions will be revoked.  TODO: we need to decide if we are auto-revoking, or if we are rejecting the PUT completely while there are permissions that can be affected.

### Kotlin signature

```kotlin
fun replaceResource(
    projId: String,
    envId: String,
    resourceId: String,
    resourceReplace: ResourceReplace,
): ResourceRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **resourceReplace** | [**ResourceReplace**](ResourceReplace.md)|  |

### Return type

[**ResourceRead**](ResourceRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="updateResource"></a>
## `updateResource`
Update Resource

Partially updates the resource definition. Fields that will be provided will be completely overwritten.

### Kotlin signature

```kotlin
fun updateResource(
    projId: String,
    envId: String,
    resourceId: String,
    resourceUpdate: ResourceUpdate,
): ResourceRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **resourceUpdate** | [**ResourceUpdate**](ResourceUpdate.md)|  |

### Return type

[**ResourceRead**](ResourceRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
