# OPALDataApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**getAllData**](OPALDataApi.md#getAllData) | **GET** /v2/internal/opal_data/{org_id}/{proj_id}/{env_id} | Get All Data
[**getDataForRole**](OPALDataApi.md#getDataForRole) | **GET** /v2/internal/opal_data/{org_id}/{proj_id}/{env_id}/roles/{role_id} | Get Data For Role
[**getDataForSetRule**](OPALDataApi.md#getDataForSetRule) | **GET** /v2/internal/opal_data/{org_id}/{proj_id}/{env_id}/condition_set_rules/{user_set_id}/{resource_set_id} | Get Data For Set Rule
[**getDataForUser**](OPALDataApi.md#getDataForUser) | **GET** /v2/internal/opal_data/{org_id}/{proj_id}/{env_id}/users/{user_id} | Get Data For User

<a name="getAllData"></a>
## `getAllData`
Get All Data

### Kotlin signature

```kotlin
fun getAllData(
    orgId: java.util.UUID,
    projId: java.util.UUID,
    envId: java.util.UUID,
    internalUpdateCache: kotlin.Boolean? = false,
): FullData
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **orgId** | **java.util.UUID**| Either the unique id of the organization, or the URL-friendly key of the organization (i.e: the \&quot;slug\&quot;). |
 **projId** | **java.util.UUID**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **java.util.UUID**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **internalUpdateCache** | **kotlin.Boolean**|  | [optional] [default to false]

### Return type

[**FullData**](FullData.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getDataForRole"></a>
## `getDataForRole`
Get Data For Role

### Kotlin signature

```kotlin
fun getDataForRole(
    orgId: java.util.UUID,
    projId: java.util.UUID,
    envId: java.util.UUID,
    roleId: java.util.UUID,
): RoleData
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **orgId** | **java.util.UUID**| Either the unique id of the organization, or the URL-friendly key of the organization (i.e: the \&quot;slug\&quot;). |
 **projId** | **java.util.UUID**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **java.util.UUID**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **roleId** | **java.util.UUID**|  |

### Return type

[**RoleData**](RoleData.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getDataForSetRule"></a>
## `getDataForSetRule`
Get Data For Set Rule

return permission assignment data between user sets and resource sets (i.e: condition set rules data)

### Kotlin signature

```kotlin
fun getDataForSetRule(
    orgId: java.util.UUID,
    projId: java.util.UUID,
    envId: java.util.UUID,
    userSetId: java.util.UUID,
    resourceSetId: java.util.UUID,
): Map<String, List<String>>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **orgId** | **java.util.UUID**| Either the unique id of the organization, or the URL-friendly key of the organization (i.e: the \&quot;slug\&quot;). |
 **projId** | **java.util.UUID**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **java.util.UUID**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **userSetId** | **java.util.UUID**|  |
 **resourceSetId** | **java.util.UUID**|  |

### Return type

**kotlin.collections.Map&lt;kotlin.String, kotlin.collections.List&lt;kotlin.String&gt;&gt;**

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getDataForUser"></a>
## `getDataForUser`
Get Data For User

### Kotlin signature

```kotlin
fun getDataForUser(
    orgId: java.util.UUID,
    projId: java.util.UUID,
    envId: java.util.UUID,
    userId: java.util.UUID,
): UserData
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **orgId** | **java.util.UUID**| Either the unique id of the organization, or the URL-friendly key of the organization (i.e: the \&quot;slug\&quot;). |
 **projId** | **java.util.UUID**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **java.util.UUID**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **userId** | **java.util.UUID**|  |

### Return type

[**UserData**](UserData.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json
