package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class wm extends bx1 {
    public boolean[] a;
    public int b;

    public wm(boolean[] zArr) {
        zArr.getClass();
        this.a = zArr;
        this.b = zArr.length;
        b(10);
    }

    @Override // defpackage.bx1
    public void b(int i) {
        boolean[] zArr = this.a;
        if (zArr.length < i) {
            this.a = Arrays.copyOf(zArr, h02.c(i, zArr.length * 2));
        }
    }

    @Override // defpackage.bx1
    public int d() {
        return this.b;
    }

    public final void e(boolean z) {
        bx1.c(this, 0, 1, null);
        boolean[] zArr = this.a;
        int iD = d();
        this.b = iD + 1;
        zArr[iD] = z;
    }

    @Override // defpackage.bx1
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean[] a() {
        return Arrays.copyOf(this.a, d());
    }
}
