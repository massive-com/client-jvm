
# GetOptionsV1OpenInterestUnderlying200ResponseResultsInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **date** | [**java.time.LocalDate**](java.time.LocalDate.md) | The trading day on which OPRA published this open interest figure, in YYYY-MM-DD format (America/New_York). Open interest is calculated after the close and published the next morning, so the figure dated D reflects positions as of the close of the previous trading session. |  |
| **openInterestCalls** | **kotlin.Long** | Total open interest across the underlying&#39;s call contracts. |  |
| **openInterestPuts** | **kotlin.Long** | Total open interest across the underlying&#39;s put contracts. |  |
| **openInterest** | **kotlin.Long** | Total open interest across every contract on the underlying. |  [optional] |
| **underlyingTicker** | **kotlin.String** | The ticker of the underlying (e.g., SPX). Totals cover every root on the underlying, so weekly roots (SPXW) and roots adjusted after a corporate action (AMCR1) are included. |  [optional] |



