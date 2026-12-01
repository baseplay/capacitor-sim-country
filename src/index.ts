import { registerPlugin } from '@capacitor/core';

import type { SimCountryPlugin } from './definitions';

// iOS has no native implementation (iOS 16.4+ returns placeholder carrier
// values), so it shares the web fallback and resolves with all nulls.
const SimCountry = registerPlugin<SimCountryPlugin>('SimCountry', {
  web: () => import('./web').then((m) => new m.SimCountryWeb()),
  ios: () => import('./web').then((m) => new m.SimCountryWeb()),
});

export * from './definitions';
export { SimCountry };
