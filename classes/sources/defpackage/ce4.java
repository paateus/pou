package defpackage;

import ads_mobile_sdk.zc;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ce4 {
    public static zc a(int i) throws Exception {
        zc zcVar = (zc) zc.c.get(Integer.valueOf(i));
        if (zcVar != null) {
            return zcVar;
        }
        throw new Exception("Invalid for value enum " + ce4.class.getName() + ": " + i);
    }
}
