# AuditElementsDataApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**elementsListAuditLogs**](AuditElementsDataApi.md#elementsListAuditLogs) | **GET** /v2/elements/{proj_id}/{env_id}/config/{elements_config_id}/data/audit_logs | List audit logs

<a name="elementsListAuditLogs"></a>
## `elementsListAuditLogs`
List audit logs

Lists audit logs for for specific elements config (tenant scope)

### Kotlin signature

```kotlin
fun elementsListAuditLogs(
    projId: String,
    envId: String,
    elementsConfigId: String,
    search: String? = null,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): PaginatedResultAuditLog
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **elementsConfigId** | **kotlin.String**| Either the unique id of the elements_config, or the URL-friendly key of the elements_config (i.e: the \&quot;slug\&quot;). |
 **search** | **kotlin.String**| Text search for the email field | [optional]
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**PaginatedResultAuditLog**](PaginatedResultAuditLog.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json
