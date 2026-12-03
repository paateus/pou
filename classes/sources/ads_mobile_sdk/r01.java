package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r01 extends i01 {
    public final String c;
    public final Throwable d;

    public /* synthetic */ r01(dw2 dw2Var, int i) {
        this(ir0.d.d(), (Throwable) ((i & 2) != 0 ? null : dw2Var));
    }

    @Override // ads_mobile_sdk.i01
    public final Throwable b() {
        return this.d;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r01)) {
            return false;
        }
        r01 r01Var = (r01) obj;
        return vz0.a(this.c, r01Var.c) && vz0.a(this.d, r01Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        Throwable th = this.d;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "TimeoutError(message=" + this.c + ", exception=" + this.d + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r01(String str, Throwable th) {
        super(kk1.j, 0);
        str.getClass();
        this.c = str;
        this.d = th;
    }
}
