package ads_mobile_sdk;

import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tq0 {
    public final Throwable a;
    public final String b;
    public final ks3 c;
    public final boolean d;
    public final long e;
    public final int f;
    public final boolean g;

    public tq0(Throwable th, String str, ks3 ks3Var, boolean z, long j, int i, boolean z2) {
        th.getClass();
        str.getClass();
        this.a = th;
        this.b = str;
        this.c = ks3Var;
        this.d = z;
        this.e = j;
        this.f = i;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tq0)) {
            return false;
        }
        tq0 tq0Var = (tq0) obj;
        return vz0.a(this.a, tq0Var.a) && vz0.a(this.b, tq0Var.b) && vz0.a(this.c, tq0Var.c) && this.d == tq0Var.d && this.e == tq0Var.e && this.f == tq0Var.f && this.g == tq0Var.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = defpackage.r14.a(this.b, this.a.hashCode() * 31, 31);
        ks3 ks3Var = this.c;
        int iHashCode = (iA + (ks3Var == null ? 0 : ks3Var.hashCode())) * 31;
        boolean z = this.d;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iA2 = ud4.a(this.f, (Long.hashCode(this.e) + ((iHashCode + i) * 31)) * 31, 31);
        boolean z2 = this.g;
        return iA2 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public final String toString() {
        return "ExceptionSnapshot(exception=" + this.a + ", label=" + this.b + ", activeTraceMeta=" + this.c + ", trapped=" + this.d + ", timeMilliseconds=" + this.e + ", liveWebViewCount=" + this.f + ", unsampled=" + this.g + ")";
    }
}
