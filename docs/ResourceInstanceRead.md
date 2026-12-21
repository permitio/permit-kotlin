
# ResourceInstanceRead

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**key** | **kotlin.String** | A unique identifier by which Permit will identify the resource instance for permission checks. You will later pass this identifier to the &#x60;permit.check()&#x60; API. A key can be anything: for example the resource db id, a url slug, a UUID or anything else as long as it&#39;s unique on your end. The resource instance key must be url-friendly. | 
**resource** | **kotlin.String** | the *key* of the resource (type) of this resource instance. For example: if this resource instance is the annual budget document, the key of the resource might be &#x60;document&#x60;. | 
**id** | **java.util.UUID** | Unique id of the resource instance |
**organizationId** | **java.util.UUID** | Organization ID. |
**projectId** | **java.util.UUID** | Project ID. |
**environmentId** | **java.util.UUID** | Environment ID. |
**createdAt** | **java.time.OffsetDateTime** | Creation time (ISO 8601). |
**updatedAt** | **java.time.OffsetDateTime** | Last update (ISO 8601). |
**resourceId** | **java.util.UUID** | the id of the resource (type) of this resource instance. |
**tenant** | **kotlin.String** | the *key* of the tenant that this resource belongs to, used to enforce tenant boundaries in multi-tenant apps. |  [optional]
**tenantId** | **java.util.UUID** | the id of the tenant of this resource instance. |  [optional]
**attributes** | **kotlin.Any** | Resource attributes for ABAC policies. | [optional]
