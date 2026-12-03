package defpackage;

import ads_mobile_sdk.cs0;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class an3 {
    public static cs0 a(Context context, String str) {
        if (str == null || context == null) {
            return null;
        }
        try {
            if ("FireTVFOSDAT".equals(str)) {
                return new cs0(context);
            }
            return null;
        } catch (Exception e) {
            Log.e("OMIDLIB", "Error creating attestation mechanism: ".concat(str), e);
            return null;
        }
    }
}
