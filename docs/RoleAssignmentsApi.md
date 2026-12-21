# RoleAssignmentsApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**assignRole**](RoleAssignmentsApi.md#assignRole) | **POST** /v2/facts/{proj_id}/{env_id}/role_assignments | Assign Role
[**listRoleAssignments**](RoleAssignmentsApi.md#listRoleAssignments) | **GET** /v2/facts/{proj_id}/{env_id}/role_assignments | List Role Assignments
[**unassignRole**](RoleAssignmentsApi.md#unassignRole) | **DELETE** /v2/facts/{proj_id}/{env_id}/role_assignments | Unassign Role

<a name="assignRole"></a>
## `assignRole`
Assign Role

Assigns a role to a user within a tenant.  The tenant defines the scope of the assignment. In other words, the role is effective only within the tenant.

### Kotlin signature

```kotlin
fun assignRole(
    projId: String,
    envId: String,
    roleAssignmentCreate: RoleAssignmentCreate,
): RoleAssignmentRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **roleAssignmentCreate** | [**RoleAssignmentCreate**](RoleAssignmentCreate.md)|  |

### Return type

[**RoleAssignmentRead**](RoleAssignmentRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="listRoleAssignments"></a>
## `listRoleAssignments`
List Role Assignments

Lists the role assignments defined within an environment.  - If the &#x60;user&#x60; filter is present, will only return the role assignments of that user. - If the &#x60;tenant&#x60; filter is present, will only return the role assignments in that tenant. - If the &#x60;role&#x60; filter is present, will only return role assignments that are granting that role.

### Kotlin signature

```kotlin
fun listRoleAssignments(
    projId: String,
    envId: String,
    user: String? = null,
    role: String? = null,
    tenant: String? = null,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<RoleAssignmentRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **user** | **kotlin.String**| optional user filter, will only return role assignments granted to this user. | [optional]
 **role** | **kotlin.String**| optional role filter, will only return role assignments granting this role. | [optional]
 **tenant** | **kotlin.String**| optional tenant filter, will only return role assignments granted in that tenant. | [optional]
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;RoleAssignmentRead&gt;**](RoleAssignmentRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="unassignRole"></a>
## `unassignRole`
Unassign Role

Unassigns a user role within a tenant.  The tenant defines the scope of the assignment. In other words, the role is effective only within the tenant.  If the role is not actually assigned, will return 404.

### Kotlin signature

```kotlin
fun unassignRole(
    projId: String,
    envId: String,
    roleAssignmentRemove: RoleAssignmentRemove,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **roleAssignmentRemove** | [**RoleAssignmentRemove**](RoleAssignmentRemove.md)|  |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
