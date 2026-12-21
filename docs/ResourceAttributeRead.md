
# ResourceAttributeRead

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**type** | [**AttributeType**](AttributeType.md) | The type of the attribute, we currently support: &#x60;bool&#x60;, &#x60;number&#x60; (ints, floats), &#x60;time&#x60; (a timestamp), &#x60;string&#x60;, and &#x60;json&#x60;. | 
**key** | **kotlin.String** | A URL-friendly name of the attribute (i.e: slug). You will be able to query later using this key instead of the id (UUID) of the attribute. | 
**id** | **java.util.UUID** | Unique id of the attribute |
**resourceId** | **java.util.UUID** | Unique id of the resource that the attribute belongs to. |
**resourceKey** | **kotlin.String** | A URL-friendly name of the resource (i.e: slug). You will be able to query later using this key instead of the id (UUID) of the resource. | 
**organizationId** | **java.util.UUID** | Organization ID. |
**projectId** | **java.util.UUID** | Unique id of the project that the attribute belongs to. |
**environmentId** | **java.util.UUID** | Environment ID. |
**createdAt** | **java.time.OffsetDateTime** | Creation time (ISO 8601). |
**updatedAt** | **java.time.OffsetDateTime** | Last update (ISO 8601). |
**description** | **kotlin.String** | Description of the attribute. | [optional]
