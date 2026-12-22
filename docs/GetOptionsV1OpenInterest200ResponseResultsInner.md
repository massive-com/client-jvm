
# GetOptionsV1OpenInterest200ResponseResultsInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **date** | [**java.time.LocalDate**](java.time.LocalDate.md) | The trading day on which OPRA published this open interest figure, in YYYY-MM-DD format (America/New_York). Open interest is calculated after the close and published the next morning, so the figure dated D reflects positions as of the close of the previous trading session. |  |
| **ticker** | **kotlin.String** | The options ticker symbol (e.g., O:SPY260123C00687000). |  |
| **contractType** | **kotlin.String** | The contract type. Possible values: call, put. |  [optional] |
| **expirationDate** | [**java.time.LocalDate**](java.time.LocalDate.md) | The date the contract expires (formatted as YYYY-MM-DD). |  [optional] |
| **openInterest** | **kotlin.Long** | The number of outstanding contracts that have not been closed or exercised, as of the last open interest update of the day. |  [optional] |
| **root** | **kotlin.String** | The OCC root symbol of the contract (e.g., SPXW). Differs from the underlying for weekly roots and for contracts adjusted after a corporate action (e.g., AMCR1). |  [optional] |
| **strikePrice** | **kotlin.Double** | The strike price of the contract. |  [optional] |
| **underlyingTicker** | **kotlin.String** | The ticker of the contract&#39;s underlying (e.g., SPX). Weekly and adjusted roots are folded in, so SPXW contracts report SPX and AMCR1 contracts report AMCR; see root to tell them apart. |  [optional] |



