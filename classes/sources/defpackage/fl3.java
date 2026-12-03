package defpackage;

import ads_mobile_sdk.cq1;
import ads_mobile_sdk.f01;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class fl3 {
    public static void a(String str, int i, String str2, cq1 cq1Var) {
        str.getClass();
        str2.getClass();
        cq1Var.getClass();
        String str3 = hs2.f1(str, 1000) + " -- From line " + i + " of " + str2;
        int iOrdinal = cq1Var.ordinal();
        if (iOrdinal == 0) {
            f01.a(str3, (Throwable) null);
            return;
        }
        if (iOrdinal == 1) {
            f01.c(str3, null);
        } else if (iOrdinal == 2) {
            f01.b(str3, null);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            f01.a(str3, null, null, 6);
        }
    }
}
