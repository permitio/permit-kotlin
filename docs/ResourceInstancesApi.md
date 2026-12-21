# ResourceInstancesApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**createResourceInstance**](ResourceInstancesApi.md#createResourceInstance) | **POST** /v2/facts/{proj_id}/{env_id}/resource_instances | Create Resource Instance
[**deleteResourceInstance**](ResourceInstancesApi.md#deleteResourceInstance) | **DELETE** /v2/facts/{proj_id}/{env_id}/resource_instances/{instance_id} | Delete Resource Instance
[**getResourceInstance**](ResourceInstancesApi.md#getResourceInstance) | **GET** /v2/facts/{proj_id}/{env_id}/resource_instances/{instance_id} | Get Resource Instance
[**listResourceInstances**](ResourceInstancesApi.md#listResourceInstances) | **GET** /v2/facts/{proj_id}/{env_id}/resource_instances | List Resource Instances
[**updateResourceInstance**](ResourceInstancesApi.md#updateResourceInstance) | **PATCH** /v2/facts/{proj_id}/{env_id}/resource_instances/{instance_id} | Update Resource Instance

<a name="createResourceInstance"></a>
## `createResourceInstance`
Create Resource Instance

Creates a new instance inside the Permit.io system.  If the instance is already created: will return 200 instead of 201, and will return the existing instance object in the response body.

### Kotlin signature

```kotlin
fun createResourceInstance(
    projId: String,
    envId: String,
    resourceInstanceCreate: ResourceInstanceCreate,
): ResourceInstanceRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceInstanceCreate** | [**ResourceInstanceCreate**](ResourceInstanceCreate.md)|  |

### Return type

[**ResourceInstanceRead**](ResourceInstanceRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteResourceInstance"></a>
## `deleteResourceInstance`
Delete Resource Instance

Deletes the instance and all its related data.

### Kotlin signature

```kotlin
fun deleteResourceInstance(
    projId: String,
    envId: String,
    instanceId: String,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **instanceId** | **kotlin.String**| Either the unique id of the resource instance, or the URL-friendly key of the resource instance (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getResourceInstance"></a>
## `getResourceInstance`
Get Resource Instance

Gets a instance, if such instance exists. Otherwise returns 404.

### Kotlin signature

```kotlin
fun getResourceInstance(
    projId: String,
    envId: String,
    instanceId: String,
): ResourceInstanceRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **instanceId** | **kotlin.String**| Either the unique id of the resource instance, or the URL-friendly key of the resource instance (i.e: the \&quot;slug\&quot;). |

### Return type

[**ResourceInstanceRead**](ResourceInstanceRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listResourceInstances"></a>
## `listResourceInstances`
List Resource Instances

Lists all the resource instances defined within an environment.

### Kotlin signature

```kotlin
fun listResourceInstances(
    projId: String,
    envId: String,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<ResourceInstanceRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;ResourceInstanceRead&gt;**](ResourceInstanceRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="updateResourceInstance"></a>
## `updateResourceInstance`
Update Resource Instance

Partially updates the instance definition. Fields that will be provided will be completely overwritten.

### Kotlin signature

```kotlin
fun updateResourceInstance(
    projId: String,
    envId: String,
    instanceId: String,
    resourceInstanceUpdate: ResourceInstanceUpdate,
): ResourceInstanceRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **instanceId** | **kotlin.String**| Either the unique id of the resource instance, or the URL-friendly key of the resource instance (i.e: the \&quot;slug\&quot;). |
 **resourceInstanceUpdate** | [**ResourceInstanceUpdate**](ResourceInstanceUpdate.md)|  |

### Return type

[**ResourceInstanceRead**](ResourceInstanceRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
