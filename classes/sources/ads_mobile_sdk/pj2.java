package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pj2 {
    public final u41 a;
    public final boolean b;
    public final boolean c;

    public pj2(u41 u41Var, boolean z, boolean z2) {
        u41Var.getClass();
        this.a = u41Var;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pj2)) {
            return false;
        }
        pj2 pj2Var = (pj2) obj;
        return vz0.a(this.a, pj2Var.a) && this.b == pj2Var.b && this.c == pj2Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        boolean z2 = this.c;
        return i2 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public final String toString() {
        return "PerAppIdV2(paidV2Info=" + this.a + ", pubOption=" + this.b + ", userOption=" + this.c + ")";
    }
}
