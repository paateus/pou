package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class cb1 implements Iterable, p61 {
    public static final a d = new a(null);
    public final long a;
    public final long b;
    public final long c;

    public cb1(long j, long j2, long j3) {
        if (j3 == 0) {
            kn.a("Step must be non-zero.");
            throw null;
        }
        if (j3 == Long.MIN_VALUE) {
            kn.a("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = j;
        this.b = gy1.d(j, j2, j3);
        this.c = j3;
    }

    public final long f() {
        return this.a;
    }

    public final long g() {
        return this.b;
    }

    @Override // java.lang.Iterable
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public bb1 iterator() {
        return new db1(this.a, this.b, this.c);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }
}
