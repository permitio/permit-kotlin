
# LoginResult

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**loggedIn** | **kotlin.Boolean** | whether login was successful | 
**expiresAt** | **kotlin.Int** | when will the login session expire (the unix timestamp in seconds) | 
**activeOrgId** | **java.util.UUID** | Active organization after login. | [optional]
**inviteAttempt** | [**InviteAttemptResult**](InviteAttemptResult.md) |  |  [optional]
