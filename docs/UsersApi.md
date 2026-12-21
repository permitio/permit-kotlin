# UsersApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**assignRoleToUser**](UsersApi.md#assignRoleToUser) | **POST** /v2/facts/{proj_id}/{env_id}/users/{user_id}/roles | Assign Role To User
[**createUser**](UsersApi.md#createUser) | **POST** /v2/facts/{proj_id}/{env_id}/users | Create User
[**deleteUser**](UsersApi.md#deleteUser) | **DELETE** /v2/facts/{proj_id}/{env_id}/users/{user_id} | Delete User
[**getUser**](UsersApi.md#getUser) | **GET** /v2/facts/{proj_id}/{env_id}/users/{user_id} | Get User
[**listUsers**](UsersApi.md#listUsers) | **GET** /v2/facts/{proj_id}/{env_id}/users | List Users
[**replaceUser**](UsersApi.md#replaceUser) | **PUT** /v2/facts/{proj_id}/{env_id}/users/{user_id} | Replace User
[**unassignRoleFromUser**](UsersApi.md#unassignRoleFromUser) | **DELETE** /v2/facts/{proj_id}/{env_id}/users/{user_id}/roles | Unassign Role From User
[**updateUser**](UsersApi.md#updateUser) | **PATCH** /v2/facts/{proj_id}/{env_id}/users/{user_id} | Update User

<a name="assignRoleToUser"></a>
## `assignRoleToUser`
Assign Role To User

Assigns a role to the user within the tenant.  The tenant defines the scope of the assignment. In other words, the role is effective only within the tenant.

### Kotlin signature

```kotlin
fun assignRoleToUser(
    projId: String,
    envId: String,
    userId: String,
    userRoleCreate: UserRoleCreate,
): RoleAssignmentRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **userId** | **kotlin.String**| Either the unique id of the user, or the URL-friendly key of the user (i.e: the \&quot;slug\&quot;). |
 **userRoleCreate** | [**UserRoleCreate**](UserRoleCreate.md)|  |

### Return type

[**RoleAssignmentRead**](RoleAssignmentRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="createUser"></a>
## `createUser`
Create User

Creates a new user inside the Permit.io system, from that point forward you may run permission checks on that user.  If the user is already created: will return 200 instead of 201, and will return the existing user object in the response body.

### Kotlin signature

```kotlin
fun createUser(
    projId: String,
    envId: String,
    userCreate: UserCreate,
): UserRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **userCreate** | [**UserCreate**](UserCreate.md)|  |

### Return type

[**UserRead**](UserRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteUser"></a>
## `deleteUser`
Delete User

Deletes the user and all its related data.

### Kotlin signature

```kotlin
fun deleteUser(
    projId: String,
    envId: String,
    userId: String,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **userId** | **kotlin.String**| Either the unique id of the user, or the URL-friendly key of the user (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getUser"></a>
## `getUser`
Get User

Gets a user, if such user exists. Otherwise returns 404.

### Kotlin signature

```kotlin
fun getUser(
    projId: String,
    envId: String,
    userId: String,
): UserRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **userId** | **kotlin.String**| Either the unique id of the user, or the URL-friendly key of the user (i.e: the \&quot;slug\&quot;). |

### Return type

[**UserRead**](UserRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listUsers"></a>
## `listUsers`
List Users

Lists all the users defined within an environment.

### Kotlin signature

```kotlin
fun listUsers(
    projId: String,
    envId: String,
    search: String? = null,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): PaginatedResultUserRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **search** | **kotlin.String**| Text search for the email field | [optional]
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**PaginatedResultUserRead**](PaginatedResultUserRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="replaceUser"></a>
## `replaceUser`
Replace User

### Kotlin signature

```kotlin
fun replaceUser(
    projId: String,
    envId: String,
    userId: String,
    userCreate: UserCreate,
): UserRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **userId** | **kotlin.String**| Either the unique id of the user, or the URL-friendly key of the user (i.e: the \&quot;slug\&quot;). |
 **userCreate** | [**UserCreate**](UserCreate.md)|  |

### Return type

[**UserRead**](UserRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="unassignRoleFromUser"></a>
## `unassignRoleFromUser`
Unassign Role From User

Unassigns the role from the user within the tenant.  The tenant defines the scope of the assignment. In other words, the role is effective only within the tenant.  If the role is not actually assigned, will return 404.

### Kotlin signature

```kotlin
fun unassignRoleFromUser(
    projId: String,
    envId: String,
    userId: String,
    userRoleRemove: UserRoleRemove,
): UserRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **userId** | **kotlin.String**| Either the unique id of the user, or the URL-friendly key of the user (i.e: the \&quot;slug\&quot;). |
 **userRoleRemove** | [**UserRoleRemove**](UserRoleRemove.md)|  |

### Return type

[**UserRead**](UserRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="updateUser"></a>
## `updateUser`
Update User

Partially updates the user definition. Fields that will be provided will be completely overwritten.

### Kotlin signature

```kotlin
fun updateUser(
    projId: String,
    envId: String,
    userId: String,
    userUpdate: UserUpdate,
): UserRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **userId** | **kotlin.String**| Either the unique id of the user, or the URL-friendly key of the user (i.e: the \&quot;slug\&quot;). |
 **userUpdate** | [**UserUpdate**](UserUpdate.md)|  |

### Return type

[**UserRead**](UserRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
