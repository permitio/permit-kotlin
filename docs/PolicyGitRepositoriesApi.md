# PolicyGitRepositoriesApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**activatePolicyRepo**](PolicyGitRepositoriesApi.md#activatePolicyRepo) | **PUT** /v2/projects/{proj_id}/repos/{repo_id}/activate | Activate Policy Repo
[**createPolicyRepo**](PolicyGitRepositoriesApi.md#createPolicyRepo) | **POST** /v2/projects/{proj_id}/repos | Create Policy Repo
[**deletePolicyRepo**](PolicyGitRepositoriesApi.md#deletePolicyRepo) | **DELETE** /v2/projects/{proj_id}/repos/{repo_id} | Delete Policy Repo
[**disableActivePolicyRepo**](PolicyGitRepositoriesApi.md#disableActivePolicyRepo) | **PUT** /v2/projects/{proj_id}/repos/disable | Disable Active Policy Repo
[**getActivePolicyRepo**](PolicyGitRepositoriesApi.md#getActivePolicyRepo) | **GET** /v2/projects/{proj_id}/repos/active | Get Active Policy Repo
[**getPolicyRepo**](PolicyGitRepositoriesApi.md#getPolicyRepo) | **GET** /v2/projects/{proj_id}/repos/{repo_id} | Get Policy Repo
[**listPolicyRepos**](PolicyGitRepositoriesApi.md#listPolicyRepos) | **GET** /v2/projects/{proj_id}/repos | List Policy Repos

<a name="activatePolicyRepo"></a>
## `activatePolicyRepo`
Activate Policy Repo

Disable the currently active policy repo, this action means to turn off the gitops feature. If there is no active policy repo, this action will do nothing.

### Kotlin signature

```kotlin
fun activatePolicyRepo(
    projId: String,
    repoId: String,
): ProjectRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **repoId** | **kotlin.String**| Either the unique id of the policy repo, or the URL-friendly key of the policy repo (i.e: the \&quot;slug\&quot;). |

### Return type

[**ProjectRead**](ProjectRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="createPolicyRepo"></a>
## `createPolicyRepo`
Create Policy Repo

Creates a new policy repository configuration under a given project. The given repository is created with status &#39;pending&#39;, it will be changed and used as the &#39;active&#39; repository for the policy only after a successful attempt to use it. The repository main branch must be present in the remote.

### Kotlin signature

```kotlin
fun createPolicyRepo(
    projId: String,
    policyRepoCreate: PolicyRepoCreate,
): PolicyRepoRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **policyRepoCreate** | [**PolicyRepoCreate**](PolicyRepoCreate.md)|  |

### Return type

[**PolicyRepoRead**](PolicyRepoRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deletePolicyRepo"></a>
## `deletePolicyRepo`
Delete Policy Repo

Deletes an environment and all its related data.

### Kotlin signature

```kotlin
fun deletePolicyRepo(
    projId: String,
    repoId: String,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **repoId** | **kotlin.String**| Either the unique id of the policy repo, or the URL-friendly key of the policy repo (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="disableActivePolicyRepo"></a>
## `disableActivePolicyRepo`
Disable Active Policy Repo

Disable the currently active policy repo, this action means to turn off the gitops feature. If there is no active policy repo, this action will do nothing.

### Kotlin signature

```kotlin
fun disableActivePolicyRepo(projId: String): ProjectRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |

### Return type

[**ProjectRead**](ProjectRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getActivePolicyRepo"></a>
## `getActivePolicyRepo`
Get Active Policy Repo

Gets the currently active repository, if such repository exists.

### Kotlin signature

```kotlin
fun getActivePolicyRepo(projId: String): PolicyRepoRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |

### Return type

[**PolicyRepoRead**](PolicyRepoRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getPolicyRepo"></a>
## `getPolicyRepo`
Get Policy Repo

Gets a single repository matching the given repo_id, if such repository exists.

### Kotlin signature

```kotlin
fun getPolicyRepo(
    projId: String,
    repoId: String,
): PolicyRepoRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **repoId** | **kotlin.String**| Either the unique id of the policy repo, or the URL-friendly key of the policy repo (i.e: the \&quot;slug\&quot;). |

### Return type

[**PolicyRepoRead**](PolicyRepoRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listPolicyRepos"></a>
## `listPolicyRepos`
List Policy Repos

Lists all the policy repositories under a given project.

### Kotlin signature

```kotlin
fun listPolicyRepos(
    projId: String,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<PolicyRepoRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;PolicyRepoRead&gt;**](PolicyRepoRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json
