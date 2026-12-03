package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fq0 implements defpackage.v14 {
    public final String a;
    public final Long b;

    public fq0(String str, Long l) {
        this.a = str;
        this.b = l;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        Long l;
        signals.getClass();
        String str = this.a;
        if (str == null || (l = this.b) == null) {
            return;
        }
        signals.l2 = str;
        signals.m2 = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq0)) {
            return false;
        }
        fq0 fq0Var = (fq0) obj;
        return vz0.a(this.a, fq0Var.a) && vz0.a(this.b, fq0Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "EoidSignal(eoid=" + this.a + ", timestampMs=" + this.b + ")";
    }
}
