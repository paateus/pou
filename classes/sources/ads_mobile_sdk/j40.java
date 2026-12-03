package ads_mobile_sdk;

import defpackage.in3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j40 {
    public final in3 a;
    public long b;

    public j40(in3 in3Var) {
        in3Var.getClass();
        this.a = in3Var;
        this.b = -1L;
    }

    public final String a() {
        String strValueOf;
        synchronized (this) {
            try {
                this.a.getClass();
                long jI = d02.a.i(0L, 10000000000000000L);
                while (jI == this.b) {
                    this.a.getClass();
                    jI = d02.a.i(0L, 10000000000000000L);
                }
                this.b = jI;
                strValueOf = String.valueOf(jI);
            } catch (Throwable th) {
                throw th;
            }
        }
        return strValueOf;
    }
}
