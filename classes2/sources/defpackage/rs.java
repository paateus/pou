package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class rs extends bx1 {
    public char[] a;
    public int b;

    public rs(char[] cArr) {
        cArr.getClass();
        this.a = cArr;
        this.b = cArr.length;
        b(10);
    }

    @Override // defpackage.bx1
    public void b(int i) {
        char[] cArr = this.a;
        if (cArr.length < i) {
            this.a = Arrays.copyOf(cArr, h02.c(i, cArr.length * 2));
        }
    }

    @Override // defpackage.bx1
    public int d() {
        return this.b;
    }

    public final void e(char c) {
        bx1.c(this, 0, 1, null);
        char[] cArr = this.a;
        int iD = d();
        this.b = iD + 1;
        cArr[iD] = c;
    }

    @Override // defpackage.bx1
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public char[] a() {
        return Arrays.copyOf(this.a, d());
    }
}
