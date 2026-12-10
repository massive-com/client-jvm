
# GetBenzingaV1LiveTranscripts200ResponseResultsInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **benzingaCallId** | **kotlin.String** | The unique identifier used by Benzinga for the conference call. |  |
| **benzingaTranscriptId** | **kotlin.String** | The identifier used by Benzinga for the transcript of this call. |  |
| **sequence** | **kotlin.Long** | The position of this sentence within its call. |  |
| **status** | **kotlin.String** | The type of row. Possible values: in_progress (a transcribed sentence), live_completed (a single row with no sentence that marks the end of the call), started (marks the start of a call). |  |
| **words** | [**kotlin.collections.List&lt;GetBenzingaV1LiveTranscripts200ResponseResultsInnerWordsInner&gt;**](GetBenzingaV1LiveTranscripts200ResponseResultsInnerWordsInner.md) | The individual words of the sentence. Each has text, confidence (0 to 1), and start and end offsets in milliseconds from the start of the call. |  |
| **callStartTime** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp (formatted as an ISO 8601 timestamp) when the conference call was scheduled to start. |  [optional] |
| **callTitle** | **kotlin.String** | The title of the conference call or earnings event. |  [optional] |
| **companyName** | **kotlin.String** | The name of the company holding the conference call. |  [optional] |
| **confidenceScore** | **kotlin.Double** | The confidence score of the transcription for this sentence, ranging from 0 to 1. |  [optional] |
| **created** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp (formatted as an ISO 8601 timestamp) when Benzinga created this transcript sentence. |  [optional] |
| **cusip** | **kotlin.String** | The CUSIP identifier of the company&#39;s stock. |  [optional] |
| **endOffsetMs** | **kotlin.Long** | The offset from the start of the call, in milliseconds, at which this sentence ends. |  [optional] |
| **exchange** | **kotlin.String** | The code of the exchange where the company&#39;s stock is listed. |  [optional] |
| **fiscalPeriod** | **kotlin.String** | The fiscal period the call covers. |  [optional] |
| **fiscalYear** | **kotlin.Long** | The fiscal year the call covers. |  [optional] |
| **isin** | **kotlin.String** | The International Securities Identification Number (ISIN) of the company&#39;s stock. |  [optional] |
| **lastUpdated** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp (formatted as an ISO 8601 timestamp) when this row was last updated. To fetch only new rows, filter with last_updated.gte and sort by last_updated ascending. |  [optional] |
| **sentence** | **kotlin.String** | The transcribed text of this sentence. |  [optional] |
| **speaker** | **kotlin.String** | The name or role of the person speaking this sentence, subject to availability. |  [optional] |
| **startOffsetMs** | **kotlin.Long** | The offset from the start of the call, in milliseconds, at which this sentence begins. |  [optional] |
| **ticker** | **kotlin.String** | The stock ticker symbol for the company associated with the conference call. |  [optional] |
| **transcriptionMode** | **kotlin.String** | The mode of transcription. |  [optional] |
| **webcastUrl** | **kotlin.String** | The URL to the live webcast of the conference call. |  [optional] |



