# AuthenticationApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**devLogin**](AuthenticationApi.md#devLogin) | **POST** /v2/auth/devlogin | (DEV MODE) Login
[**elementsLoginAs**](AuthenticationApi.md#elementsLoginAs) | **POST** /v2/auth/elements_login_as | Elements Login As
[**login**](AuthenticationApi.md#login) | **POST** /v2/auth/login | Login
[**loginElements**](AuthenticationApi.md#loginElements) | **GET** /v2/auth/login_elements | Login Elements
[**logoutGet**](AuthenticationApi.md#logoutGet) | **GET** /v2/auth/logout | Logout Get
[**logoutPost**](AuthenticationApi.md#logoutPost) | **POST** /v2/auth/logout | Logout Post
[**me**](AuthenticationApi.md#me) | **GET** /v2/auth/me | Me
[**switchOrganization**](AuthenticationApi.md#switchOrganization) | **POST** /v2/auth/switch_org/{org_id} | Switch Organization

<a name="devLogin"></a>
## `devLogin`
(DEV MODE) Login

The dev-login endpoints allows a developer inside permit.io to log in with an email address.  THIS IS ONLY AVAILABLE IN DEV MODE.

### Kotlin signature

```kotlin
fun devLogin(devLogin: DevLogin)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **devLogin** | [**DevLogin**](DevLogin.md)|  |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="elementsLoginAs"></a>
## `elementsLoginAs`
Elements Login As

### Kotlin signature

```kotlin
fun elementsLoginAs(userLoginRequestInput: UserLoginRequestInput): EmbeddedLoginRequestOutput
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **userLoginRequestInput** | [**UserLoginRequestInput**](UserLoginRequestInput.md)|  |

### Return type

[**EmbeddedLoginRequestOutput**](EmbeddedLoginRequestOutput.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="login"></a>
## `login`
Login

The login endpoint allows the frontend app to exchange a user JWT with a user session. The user session is stored on an httpOnly + secure cookie.

### Kotlin signature

```kotlin
fun login(inviteCode: java.util.UUID? = null): LoginResult
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **inviteCode** | **java.util.UUID**| An optional invite code to an existing organization. If the invite code is provided and is valid, the member will gain access to that organization. | [optional]

### Return type

[**LoginResult**](LoginResult.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="loginElements"></a>
## `loginElements`
Login Elements

The login endpoint allows the frontend app to exchange a user JWT with a user session. The user session is stored on an httpOnly + secure cookie.

### Kotlin signature

```kotlin
fun loginElements(token: String): LoginResult
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **token** | **kotlin.String**|  |

### Return type

[**LoginResult**](LoginResult.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="logoutGet"></a>
## `logoutGet`
Logout Get

The logout endpoint deletes the session cookie of a logged in user and invalidates cached VCs.

### Kotlin signature

```kotlin
fun logoutGet()
```

### Parameters
This endpoint does not need any parameter.

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="logoutPost"></a>
## `logoutPost`
Logout Post

The logout endpoint deletes the session cookie of a logged in user and invalidates cached VCs.

### Kotlin signature

```kotlin
fun logoutPost()
```

### Parameters
This endpoint does not need any parameter.

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="me"></a>
## `me`
Me

### Kotlin signature

```kotlin
fun me(): AuthnMeRead
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**AuthnMeRead**](AuthnMeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="switchOrganization"></a>
## `switchOrganization`
Switch Organization

Allows the user to switch his active organization (manipulates the user&#39;s login session).  This route will return a new login cookie to the user.

### Kotlin signature

```kotlin
fun switchOrganization(orgId: java.util.UUID): LoginResult
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **orgId** | **java.util.UUID**| the organization id the user wishes to switch to as the active org on the session |

### Return type

[**LoginResult**](LoginResult.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json
