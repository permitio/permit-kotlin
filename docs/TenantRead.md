
# TenantRead

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**key** | **kotlin.String** | A unique id by which Permit will identify the tenant. The tenant key must be url-friendly (slugified). | 
**id** | **java.util.UUID** | Unique id of the tenant |
**organizationId** | **java.util.UUID** | Organization ID. |
**projectId** | **java.util.UUID** | Unique id of the project that the tenant belongs to. |
**environmentId** | **java.util.UUID** | Unique id of the environment that the tenant belongs to. |
**createdAt** | **java.time.OffsetDateTime** | Creation time (ISO 8601). |
**updatedAt** | **java.time.OffsetDateTime** | Last update (ISO 8601). |
**lastActionAt** | **java.time.OffsetDateTime** | Last permission check (ISO 8601). |
**name** | **kotlin.String** | A descriptive name for the tenant | 
**description** | **kotlin.String** | an optional longer description of the tenant |  [optional]
**attributes** | **kotlin.Any** | Tenant attributes for ABAC policies. | [optional]
