package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j01 extends i01 {
    public final Throwable c;
    public final kk1 d;
    public final String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j01(Throwable th, kk1 kk1Var, String str) {
        super(kk1Var, 0);
        th.getClass();
        kk1Var.getClass();
        this.c = th;
        this.d = kk1Var;
        this.e = str;
    }

    @Override // ads_mobile_sdk.i01
    public final kk1 a() {
        return this.d;
    }

    @Override // ads_mobile_sdk.i01
    public final Throwable b() {
        return this.c;
    }

    public final Throwable c() {
        return this.c;
    }

    public final String d() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j01)) {
            return false;
        }
        j01 j01Var = (j01) obj;
        return vz0.a(this.c, j01Var.c) && this.d == j01Var.d && vz0.a(this.e, j01Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + (this.c.hashCode() * 31)) * 31;
        String str = this.e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ExceptionError(exception=" + this.c + ", internalErrorCode=" + this.d + ", message=" + this.e + ")";
    }

    public /* synthetic */ j01(Throwable th, kk1 kk1Var, String str, int i) {
        this(th, (i & 2) != 0 ? kk1.a : kk1Var, (i & 4) != 0 ? null : str);
    }
}
