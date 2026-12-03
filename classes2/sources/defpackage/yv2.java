package defpackage;

import defpackage.xw;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class yv2 implements zv2 {
    public static final yv2 a = new yv2();

    @Override // defpackage.zv2
    public /* bridge */ /* synthetic */ xw a() {
        return a.a(b());
    }

    public long b() {
        return ue1.a.e();
    }

    public String toString() {
        return ue1.a.toString();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements xw {
        public final long a;

        public /* synthetic */ a(long j) {
            this.a = j;
        }

        public static final /* synthetic */ a a(long j) {
            return new a(j);
        }

        public static long f(long j) {
            return ue1.a.d(j);
        }

        public static boolean i(long j, Object obj) {
            return (obj instanceof a) && j == ((a) obj).r();
        }

        public static boolean j(long j) {
            return !s80.L(f(j));
        }

        public static int k(long j) {
            return Long.hashCode(j);
        }

        public static final long n(long j, long j2) {
            return ue1.a.c(j, j2);
        }

        public static long o(long j, xw xwVar) {
            xwVar.getClass();
            if (xwVar instanceof a) {
                return n(j, ((a) xwVar).r());
            }
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) q(j)) + " and " + xwVar);
        }

        public static long p(long j, long j2) {
            return ue1.a.b(j, j2);
        }

        public static String q(long j) {
            return "ValueTimeMark(reading=" + j + ')';
        }

        @Override // defpackage.xw
        public long b(xw xwVar) {
            xwVar.getClass();
            return o(this.a, xwVar);
        }

        @Override // java.lang.Comparable
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(xw xwVar) {
            return xw.a.a(this, xwVar);
        }

        @Override // defpackage.wv2
        public long d() {
            return f(this.a);
        }

        public boolean equals(Object obj) {
            return i(this.a, obj);
        }

        public int hashCode() {
            return k(this.a);
        }

        public final /* synthetic */ long r() {
            return this.a;
        }

        public String toString() {
            return q(this.a);
        }

        public static long e(long j) {
            return j;
        }
    }
}
