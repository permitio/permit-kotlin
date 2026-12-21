
# WebhookRead

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **java.util.UUID** | Unique id of the webhook |
**organizationId** | **java.util.UUID** | Organization ID. |
**projectId** | **java.util.UUID** | Unique id of the project that the webhook belongs to. |
**environmentId** | **java.util.UUID** | Unique id of the environment that the webhook belongs to. |
**createdAt** | **java.time.OffsetDateTime** | Creation time (ISO 8601). |
**updatedAt** | **java.time.OffsetDateTime** | Last update (ISO 8601). |
**url** | **kotlin.String** | The url to POST the webhook to |
