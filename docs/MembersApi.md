# MembersApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteOrganizationMember**](MembersApi.md#deleteOrganizationMember) | **DELETE** /v2/members/{member_id} | Delete Organization Member
[**getAuthenticatedMember**](MembersApi.md#getAuthenticatedMember) | **GET** /v2/members/me | Get the authenticated account member
[**getOrganizationMember**](MembersApi.md#getOrganizationMember) | **GET** /v2/members/{member_id} | Get Organization Member
[**listOrganizationMembers**](MembersApi.md#listOrganizationMembers) | **GET** /v2/members | List Organization Members
[**updateOrganizationMember**](MembersApi.md#updateOrganizationMember) | **PATCH** /v2/members/{member_id} | Update Organization Member

<a name="deleteOrganizationMember"></a>
## `deleteOrganizationMember`
Delete Organization Member

Deletes an account member matching the given id or email address. The member will be removed from the active account in permit.io.  If the member is the only member in its account (organization), returns 400 (bad request), due to nobody remains with access to the account, meaning deletion of the entire account (org). To completely remove an account, call DELETE &#x60;/orgs/{org}&#x60;.

### Kotlin signature

```kotlin
fun deleteOrganizationMember(memberId: String)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **memberId** | **kotlin.String**| Either the unique id (UUID) of the account member, or the email address of the account member. |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAuthenticatedMember"></a>
## `getAuthenticatedMember`
Get the authenticated account member

Gets the authenticated account member&#39;s details.

### Kotlin signature

```kotlin
fun getAuthenticatedMember(): OrgMemberRead
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**OrgMemberRead**](OrgMemberRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getOrganizationMember"></a>
## `getOrganizationMember`
Get Organization Member

Gets a single account member by its id or email address. matching the given member, if no such member exists under the current active account (organization), returns 404.

### Kotlin signature

```kotlin
fun getOrganizationMember(memberId: String): OrgMemberRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **memberId** | **kotlin.String**| Either the unique id (UUID) of the account member, or the email address of the account member. |

### Return type

[**OrgMemberRead**](OrgMemberRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listOrganizationMembers"></a>
## `listOrganizationMembers`
List Organization Members

Lists all the account members that have access to the current active account. The active account/organization is determined by the API Key used or by the authenticated session id.

### Kotlin signature

```kotlin
fun listOrganizationMembers(
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<OrgMemberRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;OrgMemberRead&gt;**](OrgMemberRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="updateOrganizationMember"></a>
## `updateOrganizationMember`
Update Organization Member

Updates an account member&#39;s settings.

### Kotlin signature

```kotlin
fun updateOrganizationMember(
    memberId: String,
    orgMemberUpdate: OrgMemberUpdate,
): OrgMemberRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **memberId** | **kotlin.String**| Either the unique id (UUID) of the account member, or the email address of the account member. |
 **orgMemberUpdate** | [**OrgMemberUpdate**](OrgMemberUpdate.md)|  |

### Return type

[**OrgMemberRead**](OrgMemberRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
