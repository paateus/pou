package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hr3 {
    public final int a;
    public final Integer b;
    public final long c;
    public final long d;
    public final zr0 e;

    public hr3(int i, Integer num, long j, long j2, zr0 zr0Var) {
        zr0Var.getClass();
        this.a = i;
        this.b = num;
        this.c = j;
        this.d = j2;
        this.e = zr0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hr3)) {
            return false;
        }
        hr3 hr3Var = (hr3) obj;
        return this.a == hr3Var.a && vz0.a(this.b, hr3Var.b) && s80.s(this.c, hr3Var.c) && s80.s(this.d, hr3Var.d) && this.e == hr3Var.e;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        return this.e.hashCode() + ((s80.G(this.d) + ((s80.G(this.c) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ThrottleConfiguration(nofillsBeforeThrottle=" + this.a + ", postThrottleNofillsBeforeThrottle=" + this.b + ", nofillRetentionTime=" + s80.U(this.c) + ", callbackDelay=" + s80.U(this.d) + ", fillDefinition=" + this.e + ")";
    }
}
