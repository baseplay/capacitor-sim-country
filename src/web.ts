import { WebPlugin } from '@capacitor/core';

import type { SimCountryPlugin, SimInfo } from './definitions';

export class SimCountryWeb extends WebPlugin implements SimCountryPlugin {
  async getSimInfo(): Promise<SimInfo> {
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
