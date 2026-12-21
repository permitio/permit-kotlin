# UsersElementsDataApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**elementsAssignRoleToUser**](UsersElementsDataApi.md#elementsAssignRoleToUser) | **POST** /v2/elements/{proj_id}/{env_id}/config/{elements_config_id}/data/users/{user_id}/roles | Assign role to user
[**elementsCreateUser**](UsersElementsDataApi.md#elementsCreateUser) | **POST** /v2/elements/{proj_id}/{env_id}/config/{elements_config_id}/data/users | Create user
[**elementsDeleteUser**](UsersElementsDataApi.md#elementsDeleteUser) | **DELETE** /v2/elements/{proj_id}/{env_id}/config/{elements_config_id}/data/users/{user_id} | Delete user
[**elementsListRoles**](UsersElementsDataApi.md#elementsListRoles) | **GET** /v2/elements/{proj_id}/{env_id}/config/{elements_config_id}/data/roles | List roles
[**elementsListUsers**](UsersElementsDataApi.md#elementsListUsers) | **GET** /v2/elements/{proj_id}/{env_id}/config/{elements_config_id}/data/users | List users
[**elementsUnassignRoleFromUser**](UsersElementsDataApi.md#elementsUnassignRoleFromUser) | **DELETE** /v2/elements/{proj_id}/{env_id}/config/{elements_config_id}/data/users/{user_id}/roles | Unassign role from user
[**setConfigActive**](UsersElementsDataApi.md#setConfigActive) | **POST** /v2/elements/{proj_id}/{env_id}/config/{elements_config_id}/data/active | Set Config Active

<a name="elementsAssignRoleToUser"></a>
## `elementsAssignRoleToUser`
Assign role to user

Assigns a role to the user within the tenant.  The tenant defines the scope of the assignment. In other words, the role is effective only within the tenant.

### Kotlin signature

```kotlin
fun elementsAssignRoleToUser(
    projId: String,
    envId: String,
    elementsConfigId: String,
    userId: String,
    elementsUserRoleCreate: ElementsUserRoleCreate,
): RoleAssignmentRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **elementsConfigId** | **kotlin.String**| Either the unique id of the elements_config, or the URL-friendly key of the elements_config (i.e: the \&quot;slug\&quot;). |
 **userId** | **kotlin.String**| Either the unique id of the user, or the URL-friendly key of the user (i.e: the \&quot;slug\&quot;). |
 **elementsUserRoleCreate** | [**ElementsUserRoleCreate**](ElementsUserRoleCreate.md)|  |

### Return type

[**RoleAssignmentRead**](RoleAssignmentRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="elementsCreateUser"></a>
## `elementsCreateUser`
Create user

Creates a new user inside the Permit.io system, from that point forward you may run permission checks on that user.  If the user is already created: will return 200 instead of 201, and will return the existing user object in the response body.

### Kotlin signature

```kotlin
fun elementsCreateUser(
    projId: String,
    envId: String,
    elementsConfigId: String,
    elementsUserCreate: ElementsUserCreate,
): UserRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **elementsConfigId** | **kotlin.String**| Either the unique id of the elements_config, or the URL-friendly key of the elements_config (i.e: the \&quot;slug\&quot;). |
 **elementsUserCreate** | [**ElementsUserCreate**](ElementsUserCreate.md)|  |

### Return type

[**UserRead**](UserRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="elementsDeleteUser"></a>
## `elementsDeleteUser`
Delete user

### Kotlin signature

```kotlin
fun elementsDeleteUser(
    projId: String,
    envId: String,
    elementsConfigId: String,
    userId: String,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **elementsConfigId** | **kotlin.String**| Either the unique id of the elements_config, or the URL-friendly key of the elements_config (i.e: the \&quot;slug\&quot;). |
 **userId** | **kotlin.String**| Either the unique id of the user, or the URL-friendly key of the user (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="elementsListRoles"></a>
## `elementsListRoles`
List roles

Lists all the users defined within an environment.

### Kotlin signature

```kotlin
fun elementsListRoles(
    projId: String,
    envId: String,
    elementsConfigId: String,
    search: String? = null,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<ElementsRoleRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **elementsConfigId** | **kotlin.String**| Either the unique id of the elements_config, or the URL-friendly key of the elements_config (i.e: the \&quot;slug\&quot;). |
 **search** | **kotlin.String**| Text search for the email field | [optional]
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;ElementsRoleRead&gt;**](ElementsRoleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="elementsListUsers"></a>
## `elementsListUsers`
List users

Lists all the users defined within an environment.

### Kotlin signature

```kotlin
fun elementsListUsers(
    projId: String,
    envId: String,
    elementsConfigId: String,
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
 **elementsConfigId** | **kotlin.String**| Either the unique id of the elements_config, or the URL-friendly key of the elements_config (i.e: the \&quot;slug\&quot;). |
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

<a name="elementsUnassignRoleFromUser"></a>
## `elementsUnassignRoleFromUser`
Unassign role from user

Unassigns the role from the user within the tenant.  The tenant defines the scope of the assignment. In other words, the role is effective only within the tenant.  If the role is not actually assigned, will return 404.

### Kotlin signature

```kotlin
fun elementsUnassignRoleFromUser(
    projId: String,
    envId: String,
    elementsConfigId: String,
    userId: String,
    elementsUserRoleRemove: ElementsUserRoleRemove,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **elementsConfigId** | **kotlin.String**| Either the unique id of the elements_config, or the URL-friendly key of the elements_config (i.e: the \&quot;slug\&quot;). |
 **userId** | **kotlin.String**| Either the unique id of the user, or the URL-friendly key of the user (i.e: the \&quot;slug\&quot;). |
 **elementsUserRoleRemove** | [**ElementsUserRoleRemove**](ElementsUserRoleRemove.md)|  |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="setConfigActive"></a>
## `setConfigActive`
Set Config Active

Updates the embed_config.

### Kotlin signature

```kotlin
fun setConfigActive(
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
