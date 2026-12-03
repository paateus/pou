package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m01 extends i01 {
    public final String c;
    public final kk1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m01(String str, kk1 kk1Var) {
        super(kk1Var, 0);
        str.getClass();
        kk1Var.getClass();
        this.c = str;
        this.d = kk1Var;
    }

    @Override // ads_mobile_sdk.i01
    public final kk1 a() {
        return this.d;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m01)) {
            return false;
        }
        m01 m01Var = (m01) obj;
        return vz0.a(this.c, m01Var.c) && this.d == m01Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "MessageError(message=" + this.c + ", internalErrorCode=" + this.d + ")";
    }

    public /* synthetic */ m01(String str) {
        this(str, kk1.a);
    }
}
