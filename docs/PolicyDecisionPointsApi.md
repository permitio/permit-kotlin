# PolicyDecisionPointsApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**getAuthenticatingPdpConfigValues**](PolicyDecisionPointsApi.md#getAuthenticatingPdpConfigValues) | **POST** /v2/pdps/me/config | Get connected PDP configuration and push state
[**getAuthenticatingPdpConfigValuesLegacy**](PolicyDecisionPointsApi.md#getAuthenticatingPdpConfigValuesLegacy) | **GET** /v2/pdps/me/config | Get connected PDP configuration
[**getPdpConfigValues**](PolicyDecisionPointsApi.md#getPdpConfigValues) | **GET** /v2/pdps/{proj_id}/{env_id}/configs/{pdp_id}/values | Get PDP configuration
[**listPdpConfigs**](PolicyDecisionPointsApi.md#listPdpConfigs) | **GET** /v2/pdps/{proj_id}/{env_id}/configs | List PDP configurations
[**rotatePdpApiKey**](PolicyDecisionPointsApi.md#rotatePdpApiKey) | **POST** /v2/pdps/{proj_id}/{env_id}/configs/{pdp_id}/rotate-api-key | Rotate PDP API Key

<a name="getAuthenticatingPdpConfigValues"></a>
## `getAuthenticatingPdpConfigValues`
Get connected PDP configuration and push state

Gets the configuration values for the currently authenticated PDP container.  The PDP authenticates with an API key scoped to a given Permit.io environment. The system identifies the PDP via its API key and then returns all the configuration values required for the container to run correctly.  The config values returned are considered \&quot;overrides\&quot;, meaning they are overriding any default values given to the container by the user.

### Kotlin signature

```kotlin
fun getAuthenticatingPdpConfigValues(pdPStateUpdate: PDPStateUpdate): RemoteConfig
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **pdPStateUpdate** | [**PDPStateUpdate**](PDPStateUpdate.md)|  |

### Return type

[**RemoteConfig**](RemoteConfig.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="getAuthenticatingPdpConfigValuesLegacy"></a>
## `getAuthenticatingPdpConfigValuesLegacy`
Get connected PDP configuration

Gets the configuration values for the currently authenticated PDP container.  The PDP authenticates with an API key scoped to a given Permit.io environment. The system identifies the PDP via its API key and then returns all the configuration values required for the container to run correctly.  The config values returned are considered \&quot;overrides\&quot;, meaning they are overriding any default values given to the container by the user.

### Kotlin signature

```kotlin
fun getAuthenticatingPdpConfigValuesLegacy(): RemoteConfig
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**RemoteConfig**](RemoteConfig.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getPdpConfigValues"></a>
## `getPdpConfigValues`
Get PDP configuration

Gets the configuration values for the PDP container with id &#x60;pdp_id&#x60;.  The config values returned are considered \&quot;overrides\&quot;, meaning they are overriding any default values given to the container by the user.

### Kotlin signature

```kotlin
fun getPdpConfigValues(
    projId: String,
    envId: String,
    pdpId: java.util.UUID,
): RemoteConfig
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **pdpId** | **java.util.UUID**| The unique id of the pdp |

### Return type

[**RemoteConfig**](RemoteConfig.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listPdpConfigs"></a>
## `listPdpConfigs`
List PDP configurations

### Kotlin signature

```kotlin
fun listPdpConfigs(
    projId: String,
    envId: String,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<PDPConfigRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;PDPConfigRead&gt;**](PDPConfigRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="rotatePdpApiKey"></a>
## `rotatePdpApiKey`
Rotate PDP API Key

Rotates the API key of the PDP container with id &#x60;pdp_id&#x60;.  The rotation of the API key revokes the old API key and issues a new API key to the PDP.

### Kotlin signature

```kotlin
fun rotatePdpApiKey(
    projId: String,
    envId: String,
    pdpId: java.util.UUID,
): PDPConfigRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **pdpId** | **java.util.UUID**| The unique id of the pdp |

### Return type

[**PDPConfigRead**](PDPConfigRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json
