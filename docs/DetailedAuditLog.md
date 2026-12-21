
# DetailedAuditLog

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **java.util.UUID** |  |
**rawData** | [**RawData**](RawData.md) |  | 
**action** | **kotlin.String** |  | 
**timestamp** | **java.time.OffsetDateTime** |  |
**query** | **kotlin.String** |  | 
**pdpConfigId** | **java.util.UUID** |  |
**envId** | **java.util.UUID** |  |
**projectId** | **java.util.UUID** |  |
**orgId** | **java.util.UUID** |  |
**objects** | [**AuditLogObjects**](AuditLogObjects.md) |  | 
**input** | **kotlin.Any** |  |  [optional]
**result** | **kotlin.Any** |  |  [optional]
**context** | **kotlin.Any** |  |  [optional]
**userKey** | **kotlin.String** |  |  [optional]
**userEmail** | **kotlin.String** |  |  [optional]
**userName** | **kotlin.String** |  |  [optional]
**resourceType** | **kotlin.String** |  |  [optional]
**tenant** | **kotlin.String** |  |  [optional]
**decision** | **kotlin.Boolean** |  |  [optional]
**reason** | **kotlin.String** |  |  [optional]
