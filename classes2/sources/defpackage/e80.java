package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class e80 extends bx1 {
    public double[] a;
    public int b;

    public e80(double[] dArr) {
        dArr.getClass();
        this.a = dArr;
        this.b = dArr.length;
        b(10);
    }

    @Override // defpackage.bx1
    public void b(int i) {
        double[] dArr = this.a;
        if (dArr.length < i) {
            this.a = Arrays.copyOf(dArr, h02.c(i, dArr.length * 2));
        }
    }

    @Override // defpackage.bx1
    public int d() {
        return this.b;
    }

    public final void e(double d) {
        bx1.c(this, 0, 1, null);
        double[] dArr = this.a;
        int iD = d();
        this.b = iD + 1;
        dArr[iD] = d;
    }

    @Override // defpackage.bx1
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public double[] a() {
        return Arrays.copyOf(this.a, d());
    }
}
