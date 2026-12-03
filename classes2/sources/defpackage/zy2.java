package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class zy2 extends bx1 {
    public byte[] a;
    public int b;

    public zy2(byte[] bArr) {
        this.a = bArr;
        this.b = yy2.q(bArr);
        b(10);
    }

    @Override // defpackage.bx1
    public /* bridge */ /* synthetic */ Object a() {
        return yy2.a(f());
    }

    @Override // defpackage.bx1
    public void b(int i) {
        if (yy2.q(this.a) < i) {
            byte[] bArr = this.a;
            this.a = yy2.e(Arrays.copyOf(bArr, h02.c(i, yy2.q(bArr) * 2)));
        }
    }

    @Override // defpackage.bx1
    public int d() {
        return this.b;
    }

    public final void e(byte b) {
        bx1.c(this, 0, 1, null);
        byte[] bArr = this.a;
        int iD = d();
        this.b = iD + 1;
        yy2.v(bArr, iD, b);
    }

    public byte[] f() {
        return yy2.e(Arrays.copyOf(this.a, d()));
    }

    public /* synthetic */ zy2(byte[] bArr, d50 d50Var) {
        this(bArr);
    }
}
