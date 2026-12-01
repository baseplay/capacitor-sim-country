package co.baseplay.capacitor.simcountry;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/**
 * Capacitor bridge for the SimCountry plugin. The logic lives in
 * {@link SimCountry}; this class only maps plugin calls onto it.
 */
@CapacitorPlugin(name = "SimCountry")
public class SimCountryPlugin extends Plugin {

    private final SimCountry implementation = new SimCountry();

    @PluginMethod
    public void getSimInfo(PluginCall call) {
        SimCountry.Info info;
        try {
            info = implementation.read(getContext());
        } catch (Exception e) {
            info = new SimCountry.Info();
        }
        JSObject result = new JSObject();
        result.put("simCountry", info.simCountry == null ? JSObject.NULL : info.simCountry);
        result.put("simOperator", info.simOperator == null ? JSObject.NULL : info.simOperator);
        result.put("mcc", info.mcc == null ? JSObject.NULL : info.mcc);
        result.put("mnc", info.mnc == null ? JSObject.NULL : info.mnc);
        result.put("networkCountry", info.networkCountry == null ? JSObject.NULL : info.networkCountry);
        result.put("networkOperator", info.networkOperator == null ? JSObject.NULL : info.networkOperator);
        result.put("networkMcc", info.networkMcc == null ? JSObject.NULL : info.networkMcc);
        call.resolve(result);
    }
}
