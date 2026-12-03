package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o01 extends i01 {
    public final String c;
    public final Throwable d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o01(String str, Throwable th) {
        super(kk1.e, 0);
        str.getClass();
        this.c = str;
        this.d = th;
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
        if (!(obj instanceof o01)) {
            return false;
        }
        o01 o01Var = (o01) obj;
        return vz0.a(this.c, o01Var.c) && vz0.a(this.d, o01Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        Throwable th = this.d;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "NonRetryableNetworkError(message=" + this.c + ", exception=" + this.d + ")";
    }

    public /* synthetic */ o01(String str) {
        this(str, null);
    }
}
