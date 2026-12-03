package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class bw2 {
    public final Object a;
    public final long b;

    public bw2(Object obj, long j) {
        this.a = obj;
        this.b = j;
    }

    public final Object a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final long c() {
        return this.b;
    }

    public final Object d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw2)) {
            return false;
        }
        bw2 bw2Var = (bw2) obj;
        return vz0.a(this.a, bw2Var.a) && s80.s(this.b, bw2Var.b);
    }

    public int hashCode() {
        Object obj = this.a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + s80.G(this.b);
    }

    public String toString() {
        return "TimedValue(value=" + this.a + ", duration=" + ((Object) s80.U(this.b)) + ')';
    }

    public /* synthetic */ bw2(Object obj, long j, d50 d50Var) {
        this(obj, j);
    }
}
