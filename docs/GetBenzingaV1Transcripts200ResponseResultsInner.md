
# GetBenzingaV1Transcripts200ResponseResultsInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **benzingaCallId** | **kotlin.String** | The unique identifier used by Benzinga for the conference call. |  |
| **lastUpdated** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp (formatted as an ISO 8601 timestamp, UTC, microsecond precision) when Massive received this version of the call&#39;s transcripts from Benzinga. A newer version (a growing live transcript, a final transcript, a correction) has a later value; delivering the same version again keeps its original time. Benzinga&#39;s own update time is not this value. |  |
| **benzingaTranscriptId** | **kotlin.String** | The identifier used by Benzinga for the transcript of this call. |  [optional] |
| **callTitle** | **kotlin.String** | The title of the conference call or earnings event. |  [optional] |
| **companyName** | **kotlin.String** | The name of the company holding the conference call. |  [optional] |
| **confidenceScore** | **kotlin.Double** | The confidence score of the transcription, ranging from 0 to 1. Benzinga sets it once the transcript is finished; 0 means it has not been measured. |  [optional] |
| **created** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp (formatted as an ISO 8601 timestamp) when Benzinga created the call record. |  [optional] |
| **description** | **kotlin.String** | Additional descriptive information about the conference call. |  [optional] |
| **duration** | **kotlin.Long** | The duration of the conference call in minutes. |  [optional] |
| **endTime** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp (formatted as an ISO 8601 timestamp) when the conference call ended, or null while it has not ended. |  [optional] |
| **exchange** | **kotlin.String** | The exchange where the company&#39;s stock is listed. |  [optional] |
| **fiscalPeriod** | **kotlin.String** | The fiscal period the call covers. |  [optional] |
| **fiscalYear** | **kotlin.Long** | The fiscal year the call covers. |  [optional] |
| **headline** | **kotlin.String** | A concise headline or summary describing the key themes and outcomes of the conference call. |  [optional] |
| **language** | **kotlin.String** | The language code of the transcript (e.g., en-US for US English). |  [optional] |
| **segments** | [**kotlin.collections.List&lt;GetBenzingaV1Transcripts200ResponseResultsInnerSegmentsInner&gt;**](GetBenzingaV1Transcripts200ResponseResultsInnerSegmentsInner.md) | The transcript&#39;s segments as Benzinga delivers them, in Benzinga&#39;s order, or null when Benzinga sends none. Each segment has segment_id (Benzinga&#39;s identifier of the segment within the transcript), speaker (empty for live transcripts), start_time and end_time (offsets in milliseconds as strings, exactly as Benzinga sends them, and can be negative; a live transcript uses the same clock as start_offset_ms and end_offset_ms in live-transcripts for the same call, while a non-live transcript is timed from its own recording, so its offsets are not comparable with live ones), confidence (the transcription confidence of the segment, 0 to 1), text, and sentiment (always 0 for live transcripts, which are not scored). |  [optional] |
| **startTime** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp (formatted as an ISO 8601 timestamp) when the conference call starts or started, as Benzinga reports it; a future time for a scheduled call. |  [optional] |
| **status** | **kotlin.String** | The status of the call: scheduled (on the calendar, not started), started or in_progress (live capture running), live_completed (live capture done, full-recording transcript pending), completed (processing finished; the final transcript), failed (capture or processing failed), invalid (not a usable call, such as a bad stream or the wrong event) or link_extraction_failed (no stream link found on the webcast page). A status can change: failed and invalid can become completed when Benzinga processes the call again. Other values may appear if Benzinga adds a status. A call that Benzinga deletes keeps its rows and last status here; /benzinga/v1/calls shows it as deleted. |  [optional] |
| **summary** | **kotlin.String** | Benzinga&#39;s summary of the call, as plain text, or null when it has none. It covers the whole call, not one transcript. |  [optional] |
| **summarySentiment** | **kotlin.Double** | The sentiment score Benzinga gives the call&#39;s summary, or null when it has none. |  [optional] |
| **ticker** | **kotlin.String** | The stock ticker symbol for the company associated with the conference call. |  [optional] |
| **transcriptText** | **kotlin.String** | The full text of the transcript, or null when the call has no transcript yet. |  [optional] |
| **transcriptionMode** | **kotlin.String** | The mode of transcription. Possible values: live (transcribed in real time during the call), non_live (transcribed from the recording after the call ended), or null. |  [optional] |
| **webcastUrl** | **kotlin.String** | The URL to the live webcast or recording of the conference call. |  [optional] |



