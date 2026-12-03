package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dc0 extends defpackage.vn3 {
    public final String a;
    public final km1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc0(String str, km1 km1Var) {
        super(0);
        str.getClass();
        km1Var.getClass();
        this.a = str;
        this.b = km1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc0)) {
            return false;
        }
        dc0 dc0Var = (dc0) obj;
        return vz0.a(this.a, dc0Var.a) && vz0.a(this.b, dc0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ImageCustomAsset(key=" + this.a + ", imageValue=" + this.b + ")";
    }
}
