# ResourceAttributesApi

[Client setup and authentication](../README.md#configure-the-client) · [API index](README.md)

Method | HTTP request | Description
------------- | ------------- | -------------
[**createResourceAttribute**](ResourceAttributesApi.md#createResourceAttribute) | **POST** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/attributes | Create Resource Attribute
[**deleteResourceAttribute**](ResourceAttributesApi.md#deleteResourceAttribute) | **DELETE** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/attributes/{attribute_id} | Delete Resource Attribute
[**getResourceAttribute**](ResourceAttributesApi.md#getResourceAttribute) | **GET** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/attributes/{attribute_id} | Get Resource Attribute
[**listResourceAttributes**](ResourceAttributesApi.md#listResourceAttributes) | **GET** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/attributes | List Resource Attributes
[**updateResourceAttribute**](ResourceAttributesApi.md#updateResourceAttribute) | **PATCH** /v2/schema/{proj_id}/{env_id}/resources/{resource_id}/attributes/{attribute_id} | Update Resource Attribute

<a name="createResourceAttribute"></a>
## `createResourceAttribute`
Create Resource Attribute

Creates a new attribute as part of the resource definition.

### Kotlin signature

```kotlin
fun createResourceAttribute(
    projId: String,
    envId: String,
    resourceId: String,
    resourceAttributeCreate: ResourceAttributeCreate,
): ResourceAttributeRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **resourceAttributeCreate** | [**ResourceAttributeCreate**](ResourceAttributeCreate.md)|  |

### Return type

[**ResourceAttributeRead**](ResourceAttributeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="deleteResourceAttribute"></a>
## `deleteResourceAttribute`
Delete Resource Attribute

Deletes the attribute and all its related data.  Note: If the attribute is used by policies, removing it will cause the attribute to evaluate as &#x60;undefined&#x60;.

### Kotlin signature

```kotlin
fun deleteResourceAttribute(
    projId: String,
    envId: String,
    resourceId: String,
    attributeId: String,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **attributeId** | **kotlin.String**| Either the unique id of the attribute, or the URL-friendly key of the attribute (i.e: the \&quot;slug\&quot;). |
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

null (empty response body)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getResourceAttribute"></a>
## `getResourceAttribute`
Get Resource Attribute

Gets a single attribute defined on the resource, if such attribute exists.

### Kotlin signature

```kotlin
fun getResourceAttribute(
    projId: String,
    envId: String,
    resourceId: String,
    attributeId: String,
): ResourceAttributeRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **attributeId** | **kotlin.String**| Either the unique id of the attribute, or the URL-friendly key of the attribute (i.e: the \&quot;slug\&quot;). |

### Return type

[**ResourceAttributeRead**](ResourceAttributeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="listResourceAttributes"></a>
## `listResourceAttributes`
List Resource Attributes

Lists all the attributes defined on the resource.

### Kotlin signature

```kotlin
fun listResourceAttributes(
    projId: String,
    envId: String,
    resourceId: String,
    page: kotlin.Int? = 1,
    perPage: kotlin.Int? = 30,
): List<ResourceAttributeRead>
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **page** | **kotlin.Int**| Page number of the results to fetch, starting at 1. | [optional] [default to 1]
 **perPage** | **kotlin.Int**| The number of results per page (max 100). | [optional] [default to 30]

### Return type

[**kotlin.collections.List&lt;ResourceAttributeRead&gt;**](ResourceAttributeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="updateResourceAttribute"></a>
## `updateResourceAttribute`
Update Resource Attribute

Partially updates the attribute defined on a resource. Fields that will be provided will be completely overwritten.

### Kotlin signature

```kotlin
fun updateResourceAttribute(
    projId: String,
    envId: String,
    resourceId: String,
    attributeId: String,
    resourceAttributeUpdate: ResourceAttributeUpdate,
): ResourceAttributeRead
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **projId** | **kotlin.String**| Either the unique id of the project, or the URL-friendly key of the project (i.e: the \&quot;slug\&quot;). |
 **envId** | **kotlin.String**| Either the unique id of the environment, or the URL-friendly key of the environment (i.e: the \&quot;slug\&quot;). |
 **resourceId** | **kotlin.String**| Either the unique id of the resource, or the URL-friendly key of the resource (i.e: the \&quot;slug\&quot;). |
 **attributeId** | **kotlin.String**| Either the unique id of the attribute, or the URL-friendly key of the attribute (i.e: the \&quot;slug\&quot;). |
 **resourceAttributeUpdate** | [**ResourceAttributeUpdate**](ResourceAttributeUpdate.md)|  |

### Return type

[**ResourceAttributeRead**](ResourceAttributeRead.md)

### Authorization

[Bearer token](../README.md#configure-the-client)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json
