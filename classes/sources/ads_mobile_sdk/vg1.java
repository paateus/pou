package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vg1 implements defpackage.v14 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public vg1(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        String str = this.a;
        if (str != null) {
            signals.s0 = str;
        }
        boolean z = this.b;
        signals.q0 = z ? 1 : 0;
        boolean z2 = this.c;
        signals.r0 = z2 ? 1 : 0;
        if (z || z2) {
            signals.t0 = Integer.valueOf(this.d ? 0 : 1);
            signals.p0 = Boolean.valueOf(this.e);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vg1)) {
            return false;
        }
        vg1 vg1Var = (vg1) obj;
        return vz0.a(this.a, vg1Var.a) && this.b == vg1Var.b && this.c == vg1Var.c && this.d == vg1Var.d && this.e == vg1Var.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.b;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        boolean z2 = this.c;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.d;
        int i5 = z3;
        if (z3 != 0) {
            i5 = 1;
        }
        int i6 = (i4 + i5) * 31;
        boolean z4 = this.e;
        return i6 + (z4 ? 1 : z4 ? 1 : 0);
    }

    public final String toString() {
        return "InspectorSignal(requestExtras=" + this.a + ", isTestMode=" + this.b + ", isLinkedDevice=" + this.c + ", hasServerData=" + this.d + ", shouldCollectAdResponseLogs=" + this.e + ")";
    }
}
