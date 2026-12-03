package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class kz0 extends bx1 {
    public int[] a;
    public int b;

    public kz0(int[] iArr) {
        iArr.getClass();
        this.a = iArr;
        this.b = iArr.length;
        b(10);
    }

    @Override // defpackage.bx1
    public void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            this.a = Arrays.copyOf(iArr, h02.c(i, iArr.length * 2));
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
        iArr[iD] = i;
    }

    @Override // defpackage.bx1
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public int[] a() {
        return Arrays.copyOf(this.a, d());
    }
}
