package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class d02 {
    public static final a a = new a(null);
    public static final d02 b = fs1.a.b();

    public abstract int b(int i);

    public abstract double c();

    public double d(double d) {
        return e(0.0d, d);
    }

    public double e(double d, double d2) {
        double dC;
        e02.b(d, d2);
        double d3 = d2 - d;
        if (!Double.isInfinite(d3) || Math.abs(d) > Double.MAX_VALUE || Math.abs(d2) > Double.MAX_VALUE) {
            dC = d + (c() * d3);
        } else {
            double dC2 = c() * ((d2 / 2.0d) - (d / 2.0d));
            dC = d + dC2 + dC2;
        }
        return dC >= d2 ? Math.nextAfter(d2, Double.NEGATIVE_INFINITY) : dC;
    }

    public abstract int f();

    public abstract int g(int i);

    public abstract long h();

    public long i(long j, long j2) {
        long jH;
        long j3;
        long jB;
        int iF;
        e02.c(j, j2);
        long j4 = j2 - j;
        if (j4 > 0) {
            if (((-j4) & j4) == j4) {
                int i = (int) j4;
                int i2 = (int) (j4 >>> 32);
                if (i != 0) {
                    iF = b(e02.d(i));
                } else if (i2 == 1) {
                    iF = f();
                } else {
                    jB = (b(e02.d(i2)) << 32) + (f() & 4294967295L);
                }
                jB = iF & 4294967295L;
            } else {
                do {
                    jH = h() >>> 1;
                    j3 = jH % j4;
                } while ((jH - j3) + (j4 - 1) < 0);
                jB = j3;
            }
            return j + jB;
        }
        while (true) {
            long jH2 = h();
            if (j <= jH2 && jH2 < j2) {
                return jH2;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends d02 implements Serializable {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: d02$a$a, reason: collision with other inner class name */
        public static final class C0018a implements Serializable {
            public static final C0018a a = new C0018a();
            private static final long serialVersionUID = 0;

            private final Object readResolve() {
                return d02.a;
            }
        }

        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final Object writeReplace() {
            return C0018a.a;
        }

        @Override // defpackage.d02
        public int b(int i) {
            return d02.b.b(i);
        }

        @Override // defpackage.d02
        public double c() {
            return d02.b.c();
        }

        @Override // defpackage.d02
        public double d(double d) {
            return d02.b.d(d);
        }

        @Override // defpackage.d02
        public double e(double d, double d2) {
            return d02.b.e(d, d2);
        }

        @Override // defpackage.d02
        public int f() {
            return d02.b.f();
        }

        @Override // defpackage.d02
        public int g(int i) {
            return d02.b.g(i);
        }

        @Override // defpackage.d02
        public long h() {
            return d02.b.h();
        }

        @Override // defpackage.d02
        public long i(long j, long j2) {
            return d02.b.i(j, j2);
        }

        public a() {
        }
    }
}
