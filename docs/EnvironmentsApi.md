# EnvironmentsApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**createEnvironment**](EnvironmentsApi.md#createEnvironment) | **POST** /v2/projects/{proj_id}/envs | Create Environment
[**deleteEnvironment**](EnvironmentsApi.md#deleteEnvironment) | **DELETE** /v2/projects/{proj_id}/envs/{env_id} | Delete Environment
[**getEnvironment**](EnvironmentsApi.md#getEnvironment) | **GET** /v2/projects/{proj_id}/envs/{env_id} | Get Environment
[**listEnvironments**](EnvironmentsApi.md#listEnvironments) | **GET** /v2/projects/{proj_id}/envs | List Environments
[**statsEnvironments**](EnvironmentsApi.md#statsEnvironments) | **GET** /v2/projects/{proj_id}/envs/{env_id}/stats | Stats Environments
[**updateEnvironment**](EnvironmentsApi.md#updateEnvironment) | **PATCH** /v2/projects/{proj_id}/envs/{env_id} | Update Environment

<a name="createEnvironment"></a>
## `createEnvironment`
Create Environment

Creates a new environment under a given project.

### Kotlin signature

```kotlin
fun createEnvironment(
    projId: String,
    environmentCreate: EnvironmentCreate,
): EnvironmentRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **environmentCreate** | [**EnvironmentCreate**](EnvironmentCreate.md)|  |

### Return type

[**EnvironmentRead**](EnvironmentRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteEnvironment"></a>
## `deleteEnvironment`
Delete Environment

Deletes an environment and all its related data.

### Kotlin signature

```kotlin
fun deleteEnvironment(
    projId: String,
    envId: String,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getEnvironment"></a>
## `getEnvironment`
Get Environment

Gets a single environment matching the given env_id, if such environment exists.

### Kotlin signature

```kotlin
fun getEnvironment(
    projId: String,
    envId: String,
): EnvironmentRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |

### Return type

[**EnvironmentRead**](EnvironmentRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listEnvironments"></a>
## `listEnvironments`
List Environments

Lists all the environments under a given project.

### Kotlin signature

```kotlin
fun listEnvironments(
    projId: String,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<EnvironmentRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;EnvironmentRead&gt;**](EnvironmentRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="statsEnvironments"></a>
## `statsEnvironments`
Stats Environments

### Kotlin signature

```kotlin
fun statsEnvironments(
    projId: String,
    envId: String,
): EnvironmentStats
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |

### Return type

[**EnvironmentStats**](EnvironmentStats.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="updateEnvironment"></a>
## `updateEnvironment`
Update Environment

Updates the environment.

### Kotlin signature

```kotlin
fun updateEnvironment(
    projId: String,
    envId: String,
    environmentUpdate: EnvironmentUpdate,
): EnvironmentRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **environmentUpdate** | [**EnvironmentUpdate**](EnvironmentUpdate.md)|  |

### Return type

[**EnvironmentRead**](EnvironmentRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
