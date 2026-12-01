package co.baseplay.capacitor.simcountry;

import android.content.Context;
import android.telephony.TelephonyManager;

/**
 * Reads SIM and network country/operator from TelephonyManager. None of these
 * getters need a permission. Never throws: failures yield all nulls.
 */
public class SimCountry {

    /** Plain result holder; every field may be null. */
    public static class Info {

        public String simCountry;
        public String simOperator;
        public String mcc;
        public String mnc;
        public String networkCountry;
        public String networkOperator;
        public String networkMcc;
    }

    public Info read(Context context) {
        try {
            TelephonyManager tm = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
            if (tm == null) {
                return new Info();
            }
            return build(
                tm.getSimCountryIso(),
                tm.getSimOperator(),
                tm.getNetworkCountryIso(),
                tm.getNetworkOperator()
            );
        } catch (Exception e) {
            return new Info();
        }
    }

    Info build(String simCountryIso, String simOperator, String networkCountryIso, String networkOperator) {
        Info info = new Info();
        info.simCountry = upper(simCountryIso);
        info.simOperator = digits(simOperator);
        info.networkCountry = upper(networkCountryIso);
        info.networkOperator = digits(networkOperator);
        if (info.simOperator != null && info.simOperator.length() >= 4) {
            info.mcc = info.simOperator.substring(0, 3);
            info.mnc = info.simOperator.substring(3);
        }
        if (info.networkOperator != null && info.networkOperator.length() >= 3) {
            info.networkMcc = info.networkOperator.substring(0, 3);
        }
        return info;
    }

    static String upper(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed.toUpperCase(java.util.Locale.ROOT);
    }

    static String digits(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
