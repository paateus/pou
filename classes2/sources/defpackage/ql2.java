package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ql2 extends bx1 {
    public short[] a;
    public int b;

    public ql2(short[] sArr) {
        sArr.getClass();
        this.a = sArr;
        this.b = sArr.length;
        b(10);
    }

    @Override // defpackage.bx1
    public void b(int i) {
        short[] sArr = this.a;
        if (sArr.length < i) {
            this.a = Arrays.copyOf(sArr, h02.c(i, sArr.length * 2));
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
        sArr[iD] = s;
    }

    @Override // defpackage.bx1
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public short[] a() {
        return Arrays.copyOf(this.a, d());
    }
}
