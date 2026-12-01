var capacitorSimCountry = (function (exports, core) {
    'use strict';

    // iOS has no native implementation (iOS 16.4+ returns placeholder carrier
    // values), so it shares the web fallback and resolves with all nulls.
    const SimCountry = core.registerPlugin('SimCountry', {
        web: () => Promise.resolve().then(function () { return web; }).then((m) => new m.SimCountryWeb()),
        ios: () => Promise.resolve().then(function () { return web; }).then((m) => new m.SimCountryWeb()),
    });

    class SimCountryWeb extends core.WebPlugin {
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

    var web = /*#__PURE__*/Object.freeze({
        __proto__: null,
        SimCountryWeb: SimCountryWeb
    });

    exports.SimCountry = SimCountry;

    return exports;

})({}, capacitorExports);
//# sourceMappingURL=plugin.js.map
