package defpackage;

import com.google.common.io.BaseEncoding;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class mq3 {
    public static BaseEncoding a(boolean z) {
        return z ? BaseEncoding.c().q() : BaseEncoding.b();
    }

    public static byte[] b(String str, boolean z) {
        byte[] bArrD = a(z).d(str);
        if (bArrD.length != 0 || str.length() <= 0) {
            return bArrD;
        }
        kn.a("Unable to decode ".concat(str));
        return null;
    }
}
