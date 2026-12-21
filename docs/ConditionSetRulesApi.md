# ConditionSetRulesApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**assignSetPermissions**](ConditionSetRulesApi.md#assignSetPermissions) | **POST** /v2/facts/{proj_id}/{env_id}/set_rules | Assign Set Permissions
[**listSetPermissions**](ConditionSetRulesApi.md#listSetPermissions) | **GET** /v2/facts/{proj_id}/{env_id}/set_rules | List Set Permissions
[**unassignSetPermissions**](ConditionSetRulesApi.md#unassignSetPermissions) | **DELETE** /v2/facts/{proj_id}/{env_id}/set_rules | Unassign Set Permissions

<a name="assignSetPermissions"></a>
## `assignSetPermissions`
Assign Set Permissions

Grant permissions to a user set *on* a resource set.  If the permission is already granted, it is skipped.

### Kotlin signature

```kotlin
fun assignSetPermissions(
    projId: String,
    envId: String,
    conditionSetRuleCreate: ConditionSetRuleCreate,
): List<ConditionSetRuleRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **conditionSetRuleCreate** | [**ConditionSetRuleCreate**](ConditionSetRuleCreate.md)|  |

### Return type

[**kotlin.collections.List&lt;ConditionSetRuleRead&gt;**](ConditionSetRuleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="listSetPermissions"></a>
## `listSetPermissions`
List Set Permissions

Lists the condition set rules matching the filter. - If the &#x60;user_set&#x60; filter is present, will only return the permissions set of that user set. - If the &#x60;permission&#x60; filter is present, will only return the permissions sets that equals to the queried permission. - If the &#x60;resource_set&#x60; filter is present, will only return the permissions set of that resource set.

### Kotlin signature

```kotlin
fun listSetPermissions(
    projId: String,
    envId: String,
    userSet: String? = null,
    permission: String? = null,
    resourceSet: String? = null,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<ConditionSetRuleRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **userSet** | **kotlin.String**| optional user set filter, will only return rules where the permission is granted to this user set | [optional]
 **permission** | **kotlin.String**| optional permission filter, will only return condition set rules granting this permission | [optional]
 **resourceSet** | **kotlin.String**| optional resource set filter, will only return rules where the permission is granted on this resource set | [optional]
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;ConditionSetRuleRead&gt;**](ConditionSetRuleRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="unassignSetPermissions"></a>
## `unassignSetPermissions`
Unassign Set Permissions

Revokes permissions to a user set *on* a resource set.  If the permission is not granted, it is skipped.

### Kotlin signature

```kotlin
fun unassignSetPermissions(
    projId: String,
    envId: String,
    conditionSetRuleRemove: ConditionSetRuleRemove,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **conditionSetRuleRemove** | [**ConditionSetRuleRemove**](ConditionSetRuleRemove.md)|  |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
