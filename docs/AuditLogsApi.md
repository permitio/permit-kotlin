# AuditLogsApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**getDetailedAuditLog**](AuditLogsApi.md#getDetailedAuditLog) | **GET** /v2/pdps/{proj_id}/{env_id}/audit_logs/{log_id} | Get detailed audit log
[**listAuditLogs**](AuditLogsApi.md#listAuditLogs) | **GET** /v2/pdps/{proj_id}/{env_id}/audit_logs | List Audit Logs

<a name="getDetailedAuditLog"></a>
## `getDetailedAuditLog`
Get detailed audit log

### Kotlin signature

```kotlin
fun getDetailedAuditLog(
    projId: String,
    envId: String,
    logId: java.util.UUID,
): DetailedAuditLog
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **logId** | **java.util.UUID**| The unique id of the audit log |

### Return type

[**DetailedAuditLog**](DetailedAuditLog.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listAuditLogs"></a>
## `listAuditLogs`
List Audit Logs

### Kotlin signature

```kotlin
fun listAuditLogs(
    projId: String,
    envId: String,
    pdpId: java.util.UUID? = null,
    users: List<String>? = null,
    decision: kotlin.Boolean? = null,
    resources: List<String>? = null,
    tenant: String? = null,
    action: String? = null,
    timestampFrom: kotlin.Int? = null,
    timestampTo: kotlin.Int? = null,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): PaginatedResultAuditLog
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **pdpId** | **java.util.UUID**| Filter by pdp config id | [optional]
**users** | **List&lt;String&gt;** | Filter by user keys or emails. | [optional]
 **decision** | **kotlin.Boolean**| Filter by decision result | [optional]
 **resources** | **kotlin.collections.List&lt;kotlin.String&gt;**| Filter by resources | [optional]
 **tenant** | **kotlin.String**| Filter by tenant | [optional]
 **action** | **kotlin.String**| Filter by action | [optional]
 **timestampFrom** | **kotlin.Int**| Filter by timestamp from | [optional]
 **timestampTo** | **kotlin.Int**| Filter by timestamp to | [optional]
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**PaginatedResultAuditLog**](PaginatedResultAuditLog.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json
