package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ch0 extends bx1 {
    public float[] a;
    public int b;

    public ch0(float[] fArr) {
        fArr.getClass();
        this.a = fArr;
        this.b = fArr.length;
        b(10);
    }

    @Override // defpackage.bx1
    public void b(int i) {
        float[] fArr = this.a;
        if (fArr.length < i) {
            this.a = Arrays.copyOf(fArr, h02.c(i, fArr.length * 2));
        }
    }

    @Override // defpackage.bx1
    public int d() {
        return this.b;
    }

    public final void e(float f) {
        bx1.c(this, 0, 1, null);
        float[] fArr = this.a;
        int iD = d();
        this.b = iD + 1;
        fArr[iD] = f;
    }

    @Override // defpackage.bx1
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public float[] a() {
        return Arrays.copyOf(this.a, d());
    }
}
