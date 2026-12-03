package ads_mobile_sdk;

import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ha2 {
    public final int a;
    public final int b;
    public final boolean c;
    public final double d;

    public ha2(int i, int i2, boolean z, double d) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ha2)) {
            return false;
        }
        ha2 ha2Var = (ha2) obj;
        return this.a == ha2Var.a && this.b == ha2Var.b && this.c == ha2Var.c && Double.compare(this.d, ha2Var.d) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = ud4.a(this.b, Integer.hashCode(this.a) * 31, 31);
        boolean z = this.c;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return Double.hashCode(this.d) + ((iA + i) * 31);
    }

    public final String toString() {
        return "NetworkPingStrategy(maxAttempts=" + this.a + ", initialBackoffMs=" + this.b + ", bufferAfterMaxAttempts=" + this.c + ", backoffMultiplier=" + this.d + ")";
    }
}
