
# GetOptionsOpenClose200Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **close** | **kotlin.Double** | The close price for the symbol in the given time period. |  |
| **from** | [**java.time.LocalDate**](java.time.LocalDate.md) | The requested date. |  |
| **high** | **kotlin.Double** | The highest price for the symbol in the given time period. |  |
| **low** | **kotlin.Double** | The lowest price for the symbol in the given time period. |  |
| **&#x60;open&#x60;** | **kotlin.Double** | The open price for the symbol in the given time period. |  |
| **status** | **kotlin.String** | The status of this request&#39;s response. |  |
| **symbol** | **kotlin.String** | The exchange symbol that this item is traded under. |  |
| **volume** | **kotlin.Double** | The trading volume of the symbol in the given time period. |  |
| **afterHours** | **kotlin.Double** | The close price of the ticker symbol in after hours trading. |  [optional] |
| **otc** | **kotlin.Boolean** | Whether or not this aggregate is for an OTC ticker. This field will be left off if false. |  [optional] |
| **overnightTrading** | **kotlin.Double** | The first price of the ticker symbol in overnight trading. |  [optional] |
| **preMarket** | **kotlin.Double** | The open price of the ticker symbol in pre-market trading. |  [optional] |



