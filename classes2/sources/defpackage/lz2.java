package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class lz2 implements Comparable {
    public static final a b = new a(null);
    public final long a;

    public /* synthetic */ lz2(long j) {
        this.a = j;
    }

    public static final /* synthetic */ lz2 a(long j) {
        return new lz2(j);
    }

    public static boolean d(long j, Object obj) {
        return (obj instanceof lz2) && j == ((lz2) obj).i();
    }

    public static int e(long j) {
        return Long.hashCode(j);
    }

    public static String f(long j) {
        return f13.c(j, 10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return f13.b(i(), ((lz2) obj).i());
    }

    public boolean equals(Object obj) {
        return d(this.a, obj);
    }

    public int hashCode() {
        return e(this.a);
    }

    public final /* synthetic */ long i() {
        return this.a;
    }

    public String toString() {
        return f(this.a);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }

    public static long c(long j) {
        return j;
    }
}
