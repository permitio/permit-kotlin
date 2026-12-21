# PolicyApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**getOpalDataSources**](PolicyApi.md#getOpalDataSources) | **GET** /v2/opal/data/config | Get Opal Data Sources
[**getOpalDataSourcesOpalDataConfigGet**](PolicyApi.md#getOpalDataSourcesOpalDataConfigGet) | **GET** /opal/data/config | Get Opal Data Sources

<a name="getOpalDataSources"></a>
## `getOpalDataSources`
Get Opal Data Sources

### Kotlin signature

```kotlin
fun getOpalDataSources(token: String? = null): DataSourceConfig
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **token** | **kotlin.String**|  | [optional]

### Return type

[**DataSourceConfig**](DataSourceConfig.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getOpalDataSourcesOpalDataConfigGet"></a>
## `getOpalDataSourcesOpalDataConfigGet`
Get Opal Data Sources

### Kotlin signature

```kotlin
fun getOpalDataSourcesOpalDataConfigGet(token: String? = null): DataSourceConfig
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **token** | **kotlin.String**|  | [optional]

### Return type

[**DataSourceConfig**](DataSourceConfig.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json
