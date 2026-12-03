package defpackage;

import ads_mobile_sdk.e2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ak3 {
    public static e2 a(int i) throws Exception {
        e2 e2Var = (e2) e2.c.get(Integer.valueOf(i));
        if (e2Var != null) {
            return e2Var;
        }
        throw new Exception("Invalid value for enum " + ak3.class.getName() + ": " + i);
    }
}
