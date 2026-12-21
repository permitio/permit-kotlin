
# OrganizationReadWithAPIKey

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**key** | **kotlin.String** | A URL-friendly name of the organization (i.e: slug). You will be able to query later using this key instead of the id (UUID) of the organization. | 
**id** | **java.util.UUID** | Unique id of the organization |
**createdAt** | **java.time.OffsetDateTime** | Creation time (ISO 8601). |
**updatedAt** | **java.time.OffsetDateTime** | Last update (ISO 8601). |
**name** | **kotlin.String** | The name of the organization, usually it&#39;s your company&#39;s name. | 
**settings** | **kotlin.Any** | the settings for this project |  [optional]
**apiKeyId** | **java.util.UUID** |  |  [optional]
**apiKeySecret** | **kotlin.String** |  |  [optional]
