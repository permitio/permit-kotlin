# OrganizationsApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**cancelInvite**](OrganizationsApi.md#cancelInvite) | **DELETE** /v2/orgs/{org_id}/invites/{invite_id} | Cancel Invite
[**createOrganization**](OrganizationsApi.md#createOrganization) | **POST** /v2/orgs | Create Organization
[**deleteOrganization**](OrganizationsApi.md#deleteOrganization) | **DELETE** /v2/orgs/{org_id} | Delete Organization
[**getActiveOrganization**](OrganizationsApi.md#getActiveOrganization) | **GET** /v2/orgs/active/org | Get Active Organization
[**getOrganization**](OrganizationsApi.md#getOrganization) | **GET** /v2/orgs/{org_id} | Get Organization
[**inviteMembersToOrganization**](OrganizationsApi.md#inviteMembersToOrganization) | **POST** /v2/orgs/{org_id}/invites | Invite Members To Organization
[**listOrganizationInvites**](OrganizationsApi.md#listOrganizationInvites) | **GET** /v2/orgs/{org_id}/invites | List Organization Invites
[**listOrganizations**](OrganizationsApi.md#listOrganizations) | **GET** /v2/orgs | List Organizations
[**updateOrganization**](OrganizationsApi.md#updateOrganization) | **PATCH** /v2/orgs/{org_id} | Update Organization

<a name="cancelInvite"></a>
## `cancelInvite`
Cancel Invite

Cancels an invite that was sent to a new member.

### Kotlin signature

```kotlin
fun cancelInvite(
    orgId: String,
    inviteId: java.util.UUID,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **orgId** | **kotlin.String**| Either the unique id of the organization, or the URL-friendly key of the organization (i.e: the \&quot;slug\&quot;). |
 **inviteId** | **java.util.UUID**| Id of the invite to cancel |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="createOrganization"></a>
## `createOrganization`
Create Organization

Creates a new organization that will be owned by the authenticated actor (i.e: human team member or api key).

### Kotlin signature

```kotlin
fun createOrganization(organizationCreate: OrganizationCreate): OrganizationReadWithAPIKey
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **organizationCreate** | [**OrganizationCreate**](OrganizationCreate.md)|  |

### Return type

[**OrganizationReadWithAPIKey**](OrganizationReadWithAPIKey.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteOrganization"></a>
## `deleteOrganization`
Delete Organization

Deletes an organization (Permit.io account) and all its related data.

### Kotlin signature

```kotlin
fun deleteOrganization(orgId: String)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **orgId** | **kotlin.String**| Either the unique id of the organization, or the URL-friendly key of the organization (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getActiveOrganization"></a>
## `getActiveOrganization`
Get Active Organization

Gets a single organization (Permit.io account) matching the given org_id, if such org exists and can be accessed by the authenticated actor.

### Kotlin signature

```kotlin
fun getActiveOrganization(): OrganizationRead
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**OrganizationRead**](OrganizationRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getOrganization"></a>
## `getOrganization`
Get Organization

Gets a single organization (Permit.io account) matching the given org_id, if such org exists and can be accessed by the authenticated actor.

### Kotlin signature

```kotlin
fun getOrganization(orgId: String): OrganizationRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **orgId** | **kotlin.String**| Either the unique id of the organization, or the URL-friendly key of the organization (i.e: the \&quot;slug\&quot;). |

### Return type

[**OrganizationRead**](OrganizationRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="inviteMembersToOrganization"></a>
## `inviteMembersToOrganization`
Invite Members To Organization

Invite new members into the organization.

### Kotlin signature

```kotlin
fun inviteMembersToOrganization(
    orgId: String,
    inviteCreate: List<InviteCreate>,
    inviterName: String? = null,
    inviterEmail: String? = null,
): MultiInviteResult
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **orgId** | **kotlin.String**| Either the unique id of the organization, or the URL-friendly key of the organization (i.e: the \&quot;slug\&quot;). |
 **inviteCreate** | [**kotlin.collections.List&lt;InviteCreate&gt;**](InviteCreate.md)|  |
 **inviterName** | **kotlin.String**|  | [optional]
 **inviterEmail** | **kotlin.String**|  | [optional]

### Return type

[**MultiInviteResult**](MultiInviteResult.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="listOrganizationInvites"></a>
## `listOrganizationInvites`
List Organization Invites

Lists pending organization invites

### Kotlin signature

```kotlin
fun listOrganizationInvites(
    orgId: String,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<InviteRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **orgId** | **kotlin.String**| Either the unique id of the organization, or the URL-friendly key of the organization (i.e: the \&quot;slug\&quot;). |
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;InviteRead&gt;**](InviteRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listOrganizations"></a>
## `listOrganizations`
List Organizations

Lists all the organizations that can be accessed by the authenticated actor (i.e: human team member or api key).

### Kotlin signature

```kotlin
fun listOrganizations(
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<OrganizationRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;OrganizationRead&gt;**](OrganizationRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="updateOrganization"></a>
## `updateOrganization`
Update Organization

Updates the organization&#39;s profile.

### Kotlin signature

```kotlin
fun updateOrganization(
    orgId: String,
    organizationUpdate: OrganizationUpdate,
): OrganizationRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **orgId** | **kotlin.String**| Either the unique id of the organization, or the URL-friendly key of the organization (i.e: the \&quot;slug\&quot;). |
 **organizationUpdate** | [**OrganizationUpdate**](OrganizationUpdate.md)|  |

### Return type

[**OrganizationRead**](OrganizationRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
