
# ResourceActionRead

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | **kotlin.String** | The name of the action | 
**key** | **kotlin.String** | A URL-friendly name of the action (i.e: slug). You will be able to query later using this key instead of the id (UUID) of the action. | 
**id** | **java.util.UUID** | Unique id of the action |
**permissionName** | **kotlin.String** | The name of the action, prefixed by the resource the action is acting upon. | 
**organizationId** | **java.util.UUID** | Organization ID. |
**projectId** | **java.util.UUID** | Unique id of the project that the action belongs to. |
**environmentId** | **java.util.UUID** | Unique id of the environment that the action belongs to. |
**resourceId** | **java.util.UUID** | Unique id of the resource that the action belongs to. |
**createdAt** | **java.time.OffsetDateTime** | Creation time (ISO 8601). |
**updatedAt** | **java.time.OffsetDateTime** | Last update (ISO 8601). |
**description** | **kotlin.String** | Description of the action. | [optional]
