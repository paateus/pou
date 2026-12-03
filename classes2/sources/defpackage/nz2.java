package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class nz2 extends bx1 {
    public long[] a;
    public int b;

    public nz2(long[] jArr) {
        this.a = jArr;
        this.b = mz2.q(jArr);
        b(10);
    }

    @Override // defpackage.bx1
    public /* bridge */ /* synthetic */ Object a() {
        return mz2.a(f());
    }

    @Override // defpackage.bx1
    public void b(int i) {
        if (mz2.q(this.a) < i) {
            long[] jArr = this.a;
            this.a = mz2.e(Arrays.copyOf(jArr, h02.c(i, mz2.q(jArr) * 2)));
        }
    }

    @Override // defpackage.bx1
    public int d() {
        return this.b;
    }

    public final void e(long j) {
        bx1.c(this, 0, 1, null);
        long[] jArr = this.a;
        int iD = d();
        this.b = iD + 1;
        mz2.v(jArr, iD, j);
    }

    public long[] f() {
        return mz2.e(Arrays.copyOf(this.a, d()));
    }

    public /* synthetic */ nz2(long[] jArr, d50 d50Var) {
        this(jArr);
    }
}
