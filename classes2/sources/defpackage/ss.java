package defpackage;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ss {
    public static final ss a = new ss();
    public static final aj b = new aj();
    public static int c;
    public static final int d;

    static {
        Object objB;
        try {
            l32.a aVar = l32.b;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            objB = l32.b(zr2.q(property));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.g(objB)) {
            objB = null;
        }
        Integer num = (Integer) objB;
        d = num != null ? num.intValue() : 1048576;
    }

    public final void a(char[] cArr) {
        cArr.getClass();
        synchronized (this) {
            try {
                int i = c;
                if (cArr.length + i < d) {
                    c = i + cArr.length;
                    b.addLast(cArr);
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final char[] b() {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) b.w();
            if (cArr != null) {
                c -= cArr.length;
            } else {
                cArr = null;
            }
        }
        return cArr == null ? new char[Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE] : cArr;
    }
}
