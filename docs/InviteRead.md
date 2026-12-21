
# InviteRead

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**email** | **kotlin.String** | The invited member&#39;s email address | 
**role** | **kotlin.String** | The role the member will be assigned with | 
**id** | **java.util.UUID** | Unique id of the invite |
**organizationId** | **java.util.UUID** | Organization ID. |
**inviteCode** | **java.util.UUID** | The invite code that is sent to the member&#39;s email |
**createdAt** | **java.time.OffsetDateTime** | Creation time (ISO 8601). |
**status** | [**InviteStatus**](InviteStatus.md) | The status of the invite (pending, failed, etc) | 
**failedReason** | **kotlin.String** | if failed, the reason the invitation failed |  [optional]
