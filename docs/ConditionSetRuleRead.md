
# ConditionSetRuleRead

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **java.util.UUID** | Unique id of the condition set rule |
**key** | **kotlin.String** | A unique id by which Permit will identify this condition set rule. | 
**userSet** | **kotlin.String** | the userset that is currently granted permissions, i.e: all the users matching this rule are granted the permission on the resourceset | 
**permission** | **kotlin.String** | a permission that is currently granted to the userset *on* the resourceset. | 
**resourceSet** | **kotlin.String** | the resourceset that represents the resources that are currently granted for access, i.e: all the resources matching this rule can be accessed by the userset to perform the granted *permission* | 
**organizationId** | **java.util.UUID** | Organization ID. |
**projectId** | **java.util.UUID** | Project ID. |
**environmentId** | **java.util.UUID** | Environment ID. |
**createdAt** | **java.time.OffsetDateTime** | Creation time (ISO 8601). |
**updatedAt** | **java.time.OffsetDateTime** | Last update (ISO 8601). |
