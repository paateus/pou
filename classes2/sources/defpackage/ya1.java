package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ya1 extends bx1 {
    public long[] a;
    public int b;

    public ya1(long[] jArr) {
        jArr.getClass();
        this.a = jArr;
        this.b = jArr.length;
        b(10);
    }

    @Override // defpackage.bx1
    public void b(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            this.a = Arrays.copyOf(jArr, h02.c(i, jArr.length * 2));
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
        jArr[iD] = j;
    }

    @Override // defpackage.bx1
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public long[] a() {
        return Arrays.copyOf(this.a, d());
    }
}
