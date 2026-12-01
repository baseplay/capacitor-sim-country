import { WebPlugin } from '@capacitor/core';
export class SimCountryWeb extends WebPlugin {
    async getSimInfo() {
        return {
            simCountry: null,
            simOperator: null,
            mcc: null,
            mnc: null,
            networkCountry: null,
            networkOperator: null,
            networkMcc: null,
        };
    }
}
//# sourceMappingURL=web.js.map