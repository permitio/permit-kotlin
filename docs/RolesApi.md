# RolesApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**addParentRole**](RolesApi.md#addParentRole) | **PUT** /v2/schema/{proj_id}/{env_id}/roles/{role_id}/parents/{parent_role_id} | Add Parent Role
[**assignPermissionsToRole**](RolesApi.md#assignPermissionsToRole) | **POST** /v2/schema/{proj_id}/{env_id}/roles/{role_id}/permissions | Assign Permissions To Role
[**createRole**](RolesApi.md#createRole) | **POST** /v2/schema/{proj_id}/{env_id}/roles | Create Role
[**deleteRole**](RolesApi.md#deleteRole) | **DELETE** /v2/schema/{proj_id}/{env_id}/roles/{role_id} | Delete Role
[**getRole**](RolesApi.md#getRole) | **GET** /v2/schema/{proj_id}/{env_id}/roles/{role_id} | Get Role
[**listRoles**](RolesApi.md#listRoles) | **GET** /v2/schema/{proj_id}/{env_id}/roles | List Roles
[**removeParentRole**](RolesApi.md#removeParentRole) | **DELETE** /v2/schema/{proj_id}/{env_id}/roles/{role_id}/parents/{parent_role_id} | Remove Parent Role
[**removePermissionsFromRole**](RolesApi.md#removePermissionsFromRole) | **DELETE** /v2/schema/{proj_id}/{env_id}/roles/{role_id}/permissions | Remove Permissions From Role
[**updateRole**](RolesApi.md#updateRole) | **PATCH** /v2/schema/{proj_id}/{env_id}/roles/{role_id} | Update Role

<a name="addParentRole"></a>
## `addParentRole`
Add Parent Role

This endpoint is part of the role hierarchy feature.  Makes role with id &#x60;role_id&#x60; extend the role with id &#x60;parent_role_id&#x60;. In other words, &#x60;role_id&#x60; will automatically be assigned any permissions that are granted to &#x60;parent_role_id&#x60;.  We can say the &#x60;role_id&#x60; **extends** &#x60;parent_role_id&#x60; or **inherits** from &#x60;parent_role_id&#x60;.  If &#x60;role_id&#x60; is already an ancestor of &#x60;parent_role_id&#x60;, the request will fail with HTTP 400 to prevent a cycle in the role hierarchy.

### Kotlin signature

```kotlin
fun addParentRole(
    projId: String,
    envId: String,
    roleId: String,
    parentRoleId: String,
): RoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |
 **parentRoleId** | **kotlin.String**| Either the unique id of the parent role, or the URL-friendly key of the parent role (i.e: the \&quot;slug\&quot;). |

### Return type

[**RoleRead**](RoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="assignPermissionsToRole"></a>
## `assignPermissionsToRole`
Assign Permissions To Role

Assign permissions to role.  If some of the permissions specified are already unassigned, will skip them.

### Kotlin signature

```kotlin
fun assignPermissionsToRole(
    projId: String,
    envId: String,
    roleId: String,
    addRolePermissions: AddRolePermissions,
): RoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |
 **addRolePermissions** | [**AddRolePermissions**](AddRolePermissions.md)|  |

### Return type

[**RoleRead**](RoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="createRole"></a>
## `createRole`
Create Role

Creates a new tenant role.

### Kotlin signature

```kotlin
fun createRole(
    projId: String,
    envId: String,
    roleCreate: RoleCreate,
): RoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **roleCreate** | [**RoleCreate**](RoleCreate.md)|  |

### Return type

[**RoleRead**](RoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteRole"></a>
## `deleteRole`
Delete Role

Deletes a tenant role and all its related data. This includes any permissions granted to said role.

### Kotlin signature

```kotlin
fun deleteRole(
    projId: String,
    envId: String,
    roleId: String,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getRole"></a>
## `getRole`
Get Role

Gets a single tenant role, if such role exists.

### Kotlin signature

```kotlin
fun getRole(
    projId: String,
    envId: String,
    roleId: String,
): RoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |

### Return type

[**RoleRead**](RoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listRoles"></a>
## `listRoles`
List Roles

Lists all tenant roles.

### Kotlin signature

```kotlin
fun listRoles(
    projId: String,
    envId: String,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<RoleRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;RoleRead&gt;**](RoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="removeParentRole"></a>
## `removeParentRole`
Remove Parent Role

This endpoint is part of the role hierarchy feature.  Removes &#x60;parent_role_id&#x60; from the list of parent roles of role with id &#x60;role_id&#x60;. In other words, &#x60;role_id&#x60; will no longer be automatically assigned permissions that are granted to &#x60;parent_role_id&#x60;.  We can say the &#x60;role_id&#x60; **not longer extends** &#x60;parent_role_id&#x60; or **no longer inherits** from &#x60;parent_role_id&#x60;.

### Kotlin signature

```kotlin
fun removeParentRole(
    projId: String,
    envId: String,
    roleId: String,
    parentRoleId: String,
): RoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |
 **parentRoleId** | **kotlin.String**| Either the unique id of the parent role, or the URL-friendly key of the parent role (i.e: the \&quot;slug\&quot;). |

### Return type

[**RoleRead**](RoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="removePermissionsFromRole"></a>
## `removePermissionsFromRole`
Remove Permissions From Role

Remove permissions from role.  If some of the permissions specified are already unassigned, will skip them.

### Kotlin signature

```kotlin
fun removePermissionsFromRole(
    projId: String,
    envId: String,
    roleId: String,
    removeRolePermissions: RemoveRolePermissions,
): RoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |
 **removeRolePermissions** | [**RemoveRolePermissions**](RemoveRolePermissions.md)|  |

### Return type

[**RoleRead**](RoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="updateRole"></a>
## `updateRole`
Update Role

Partially updates a tenant role. Fields that will be provided will be completely overwritten.

### Kotlin signature

```kotlin
fun updateRole(
    projId: String,
    envId: String,
    roleId: String,
    roleUpdate: RoleUpdate,
): RoleRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **roleId** | **kotlin.String**| Either the unique id of the role, or the URL-friendly key of the role (i.e: the \&quot;slug\&quot;). |
 **roleUpdate** | [**RoleUpdate**](RoleUpdate.md)|  |

### Return type

[**RoleRead**](RoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
