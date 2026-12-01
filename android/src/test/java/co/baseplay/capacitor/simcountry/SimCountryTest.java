package co.baseplay.capacitor.simcountry;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class SimCountryTest {

    private final SimCountry simCountry = new SimCountry();

    @Test
    public void build_uppercasesAndSplitsMccMnc() {
        SimCountry.Info info = simCountry.build("za", "65501", "za", "65502");
        assertEquals("ZA", info.simCountry);
        assertEquals("65501", info.simOperator);
        assertEquals("655", info.mcc);
        assertEquals("01", info.mnc);
        assertEquals("ZA", info.networkCountry);
        assertEquals("65502", info.networkOperator);
        assertEquals("655", info.networkMcc);
    }

    @Test
    public void build_emptyStringsBecomeNull() {
        SimCountry.Info info = simCountry.build("", "", "", "");
        assertNull(info.simCountry);
        assertNull(info.simOperator);
        assertNull(info.mcc);
        assertNull(info.mnc);
        assertNull(info.networkCountry);
        assertNull(info.networkOperator);
        assertNull(info.networkMcc);
    }
}
