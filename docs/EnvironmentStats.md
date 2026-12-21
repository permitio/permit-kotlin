
# EnvironmentStats

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**key** | **kotlin.String** | A URL-friendly name of the environment (i.e: slug). You will be able to query later using this key instead of the id (UUID) of the environment. | 
**id** | **java.util.UUID** | Unique id of the environment |
**organizationId** | **java.util.UUID** | Organization ID. |
**projectId** | **java.util.UUID** | Unique id of the project that the environment belongs to. |
**createdAt** | **java.time.OffsetDateTime** | Creation time (ISO 8601). |
**updatedAt** | **java.time.OffsetDateTime** | Last update (ISO 8601). |
**name** | **kotlin.String** | The name of the environment | 
**pdpConfigs** | [**kotlin.collections.List&lt;PDPConfigRead&gt;**](PDPConfigRead.md) |  | 
**stats** | [**Statistics**](Statistics.md) |  | 
**description** | **kotlin.String** | an optional longer description of the environment |  [optional]
**customBranchName** | **kotlin.String** | when using gitops feature, an optional branch name for the environment |  [optional]
