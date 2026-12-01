# @baseplay/capacitor-sim-country

Reads the SIM and network country and operator on Android, with no runtime permission.

It wraps `TelephonyManager.getSimCountryIso()`, `getSimOperator()`, `getNetworkCountryIso()` and `getNetworkOperator()`. None of these need a permission, so the plugin's `AndroidManifest.xml` declares no `uses-permission` and your app's permission prompts and store listing stay unchanged.

Supports Capacitor 8 (Android API 24+).

## Platform behaviour

- Android: real values. Fields are `null` when the OS returns an empty string, there is no SIM, or there is no telephony service. The call never rejects.
- iOS: no native code. iOS 16.4+ returns placeholder carrier values, so `getSimInfo()` resolves with every field `null`.
- Web: resolves with every field `null`.

## Install

`dist/` is committed, so no build step runs on install. Pin a tag:

```bash
npm i github:baseplay/capacitor-sim-country#v1.0.0
npx cap sync
```

## Usage

```ts
import { SimCountry } from '@baseplay/capacitor-sim-country';

const { simCountry, networkCountry, mcc } = await SimCountry.getSimInfo();
```

## API

<docgen-index>

* [`getSimInfo()`](#getsiminfo)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### getSimInfo()

```typescript
getSimInfo() => any
```

Read the SIM and network country and operator.

Android only, and needs no runtime permission. On iOS and the web this
resolves with every field `null` (iOS 16.4+ returns placeholder carrier
values, so nothing is read). Never rejects.

**Returns:** <code>any</code>

**Since:** 1.0.0

--------------------


### Interfaces


#### SimInfo

| Prop                  | Type                        | Description                                                                                                                               |
| --------------------- | --------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| **`simCountry`**      | <code>string \| null</code> | ISO 3166-1 alpha-2 country of the SIM card, uppercase (e.g. `ZA`). `null` when unavailable.                                               |
| **`simOperator`**     | <code>string \| null</code> | MCC+MNC digits of the SIM operator (e.g. `65501`). `null` when unavailable.                                                               |
| **`mcc`**             | <code>string \| null</code> | Mobile country code: first 3 digits of `simOperator`.                                                                                     |
| **`mnc`**             | <code>string \| null</code> | Mobile network code: remaining digits of `simOperator`.                                                                                   |
| **`networkCountry`**  | <code>string \| null</code> | ISO 3166-1 alpha-2 country of the network the device is registered on, uppercase. `null` when unavailable (no signal, flight mode, CDMA). |
| **`networkOperator`** | <code>string \| null</code> | MCC+MNC digits of the registered network operator.                                                                                        |
| **`networkMcc`**      | <code>string \| null</code> | Mobile country code: first 3 digits of `networkOperator`.                                                                                 |

</docgen-api>
