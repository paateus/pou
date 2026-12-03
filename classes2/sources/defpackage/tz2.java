package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class tz2 extends bx1 {
    public short[] a;
    public int b;

    public tz2(short[] sArr) {
        this.a = sArr;
        this.b = sz2.q(sArr);
        b(10);
    }

    @Override // defpackage.bx1
    public /* bridge */ /* synthetic */ Object a() {
        return sz2.a(f());
    }

    @Override // defpackage.bx1
    public void b(int i) {
        if (sz2.q(this.a) < i) {
            short[] sArr = this.a;
            this.a = sz2.e(Arrays.copyOf(sArr, h02.c(i, sz2.q(sArr) * 2)));
        }
    }

    @Override // defpackage.bx1
    public int d() {
        return this.b;
    }

    public final void e(short s) {
        bx1.c(this, 0, 1, null);
        short[] sArr = this.a;
        int iD = d();
        this.b = iD + 1;
        sz2.v(sArr, iD, s);
    }

    public short[] f() {
        return sz2.e(Arrays.copyOf(this.a, d()));
    }

    public /* synthetic */ tz2(short[] sArr, d50 d50Var) {
        this(sArr);
    }
}
