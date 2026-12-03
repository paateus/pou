package defpackage;

import ads_mobile_sdk.bs0;
import ads_mobile_sdk.i2;
import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class gw3 {
    public static String b(i2 i2Var, bs0 bs0Var, long j, Integer num) {
        bs0Var.getClass();
        if (i2Var == null) {
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        String str = i2Var.n + "." + bs0Var.d() + "." + s80.y(j);
        if (i2Var.n0.length() <= 0) {
            return str;
        }
        String str2 = str + "." + i2Var.n0;
        if (num == null) {
            return str2;
        }
        return str2 + "." + num;
    }
}
