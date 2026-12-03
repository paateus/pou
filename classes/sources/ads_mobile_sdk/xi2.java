package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xi2 implements defpackage.v14 {
    public final m13 a;

    public xi2(m13 m13Var) {
        m13Var.getClass();
        this.a = m13Var;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        m13 m13Var = this.a;
        signals.X1 = m13Var.a;
        signals.b2 = m13Var.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xi2) && vz0.a(this.a, ((xi2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ParentAdConfigSignal(recursiveAdData=" + this.a + ")";
    }
}
