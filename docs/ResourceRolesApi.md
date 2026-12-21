# ResourceRolesApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**addParentResourceRole**](ResourceRolesApi.md#addParentResourceRole) | **PUT** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/roles/{role_id}/parents/{parent_role_id} | Add Parent Role
[**assignPermissionsToResourceRole**](ResourceRolesApi.md#assignPermissionsToResourceRole) | **POST** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/roles/{role_id}/permissions | Assign Permissions to Role
[**createResourceRole**](ResourceRolesApi.md#createResourceRole) | **POST** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/roles | Create Resource Role
[**deleteResourceRole**](ResourceRolesApi.md#deleteResourceRole) | **DELETE** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/roles/{role_id} | Delete Resource Role
[**getResourceRole**](ResourceRolesApi.md#getResourceRole) | **GET** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/roles/{role_id} | Get Resource Role
[**listResourceRoles**](ResourceRolesApi.md#listResourceRoles) | **GET** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/roles | List Resource Roles
[**removeParentResourceRole**](ResourceRolesApi.md#removeParentResourceRole) | **DELETE** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/roles/{role_id}/parents/{parent_role_id} | Remove Parent Role
[**removePermissionsFromResourceRole**](ResourceRolesApi.md#removePermissionsFromResourceRole) | **DELETE** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/roles/{role_id}/permissions | Remove Permissions from Role
[**updateResourceRole**](ResourceRolesApi.md#updateResourceRole) | **PATCH** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/roles/{role_id} | Update Resource Role

<a name="addParentResourceRole"></a>
## `addParentResourceRole`
Add Parent Role

This endpoint is part of the role hierarchy feature.  Makes role with id &#x60;role_id&#x60; extend the role with id &#x60;parent_role_id&#x60;. In other words, &#x60;role_id&#x60; will automatically be assigned any permissions that are granted to &#x60;parent_role_id&#x60;.  We can say the &#x60;role_id&#x60; **extends** &#x60;parent_role_id&#x60; or **inherits** from &#x60;parent_role_id&#x60;.  If &#x60;role_id&#x60; is already an ancestor of &#x60;parent_role_id&#x60;, the request will fail with HTTP 400 to prevent a cycle in the role hierarchy.  Both roles must be defined on the same resource, identified by id &#x60;resource_id&#x60;.

### Kotlin signature

```kotlin
fun addParentResourceRole(
    projId: String,
    envId: String,
    resourceId: String,
    roleId: String,
    parentRoleId: String,
): ResourceRoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |
 **parentRoleId** | **kotlin.String**| Either the unique id of the parent role, or the URL-friendly key of the parent role (i.e: the \&quot;slug\&quot;). |

### Return type

[**ResourceRoleRead**](ResourceRoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="assignPermissionsToResourceRole"></a>
## `assignPermissionsToResourceRole`
Assign Permissions to Role

Assign permissions to role.  If some of the permissions specified are already unassigned, will skip them.

### Kotlin signature

```kotlin
fun assignPermissionsToResourceRole(
    projId: String,
    envId: String,
    resourceId: String,
    roleId: String,
    addRolePermissions: AddRolePermissions,
): ResourceRoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |
 **addRolePermissions** | [**AddRolePermissions**](AddRolePermissions.md)|  |

### Return type

[**ResourceRoleRead**](ResourceRoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="createResourceRole"></a>
## `createResourceRole`
Create Resource Role

Creates a new role associated with the resource.

### Kotlin signature

```kotlin
fun createResourceRole(
    projId: String,
    envId: String,
    resourceId: String,
    resourceRoleCreate: ResourceRoleCreate,
): ResourceRoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **resourceRoleCreate** | [**ResourceRoleCreate**](ResourceRoleCreate.md)|  |

### Return type

[**ResourceRoleRead**](ResourceRoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteResourceRole"></a>
## `deleteResourceRole`
Delete Resource Role

Deletes the role and all its related data. This includes any permissions granted to said role.

### Kotlin signature

```kotlin
fun deleteResourceRole(
    projId: String,
    envId: String,
    resourceId: String,
    roleId: String,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getResourceRole"></a>
## `getResourceRole`
Get Resource Role

Gets a single role defined on the resource, if such role exists.

### Kotlin signature

```kotlin
fun getResourceRole(
    projId: String,
    envId: String,
    resourceId: String,
    roleId: String,
): ResourceRoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |

### Return type

[**ResourceRoleRead**](ResourceRoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listResourceRoles"></a>
## `listResourceRoles`
List Resource Roles

Lists all the roles defined on the resource.

### Kotlin signature

```kotlin
fun listResourceRoles(
    projId: String,
    envId: String,
    resourceId: String,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<ResourceRoleRead>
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

[**kotlin.collections.List&lt;ResourceRoleRead&gt;**](ResourceRoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="removeParentResourceRole"></a>
## `removeParentResourceRole`
Remove Parent Role

This endpoint is part of the role hierarchy feature.  Removes &#x60;parent_role_id&#x60; from the list of parent roles of role with id &#x60;role_id&#x60;. In other words, &#x60;role_id&#x60; will no longer be automatically assigned permissions that are granted to &#x60;parent_role_id&#x60;.  We can say the &#x60;role_id&#x60; **not longer extends** &#x60;parent_role_id&#x60; or **no longer inherits** from &#x60;parent_role_id&#x60;.  Both roles must be defined on the same resource, identified by id &#x60;resource_id&#x60;.

### Kotlin signature

```kotlin
fun removeParentResourceRole(
    projId: String,
    envId: String,
    resourceId: String,
    roleId: String,
    parentRoleId: String,
): ResourceRoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |
 **parentRoleId** | **kotlin.String**| Either the unique id of the parent role, or the URL-friendly key of the parent role (i.e: the \&quot;slug\&quot;). |

### Return type

[**ResourceRoleRead**](ResourceRoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="removePermissionsFromResourceRole"></a>
## `removePermissionsFromResourceRole`
Remove Permissions from Role

Remove permissions from role.  If some of the permissions specified are already unassigned, will skip them.

### Kotlin signature

```kotlin
fun removePermissionsFromResourceRole(
    projId: String,
    envId: String,
    resourceId: String,
    roleId: String,
    removeRolePermissions: RemoveRolePermissions,
): ResourceRoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |
 **removeRolePermissions** | [**RemoveRolePermissions**](RemoveRolePermissions.md)|  |

### Return type

[**ResourceRoleRead**](ResourceRoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="updateResourceRole"></a>
## `updateResourceRole`
Update Resource Role

Partially updates the role defined on a resource. Fields that will be provided will be completely overwritten.

### Kotlin signature

```kotlin
fun updateResourceRole(
    projId: String,
    envId: String,
    resourceId: String,
    roleId: String,
    resourceRoleUpdate: ResourceRoleUpdate,
): ResourceRoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |
 **resourceRoleUpdate** | [**ResourceRoleUpdate**](ResourceRoleUpdate.md)|  |

### Return type

[**ResourceRoleRead**](ResourceRoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
