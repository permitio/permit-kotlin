
# OPAEngineDecisionLog

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**decisionId** | **java.util.UUID** |  |
**labels** | [**OPALabels**](OPALabels.md) |  | 
**timestamp** | **java.time.OffsetDateTime** |  |
**path** | **kotlin.String** |  | 
**metrics** | [**OPAMetrics**](OPAMetrics.md) |  | 
**engine** | [**inline**](#Engine) |  |  [optional]
**input** | **kotlin.Any** |  |  [optional]
**result** | **kotlin.Any** |  |  [optional]

<a name="Engine"></a>
## Enum: engine
Name | Value
---- | -----
engine | OPA
