# ProjectsApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**createProject**](ProjectsApi.md#createProject) | **POST** /v2/projects | Create Project
[**deleteProject**](ProjectsApi.md#deleteProject) | **DELETE** /v2/projects/{proj_id} | Delete Project
[**getProject**](ProjectsApi.md#getProject) | **GET** /v2/projects/{proj_id} | Get Project
[**listProjects**](ProjectsApi.md#listProjects) | **GET** /v2/projects | List Projects
[**updateProject**](ProjectsApi.md#updateProject) | **PATCH** /v2/projects/{proj_id} | Update Project

<a name="createProject"></a>
## `createProject`
Create Project

Creates a new project under the active organization.

### Kotlin signature

```kotlin
fun createProject(projectCreate: ProjectCreate): ProjectRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projectCreate** | [**ProjectCreate**](ProjectCreate.md)|  |

### Return type

[**ProjectRead**](ProjectRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteProject"></a>
## `deleteProject`
Delete Project

Deletes the project and all its related data.

### Kotlin signature

```kotlin
fun deleteProject(projId: String)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getProject"></a>
## `getProject`
Get Project

Gets a single project matching the given proj_id, if such project exists.

### Kotlin signature

```kotlin
fun getProject(projId: String): ProjectRead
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

<a name="listProjects"></a>
## `listProjects`
List Projects

Lists all the projects under the active organization.

### Kotlin signature

```kotlin
fun listProjects(
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<ProjectRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;ProjectRead&gt;**](ProjectRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="updateProject"></a>
## `updateProject`
Update Project

Updates the project.

### Kotlin signature

```kotlin
fun updateProject(
    projId: String,
    projectUpdate: ProjectUpdate,
): ProjectRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **projectUpdate** | [**ProjectUpdate**](ProjectUpdate.md)|  |

### Return type

[**ProjectRead**](ProjectRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
