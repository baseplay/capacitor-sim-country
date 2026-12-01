import { WebPlugin } from '@capacitor/core';
import type { SimCountryPlugin, SimInfo } from './definitions';
export declare class SimCountryWeb extends WebPlugin implements SimCountryPlugin {
    getSimInfo(): Promise<SimInfo>;
}
