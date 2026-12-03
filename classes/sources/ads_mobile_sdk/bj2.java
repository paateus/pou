package ads_mobile_sdk;

import android.text.TextUtils;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bj2 {
    public final String a;
    public final String b;

    public bj2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static bj2 a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            kn.a("Name is null or empty");
            return null;
        }
        if (!TextUtils.isEmpty(str2)) {
            return new bj2(str, str2);
        }
        kn.a("Version is null or empty");
        return null;
    }
}
