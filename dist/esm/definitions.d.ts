export interface SimInfo {
    /**
     * ISO 3166-1 alpha-2 country of the SIM card, uppercase (e.g. `ZA`).
     * `null` when unavailable.
     */
    simCountry: string | null;
    /**
     * MCC+MNC digits of the SIM operator (e.g. `65501`). `null` when unavailable.
     */
    simOperator: string | null;
    /**
     * Mobile country code: first 3 digits of `simOperator`.
     */
    mcc: string | null;
    /**
     * Mobile network code: remaining digits of `simOperator`.
     */
    mnc: string | null;
    /**
     * ISO 3166-1 alpha-2 country of the network the device is registered on,
     * uppercase. `null` when unavailable (no signal, flight mode, CDMA).
     */
    networkCountry: string | null;
    /**
     * MCC+MNC digits of the registered network operator.
     */
    networkOperator: string | null;
    /**
     * Mobile country code: first 3 digits of `networkOperator`.
     */
    networkMcc: string | null;
}
export interface SimCountryPlugin {
    /**
     * Read the SIM and network country and operator.
     *
     * Android only, and needs no runtime permission. On iOS and the web this
     * resolves with every field `null` (iOS 16.4+ returns placeholder carrier
     * values, so nothing is read). Never rejects.
     *
     * @since 1.0.0
     */
    getSimInfo(): Promise<SimInfo>;
}
