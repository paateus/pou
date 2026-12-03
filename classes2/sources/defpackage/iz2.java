package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class iz2 extends bx1 {
    public int[] a;
    public int b;

    public iz2(int[] iArr) {
        this.a = iArr;
        this.b = hz2.q(iArr);
        b(10);
    }

    @Override // defpackage.bx1
    public /* bridge */ /* synthetic */ Object a() {
        return hz2.a(f());
    }

    @Override // defpackage.bx1
    public void b(int i) {
        if (hz2.q(this.a) < i) {
            int[] iArr = this.a;
            this.a = hz2.e(Arrays.copyOf(iArr, h02.c(i, hz2.q(iArr) * 2)));
        }
    }

    @Override // defpackage.bx1
    public int d() {
        return this.b;
    }

    public final void e(int i) {
        bx1.c(this, 0, 1, null);
        int[] iArr = this.a;
        int iD = d();
        this.b = iD + 1;
        hz2.v(iArr, iD, i);
    }

    public int[] f() {
        return hz2.e(Arrays.copyOf(this.a, d()));
    }

    public /* synthetic */ iz2(int[] iArr, d50 d50Var) {
        this(iArr);
    }
}
