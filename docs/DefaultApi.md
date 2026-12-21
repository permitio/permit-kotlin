# DefaultApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**dummy**](DefaultApi.md#dummy) | **GET** /v2/stress/dummy | Dummy
[**dummyDb**](DefaultApi.md#dummyDb) | **GET** /v2/stress/db/dummy | Dummy Db
[**getOrganizationV2StressDbOrganizationGet**](DefaultApi.md#getOrganizationV2StressDbOrganizationGet) | **GET** /v2/stress/db/organization | Get Organization
[**getOrganizationWithAuthn**](DefaultApi.md#getOrganizationWithAuthn) | **GET** /v2/stress/db/organization_auth | Get Organization With Authn
[**getOrganizationWithAuthz**](DefaultApi.md#getOrganizationWithAuthz) | **GET** /v2/stress/db/organization_authz | Get Organization With Authz

<a name="dummy"></a>
## `dummy`
Dummy

### Kotlin signature

```kotlin
fun dummy(): kotlin.Any
```

### Parameters
This endpoint does not need any parameter.

### Return type

**kotlin.Any**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="dummyDb"></a>
## `dummyDb`
Dummy Db

### Kotlin signature

```kotlin
fun dummyDb(): kotlin.Any
```

### Parameters
This endpoint does not need any parameter.

### Return type

**kotlin.Any**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getOrganizationV2StressDbOrganizationGet"></a>
## `getOrganizationV2StressDbOrganizationGet`
Get Organization

### Kotlin signature

```kotlin
fun getOrganizationV2StressDbOrganizationGet(): OrganizationRead
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**OrganizationRead**](OrganizationRead.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getOrganizationWithAuthn"></a>
## `getOrganizationWithAuthn`
Get Organization With Authn

### Kotlin signature

```kotlin
fun getOrganizationWithAuthn(): OrganizationRead
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**OrganizationRead**](OrganizationRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getOrganizationWithAuthz"></a>
## `getOrganizationWithAuthz`
Get Organization With Authz

### Kotlin signature

```kotlin
fun getOrganizationWithAuthz(): OrganizationRead
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**OrganizationRead**](OrganizationRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json
