
# GetBenzingaV1Calls200ResponseResultsInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **benzingaCallId** | **kotlin.String** | The unique identifier used by Benzinga for the conference call. |  |
| **lastUpdated** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp (formatted as an ISO 8601 timestamp, UTC, microsecond precision) when Massive received this version of the call from Benzinga. A newer version of the call has a later value; delivering the same version again keeps its original time. Benzinga&#39;s own update time is not this value. |  |
| **callTitle** | **kotlin.String** | The title of the conference call or earnings event. |  [optional] |
| **companyName** | **kotlin.String** | The name of the company holding the conference call. |  [optional] |
| **created** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp (formatted as an ISO 8601 timestamp) when Benzinga created the call record. |  [optional] |
| **description** | **kotlin.String** | Additional descriptive information about the conference call. |  [optional] |
| **duration** | **kotlin.Long** | The duration of the conference call in minutes. |  [optional] |
| **endTime** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp (formatted as an ISO 8601 timestamp) when the conference call ended, or null while it has not ended. |  [optional] |
| **exchange** | **kotlin.String** | The exchange where the company&#39;s stock is listed. |  [optional] |
| **fiscalPeriod** | **kotlin.String** | The fiscal period the call covers. |  [optional] |
| **fiscalYear** | **kotlin.Long** | The fiscal year the call covers. |  [optional] |
| **headline** | **kotlin.String** | A concise headline or summary describing the key themes and outcomes of the conference call. |  [optional] |
| **startTime** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp (formatted as an ISO 8601 timestamp) when the conference call starts or started, as Benzinga reports it; a future time for a scheduled call. |  [optional] |
| **status** | **kotlin.String** | The status of the call: scheduled (on the calendar, not started), started or in_progress (live capture running), live_completed (live capture done, full-recording transcript pending), completed (processing finished; the final transcript), failed (capture or processing failed), invalid (not a usable call, such as a bad stream or the wrong event), link_extraction_failed (no stream link found on the webcast page) or deleted (removed by Benzinga, which clears everything but the call ID and start time, so look for it by benzinga_call_id or status, not by ticker). A status can change: failed, invalid and deleted calls can become completed when Benzinga processes the call again. Other values may appear if Benzinga adds a status. |  [optional] |
| **ticker** | **kotlin.String** | The stock ticker symbol for the company associated with the conference call. |  [optional] |
| **webcastUrl** | **kotlin.String** | The URL to the live webcast or recording of the conference call. |  [optional] |



