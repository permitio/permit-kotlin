
# ProjectRead

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**key** | **kotlin.String** | A URL-friendly name of the project (i.e: slug). You will be able to query later using this key instead of the id (UUID) of the project. | 
**id** | **java.util.UUID** | Unique id of the project |
**organizationId** | **java.util.UUID** | Organization ID. |
**createdAt** | **java.time.OffsetDateTime** | Creation time (ISO 8601). |
**updatedAt** | **java.time.OffsetDateTime** | Last update (ISO 8601). |
**name** | **kotlin.String** | The name of the project | 
**urnNamespace** | **kotlin.String** | Optional namespace for URNs. If empty, URNs will be generated from project key. |  [optional]
**description** | **kotlin.String** | a longer description outlining the project objectives |  [optional]
**settings** | **kotlin.Any** | the settings for this project |  [optional]
**activePolicyRepoId** | **java.util.UUID** | Active policy repository ID. | [optional]
