package defpackage;

import ads_mobile_sdk.bc;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ud3 {
    public static bc a(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return vz0.a(lowerCase, "app_open_ad") ? bc.d : (bc) Enum.valueOf(bc.class, str);
    }
}
