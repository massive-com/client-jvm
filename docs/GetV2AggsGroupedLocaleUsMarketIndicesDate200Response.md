
# GetV2AggsGroupedLocaleUsMarketIndicesDate200Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **adjusted** | **kotlin.Boolean** | Whether or not this response was adjusted for splits. |  |
| **queryCount** | **kotlin.Int** | The number of aggregates used to generate the response. |  |
| **requestId** | **kotlin.String** | A request id assigned by the server. |  |
| **resultsCount** | **kotlin.Int** | The total number of results for this request. |  |
| **status** | [**inline**](#Status) | The status of this request&#39;s response. DELAYED when the results are delayed by your plan. |  |
| **count** | **kotlin.Int** | The number of results. Omitted when there are none. |  [optional] |
| **nextUrl** | **kotlin.String** | If present, this value can be used to fetch the next page. |  [optional] |
| **results** | [**kotlin.collections.List&lt;GetV2AggsGroupedLocaleUsMarketIndicesDate200ResponseResultsInner&gt;**](GetV2AggsGroupedLocaleUsMarketIndicesDate200ResponseResultsInner.md) | The results for this request. Omitted when there are none. |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | OK, DELAYED |



