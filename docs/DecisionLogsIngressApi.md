# DecisionLogsIngressApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**insertOpaDecisionLogs**](DecisionLogsIngressApi.md#insertOpaDecisionLogs) | **POST** /v2/decision-logs/ingress | OPA Decision Logs Ingress

<a name="insertOpaDecisionLogs"></a>
## `insertOpaDecisionLogs`
OPA Decision Logs Ingress

This ingress endpoint captures OPA decision logs.

### Kotlin signature

```kotlin
fun insertOpaDecisionLogs(requestBody: List<kotlin.Any>)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **requestBody** | **kotlin.collections.List&lt;kotlin.Any&gt;**|  |

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
