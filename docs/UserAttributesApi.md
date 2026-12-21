# UserAttributesApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**createUserAttribute**](UserAttributesApi.md#createUserAttribute) | **POST** /v2/schema/{proj_id}/{env_id}/users/attributes | Create User Attribute
[**deleteUserAttribute**](UserAttributesApi.md#deleteUserAttribute) | **DELETE** /v2/schema/{proj_id}/{env_id}/users/attributes/{attribute_id} | Delete User Attribute
[**getUserAttribute**](UserAttributesApi.md#getUserAttribute) | **GET** /v2/schema/{proj_id}/{env_id}/users/attributes/{attribute_id} | Get User Attribute
[**listUserAttributes**](UserAttributesApi.md#listUserAttributes) | **GET** /v2/schema/{proj_id}/{env_id}/users/attributes | List User Attributes
[**updateUserAttribute**](UserAttributesApi.md#updateUserAttribute) | **PATCH** /v2/schema/{proj_id}/{env_id}/users/attributes/{attribute_id} | Update User Attribute

<a name="createUserAttribute"></a>
## `createUserAttribute`
Create User Attribute

Creates a new attribute for the User resource.

### Kotlin signature

```kotlin
fun createUserAttribute(
    projId: String,
    envId: String,
    resourceAttributeCreate: ResourceAttributeCreate,
    resourceId: String? = "__user",
): ResourceAttributeRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceAttributeCreate** | [**ResourceAttributeCreate**](ResourceAttributeCreate.md)|  |
 **resourceId** | **kotlin.String**|  | [optional] [default to &quot;__user&quot;]

### Return type

[**ResourceAttributeRead**](ResourceAttributeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteUserAttribute"></a>
## `deleteUserAttribute`
Delete User Attribute

Deletes the attribute and all its related data.  Note: If the attribute is used by policies, removing it will cause the attribute to evaluate as &#x60;undefined&#x60;.

### Kotlin signature

```kotlin
fun deleteUserAttribute(
    projId: String,
    envId: String,
    attributeId: String,
    resourceId: String? = "__user",
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **attributeId** | **kotlin.String**| Either the unique id of the attribute, or the URL-friendly key of the attribute (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**|  | [optional] [default to &quot;__user&quot;]
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getUserAttribute"></a>
## `getUserAttribute`
Get User Attribute

Gets a single attribute defined on the User resource, if such attribute exists.

### Kotlin signature

```kotlin
fun getUserAttribute(
    projId: String,
    envId: String,
    attributeId: String,
    resourceId: String? = "__user",
): ResourceAttributeRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **attributeId** | **kotlin.String**| Either the unique id of the attribute, or the URL-friendly key of the attribute (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**|  | [optional] [default to &quot;__user&quot;]

### Return type

[**ResourceAttributeRead**](ResourceAttributeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listUserAttributes"></a>
## `listUserAttributes`
List User Attributes

Lists all the attributes defined on the User resource.

### Kotlin signature

```kotlin
fun listUserAttributes(
    projId: String,
    envId: String,
    resourceId: String? = "__user",
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<ResourceAttributeRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**|  | [optional] [default to &quot;__user&quot;]
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;ResourceAttributeRead&gt;**](ResourceAttributeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="updateUserAttribute"></a>
## `updateUserAttribute`
Update User Attribute

Partially updates the attribute defined on the User resource. Fields that will be provided will be completely overwritten.

### Kotlin signature

```kotlin
fun updateUserAttribute(
    projId: String,
    envId: String,
    attributeId: String,
    resourceAttributeUpdate: ResourceAttributeUpdate,
    resourceId: String? = "__user",
): ResourceAttributeRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **attributeId** | **kotlin.String**| Either the unique id of the attribute, or the URL-friendly key of the attribute (i.e: the \&quot;slug\&quot;). |
 **resourceAttributeUpdate** | [**ResourceAttributeUpdate**](ResourceAttributeUpdate.md)|  |
 **resourceId** | **kotlin.String**|  | [optional] [default to &quot;__user&quot;]

### Return type

[**ResourceAttributeRead**](ResourceAttributeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
