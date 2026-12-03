package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.DeviceSignals;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class un3 implements defpackage.v14 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;

    public un3(String str, int i, int i2, int i3, boolean z, int i4) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
        this.f = i4;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        signals.h1 = this.a;
        signals.i1 = Integer.valueOf(this.b);
        signals.j1 = Integer.valueOf(this.c);
        signals.k1 = Integer.valueOf(this.d);
        DeviceSignals deviceSignals = signals.g0;
        deviceSignals.e.b = Boolean.valueOf(this.e);
        deviceSignals.e.a = Integer.valueOf(this.f);
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof un3)) {
            return false;
        }
        un3 un3Var = (un3) obj;
        return vz0.a(this.a, un3Var.a) && this.b == un3Var.b && this.c == un3Var.c && this.d == un3Var.d && this.e == un3Var.e && this.f == un3Var.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = ud4.a(this.d, ud4.a(this.c, ud4.a(this.b, this.a.hashCode() * 31, 31), 31), 31);
        boolean z = this.e;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return Integer.hashCode(this.f) + ((iA + i) * 31);
    }

    public final String toString() {
        return "TelephonySignal(carrierCode=" + this.a + ", networkTypeCoarse=" + this.b + ", networkTypeFine=" + this.c + ", phoneType=" + this.d + ", isActiveNetworkMetered=" + this.e + ", activeNetworkState=" + this.f + ")";
    }

    public final int a() {
        return this.c;
    }
}
