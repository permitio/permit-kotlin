
# AuthnMeUserRead

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **java.util.UUID** |  |
**key** | **kotlin.String** |  | 
**orgId** | **java.util.UUID** |  |
**projectId** | **java.util.UUID** |  |
**envId** | **java.util.UUID** |  |
**tenantId** | **java.util.UUID** |  |
**email** | **kotlin.String** | Email of the user controlling this account | 
**actorType** | [**inline**](#ActorType) |  |  [optional]
**name** | **kotlin.String** | Name of this user |  [optional]
**givenName** | **kotlin.String** | Given name of the user |  [optional]
**familyName** | **kotlin.String** | Family name of the user |  [optional]
**picture** | **kotlin.String** | URL to picture, photo, or avatar of the user that controls this account. |  [optional]
**isOnboarding** | **kotlin.Boolean** | Defaults to false | [optional]
**onboardingStep** | [**inline**](#OnboardingStep) |  |  [optional]

<a name="ActorType"></a>
## Enum: actor_type
Name | Value
---- | -----
actorType | user

<a name="OnboardingStep"></a>
## Enum: onboarding_step
Name | Value
---- | -----
onboardingStep | done
