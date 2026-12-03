package defpackage;

import defpackage.yv2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ue1 implements zv2 {
    public static final ue1 a = new ue1();
    public static final long b = System.nanoTime();

    @Override // defpackage.zv2
    public /* bridge */ /* synthetic */ xw a() {
        return yv2.a.a(e());
    }

    public final long b(long j, long j2) {
        return yv2.a.e(fb1.c(j, w80.b, j2));
    }

    public final long c(long j, long j2) {
        return fb1.g(j, j2, w80.b);
    }

    public final long d(long j) {
        return fb1.e(f(), j, w80.b);
    }

    public long e() {
        return yv2.a.e(f());
    }

    public final long f() {
        return System.nanoTime() - b;
    }

    public String toString() {
        return "TimeSource(System.nanoTime())";
    }
}
