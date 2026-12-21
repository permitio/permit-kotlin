# ResourceActionsApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**createResourceAction**](ResourceActionsApi.md#createResourceAction) | **POST** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/actions | Create Resource Action
[**deleteResourceAction**](ResourceActionsApi.md#deleteResourceAction) | **DELETE** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/actions/{action_id} | Delete Resource Action
[**getResourceAction**](ResourceActionsApi.md#getResourceAction) | **GET** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/actions/{action_id} | Get Resource Action
[**listResourceActions**](ResourceActionsApi.md#listResourceActions) | **GET** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/actions | List Resource Actions
[**updateResourceAction**](ResourceActionsApi.md#updateResourceAction) | **PATCH** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/actions/{action_id} | Update Resource Action

<a name="createResourceAction"></a>
## `createResourceAction`
Create Resource Action

Creates a new action that can affect the resource.

### Kotlin signature

```kotlin
fun createResourceAction(
    projId: String,
    envId: String,
    resourceId: String,
    resourceActionCreate: ResourceActionCreate,
): ResourceActionRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **resourceActionCreate** | [**ResourceActionCreate**](ResourceActionCreate.md)|  |

### Return type

[**ResourceActionRead**](ResourceActionRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteResourceAction"></a>
## `deleteResourceAction`
Delete Resource Action

Deletes the action and all its related data. This includes any permissions granted to perform the action.

### Kotlin signature

```kotlin
fun deleteResourceAction(
    projId: String,
    envId: String,
    resourceId: String,
    actionId: String,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **actionId** | **kotlin.String**| Either the unique id of the action, or the URL-friendly key of the action (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getResourceAction"></a>
## `getResourceAction`
Get Resource Action

Gets a single action defined on the resource, if such action exists.

### Kotlin signature

```kotlin
fun getResourceAction(
    projId: String,
    envId: String,
    resourceId: String,
    actionId: String,
): ResourceActionRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **actionId** | **kotlin.String**| Either the unique id of the action, or the URL-friendly key of the action (i.e: the \&quot;slug\&quot;). |

### Return type

[**ResourceActionRead**](ResourceActionRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listResourceActions"></a>
## `listResourceActions`
List Resource Actions

Lists all the actions defined on the resource.

### Kotlin signature

```kotlin
fun listResourceActions(
    projId: String,
    envId: String,
    resourceId: String,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<ResourceActionRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;ResourceActionRead&gt;**](ResourceActionRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="updateResourceAction"></a>
## `updateResourceAction`
Update Resource Action

Partially updates the action defined on a resource. Fields that will be provided will be completely overwritten.

### Kotlin signature

```kotlin
fun updateResourceAction(
    projId: String,
    envId: String,
    resourceId: String,
    actionId: String,
    resourceActionUpdate: ResourceActionUpdate,
): ResourceActionRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **actionId** | **kotlin.String**| Either the unique id of the action, or the URL-friendly key of the action (i.e: the \&quot;slug\&quot;). |
 **resourceActionUpdate** | [**ResourceActionUpdate**](ResourceActionUpdate.md)|  |

### Return type

[**ResourceActionRead**](ResourceActionRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
