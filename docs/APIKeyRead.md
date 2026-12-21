
# APIKeyRead

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**organizationId** | **java.util.UUID** |  |
**ownerType** | [**APIKeyOwnerType**](APIKeyOwnerType.md) |  | 
**id** | **java.util.UUID** |  |
**createdAt** | **java.time.OffsetDateTime** |  |
**projectId** | **java.util.UUID** |  |  [optional]
**environmentId** | **java.util.UUID** |  |  [optional]
**objectType** | [**MemberAccessObj**](MemberAccessObj.md) |  |  [optional]
**accessLevel** | [**MemberAccessLevel**](MemberAccessLevel.md) |  |  [optional]
**secret** | **kotlin.String** |  |  [optional]
**createdByMember** | [**OrgMemberRead**](OrgMemberRead.md) |  |  [optional]
**lastUsedAt** | **java.time.OffsetDateTime** |  |  [optional]
