package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nb3 implements defpackage.v14 {
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public nb3(String str, String str2, int i, String str3, boolean z, boolean z2, boolean z3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        signals.L0 = this.a;
        signals.N0 = true;
        signals.O0 = this.b;
        signals.P0 = Integer.valueOf(this.c);
        signals.Q0 = this.d;
        signals.R0.a = Boolean.valueOf(this.e);
        signals.R0.b = this.f;
        if (this.g) {
            signals.d();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nb3)) {
            return false;
        }
        nb3 nb3Var = (nb3) obj;
        return vz0.a(this.a, nb3Var.a) && vz0.a(this.b, nb3Var.b) && this.c == nb3Var.c && vz0.a(this.d, nb3Var.d) && this.e == nb3Var.e && this.f == nb3Var.f && this.g == nb3Var.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = defpackage.r14.a(this.d, ud4.a(this.c, defpackage.r14.a(this.b, this.a.hashCode() * 31, 31), 31), 31);
        boolean z = this.e;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iA + i) * 31;
        boolean z2 = this.f;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.g;
        return i4 + (z3 ? 1 : z3 ? 1 : 0);
    }

    public final String toString() {
        return "SdkEnvironmentSignal(afmaVersion=" + this.a + ", additionalCapabilities=" + this.b + ", targetApi=" + this.c + ", externalVersion=" + this.d + ", isInstantApp=" + this.e + ", isPrivilegedProcess=" + this.f + ", isAdapterInitConfigSet=" + this.g + ")";
    }
}
