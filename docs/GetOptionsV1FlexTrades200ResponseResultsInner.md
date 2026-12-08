
# GetOptionsV1FlexTrades200ResponseResultsInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **exchange** | **kotlin.Int** | The exchange ID. See Exchanges mapping for details. |  |
| **id** | **kotlin.String** | The unique identifier for this print, composed of the SIP timestamp and the sequence number. Matches the id of the admin message it was parsed from. |  |
| **message** | **kotlin.String** | The administrative message text as distributed by OPRA. |  |
| **recordType** | **kotlin.String** | Possible values: single_leg (a standalone FLEX trade), package (the header of a multi-leg package, carrying the net package price), package_leg (one FLEX leg of a package). |  |
| **sequenceNumber** | **kotlin.Long** | The sequence number represents the sequence in which admin events happened. These are increasing and unique, but will not always be sequential. |  |
| **timestamp** | **kotlin.Long** | The SIP timestamp in Unix nanoseconds. |  |
| **adjustsId** | **kotlin.String** | On an ADJ or ADJ% print, the id of the intraday print it adjusts. |  [optional] |
| **cancelsId** | **kotlin.String** | On a cancel, the id of the print it cancels. Always omitted for now: Cboe, the only exchange parsed so far, publishes no FLEX cancels. |  [optional] |
| **clearingSymbol** | **kotlin.String** | The OCC clearing symbol as printed (e.g. 4SPY). Omitted on package headers. |  [optional] |
| **closingPrice** | **kotlin.Double** | The underlying closing price on an ADJ or ADJ% print. |  [optional] |
| **contractType** | **kotlin.String** | Possible values: call, put. Omitted on package headers. |  [optional] |
| **date** | [**java.time.LocalDate**](java.time.LocalDate.md) | The trade date (formatted as YYYY-MM-DD). |  [optional] |
| **delta** | **kotlin.Double** | The delta of a DAC or ADJ print. |  [optional] |
| **dollarStrikePrice** | **kotlin.Double** | The strike price converted to dollars on an ADJ% print. |  [optional] |
| **equityLegCount** | **kotlin.Int** | The number of package legs that are stock trades, not reported as FLEX prints. Set on package headers only. |  [optional] |
| **exerciseStyle** | **kotlin.String** | Possible values: american, european. Omitted on a package header whose legs mix exercise styles. |  [optional] |
| **expirationDate** | [**java.time.LocalDate**](java.time.LocalDate.md) | The contract expiration date (formatted as YYYY-MM-DD). Omitted on package headers. |  [optional] |
| **finalPrice** | **kotlin.Double** | The final dollar premium of an ADJ or ADJ% print: price + (closing_price - reference_price) * delta for ADJ, the printed dollar price for ADJ%. Omitted when the per-leg result is not a real premium: on legs of packages where the exchange printed the same ±1 package delta on every leg, and when the result is negative. |  [optional] |
| **legCount** | **kotlin.Int** | The total number of legs in the package, including standard (listed) option and equity legs that are not printed as FLEX text. Set on package headers and legs. |  [optional] |
| **legNumber** | **kotlin.Int** | The position of the leg in its package, starting at 1. Set on package legs only. |  [optional] |
| **messageType** | **kotlin.String** | Whether the print reports a trade or cancels one. Possible values: last_sale, cancel. |  [optional] |
| **packageId** | **kotlin.String** | The id of the package header. Set on package headers and their legs, including the after-close ADJ print of a leg. When the exchange prints the same header twice and splits the legs between the copies, only the first header is returned and all legs carry its id. |  [optional] |
| **price** | **kotlin.Double** | The premium as printed. On a package header, the net package price, which may be negative. |  [optional] |
| **priceFormat** | **kotlin.String** | How price and strike_price are expressed. Possible values: dollars, percent (of the underlying&#39;s closing value). Omitted on package headers. |  [optional] |
| **priceType** | **kotlin.String** | Possible values: standard, delta_adjusted_initial (an intraday DAC print), delta_adjusted_final (the after-close ADJ print of a DAC trade), percent_adjusted (the after-close ADJ% print of a percent trade). Omitted on package headers. |  [optional] |
| **referencePrice** | **kotlin.Double** | The underlying reference price of a DAC or ADJ print. |  [optional] |
| **retransmission** | **kotlin.Boolean** | True if this record was retransmitted. Omitted when false. |  [optional] |
| **settlement** | **kotlin.String** | Possible values: am, pm, asian. Omitted on a package header whose legs mix settlements, or that does not print a settlement. |  [optional] |
| **propertySize** | **kotlin.Long** | The number of contracts. On a package header, the package quantity; a leg&#39;s size may differ from it in ratio packages. |  [optional] |
| **standardLegCount** | **kotlin.Int** | The number of package legs that are standard (listed) options, reported as regular trades rather than FLEX prints. Set on package headers only. |  [optional] |
| **strikePrice** | **kotlin.Double** | The strike price, in dollars, or in percent of the underlying close when price_format is percent. Omitted on package headers. |  [optional] |
| **underlyingTicker** | **kotlin.String** | The underlying symbol as printed by the exchange. Omitted on a package header whose legs are on different underlyings. |  [optional] |



