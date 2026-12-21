# DecisionLogsApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**listPdpDecisionLogs**](DecisionLogsApi.md#listPdpDecisionLogs) | **GET** /v2/pdps/{proj_id}/{env_id}/decision-logs/{pdp_id} | List PDP Decisions

<a name="listPdpDecisionLogs"></a>
## `listPdpDecisionLogs`
List PDP Decisions

### Kotlin signature

```kotlin
fun listPdpDecisionLogs(
    projId: String,
    envId: String,
    pdpId: java.util.UUID,
    users: List<String>? = null,
    approved: kotlin.Boolean? = null,
    resources: List<String>? = null,
    timestampFrom: kotlin.Int? = null,
    timestampTo: kotlin.Int? = null,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): PaginatedResultOPADecisionLog
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **pdpId** | **java.util.UUID**| The unique id of the pdp |
**users** | **List&lt;String&gt;** | Filter by user IDs. | [optional]
 **approved** | **kotlin.Boolean**| Filter by approved decisions | [optional]
 **resources** | **kotlin.collections.List&lt;kotlin.String&gt;**| Filter by resources | [optional]
 **timestampFrom** | **kotlin.Int**| Filter by timestamp from | [optional]
 **timestampTo** | **kotlin.Int**| Filter by timestamp to | [optional]
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**PaginatedResultOPADecisionLog**](PaginatedResultOPADecisionLog.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json
