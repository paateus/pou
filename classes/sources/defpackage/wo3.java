package defpackage;

import ads_mobile_sdk.h2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wo3 {
    public static h2 a(int i) throws Exception {
        h2 h2Var = (h2) h2.c.get(Integer.valueOf(i));
        if (h2Var != null) {
            return h2Var;
        }
        throw new Exception("Invalid for value enum " + wo3.class.getName() + ": " + i);
    }
}
