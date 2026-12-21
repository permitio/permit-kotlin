
# ResourceRead

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**key** | **kotlin.String** | A URL-friendly name of the resource (i.e: slug). You will be able to query later using this key instead of the id (UUID) of the resource. | 
**id** | **java.util.UUID** | Unique id of the resource |
**organizationId** | **java.util.UUID** | Organization ID. |
**projectId** | **java.util.UUID** | Unique id of the project that the resource belongs to. |
**environmentId** | **java.util.UUID** | Environment ID. |
**createdAt** | **java.time.OffsetDateTime** | Creation time (ISO 8601). |
**updatedAt** | **java.time.OffsetDateTime** | Last update (ISO 8601). |
**name** | **kotlin.String** | The name of the resource | 
**urn** | **kotlin.String** | The [URN](https://en.wikipedia.org/wiki/Uniform_Resource_Name) (Uniform Resource Name) of the resource |  [optional]
**description** | **kotlin.String** | Description of the resource. | [optional]
**actions** | [**kotlin.collections.Map&lt;kotlin.String, ActionBlockRead&gt;**](ActionBlockRead.md) |          A actions definition block, typically contained within a resource type definition block.         The actions represents the ways you can interact with a protected resource.          |  [optional]
**attributes** | [**kotlin.collections.Map&lt;kotlin.String, AttributeBlockRead&gt;**](AttributeBlockRead.md) | Attributes that each resource of this type defines, and can be used in your ABAC policies. |  [optional]
