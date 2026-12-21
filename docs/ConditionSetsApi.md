# ConditionSetsApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**createConditionSet**](ConditionSetsApi.md#createConditionSet) | **POST** /v2/schema/{proj_id}/{env_id}/condition_sets | Create Condition Set
[**deleteConditionSet**](ConditionSetsApi.md#deleteConditionSet) | **DELETE** /v2/schema/{proj_id}/{env_id}/condition_sets/{condition_set_id} | Delete Condition Set
[**getConditionSet**](ConditionSetsApi.md#getConditionSet) | **GET** /v2/schema/{proj_id}/{env_id}/condition_sets/{condition_set_id} | Get Condition Set
[**listConditionSets**](ConditionSetsApi.md#listConditionSets) | **GET** /v2/schema/{proj_id}/{env_id}/condition_sets | List Condition Sets
[**updateConditionSet**](ConditionSetsApi.md#updateConditionSet) | **PATCH** /v2/schema/{proj_id}/{env_id}/condition_sets/{condition_set_id} | Update Condition Set

<a name="createConditionSet"></a>
## `createConditionSet`
Create Condition Set

Creates a new condition set (can be either a user set or a resource set).

### Kotlin signature

```kotlin
fun createConditionSet(
    projId: String,
    envId: String,
    conditionSetCreate: ConditionSetCreate,
): ConditionSetRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **conditionSetCreate** | [**ConditionSetCreate**](ConditionSetCreate.md)|  |

### Return type

[**ConditionSetRead**](ConditionSetRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteConditionSet"></a>
## `deleteConditionSet`
Delete Condition Set

Deletes a condition set and all its related data. This includes any permissions granted to said condition set (i.e: any matching condition set rules).

### Kotlin signature

```kotlin
fun deleteConditionSet(
    projId: String,
    envId: String,
    conditionSetId: String,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **conditionSetId** | **kotlin.String**| Either the unique id of the condition set, or the URL-friendly key of the condition set (i.e: the \&quot;slug\&quot;). |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getConditionSet"></a>
## `getConditionSet`
Get Condition Set

Gets a single condition set, if such condition set exists.

### Kotlin signature

```kotlin
fun getConditionSet(
    projId: String,
    envId: String,
    conditionSetId: String,
): ConditionSetRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **conditionSetId** | **kotlin.String**| Either the unique id of the condition set, or the URL-friendly key of the condition set (i.e: the \&quot;slug\&quot;). |

### Return type

[**ConditionSetRead**](ConditionSetRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listConditionSets"></a>
## `listConditionSets`
List Condition Sets

Lists all condition sets matching a filter.

### Kotlin signature

```kotlin
fun listConditionSets(
    projId: String,
    envId: String,
    type: ConditionSetType? = null,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<ConditionSetRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
**type** | **ConditionSetType** | Limit results to this condition set type. | [optional]
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;ConditionSetRead&gt;**](ConditionSetRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="updateConditionSet"></a>
## `updateConditionSet`
Update Condition Set

Partially updates a condition set. Fields that will be provided will be completely overwritten.

### Kotlin signature

```kotlin
fun updateConditionSet(
    projId: String,
    envId: String,
    conditionSetId: String,
    conditionSetUpdate: ConditionSetUpdate,
): ConditionSetRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **conditionSetId** | **kotlin.String**| Either the unique id of the condition set, or the URL-friendly key of the condition set (i.e: the \&quot;slug\&quot;). |
 **conditionSetUpdate** | [**ConditionSetUpdate**](ConditionSetUpdate.md)|  |

### Return type

[**ConditionSetRead**](ConditionSetRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
