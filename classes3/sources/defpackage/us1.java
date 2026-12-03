package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class us1 extends ck2 {
    public final q23 c;
    public final q23[] d;
    public final q23[] e;
    public int f;
    public final q23 g;
    public final q23 h;
    public final q23 i;
    public final q23 j;
    public dx2 k;

    public us1() {
        super(dk2.POLYGON);
        this.c = new q23();
        this.g = new q23();
        this.h = new q23();
        this.i = new q23();
        this.j = new q23();
        this.k = new dx2();
        int i = 0;
        this.f = 0;
        this.d = new q23[8];
        int i2 = 0;
        while (true) {
            q23[] q23VarArr = this.d;
            if (i2 >= q23VarArr.length) {
                break;
            }
            q23VarArr[i2] = new q23();
            i2++;
        }
        this.e = new q23[8];
        while (true) {
            q23[] q23VarArr2 = this.e;
            if (i >= q23VarArr2.length) {
                g(0.01f);
                this.c.o();
                return;
            } else {
                q23VarArr2[i] = new q23();
                i++;
            }
        }
    }

    @Override // defpackage.ck2
    /* renamed from: a */
    public final ck2 clone() {
        us1 us1Var = new us1();
        us1Var.c.n(this.c);
        int i = 0;
        while (true) {
            q23[] q23VarArr = us1Var.e;
            if (i >= q23VarArr.length) {
                us1Var.g(e());
                us1Var.f = this.f;
                return us1Var;
            }
            q23VarArr[i].n(this.e[i]);
            us1Var.d[i].n(this.d[i]);
            i++;
        }
    }

    @Override // defpackage.ck2
    public final void b(a aVar, dx2 dx2Var, int i) {
        q23 q23Var = aVar.a;
        q23 q23Var2 = aVar.b;
        q23 q23Var3 = this.d[0];
        p42 p42Var = dx2Var.b;
        q23 q23Var4 = dx2Var.a;
        float f = p42Var.b;
        float f2 = q23Var3.a * f;
        float f3 = p42Var.a;
        float f4 = q23Var3.b;
        float f5 = (f2 - (f3 * f4)) + q23Var4.a;
        q23Var.a = f5;
        float f6 = (f3 * q23Var3.a) + (f * f4) + q23Var4.b;
        q23Var.b = f6;
        q23Var2.a = f5;
        q23Var2.b = f6;
        for (int i2 = 1; i2 < this.f; i2++) {
            q23 q23Var5 = this.d[i2];
            float f7 = p42Var.b;
            float f8 = q23Var5.a;
            float f9 = p42Var.a;
            float f10 = q23Var5.b;
            float f11 = ((f7 * f8) - (f9 * f10)) + q23Var4.a;
            float f12 = (f9 * f8) + (f7 * f10) + q23Var4.b;
            float f13 = q23Var.a;
            if (f13 >= f11) {
                f13 = f11;
            }
            q23Var.a = f13;
            float f14 = q23Var.b;
            if (f14 >= f12) {
                f14 = f12;
            }
            q23Var.b = f14;
            float f15 = q23Var2.a;
            if (f15 > f11) {
                f11 = f15;
            }
            q23Var2.a = f11;
            float f16 = q23Var2.b;
            if (f16 > f12) {
                f12 = f16;
            }
            q23Var2.b = f12;
        }
        float f17 = q23Var.a;
        float f18 = this.b;
        q23Var.a = f17 - f18;
        q23Var.b -= f18;
        q23Var2.a += f18;
        q23Var2.b += f18;
    }

    @Override // defpackage.ck2
    public void c(rc1 rc1Var, float f) {
        int i;
        q23 q23Var = this.g;
        q23Var.o();
        q23 q23Var2 = this.h;
        q23Var2.o();
        int i2 = 0;
        while (true) {
            i = this.f;
            if (i2 >= i) {
                break;
            }
            q23Var2.b(this.d[i2]);
            i2++;
        }
        q23Var2.j(1.0f / i);
        q23 q23Var3 = this.i;
        q23 q23Var4 = this.j;
        float f2 = 0.0f;
        int i3 = 0;
        float f3 = 0.0f;
        while (i3 < this.f) {
            q23Var3.n(this.d[i3]).p(q23Var2);
            q23 q23VarK = q23Var4.n(q23Var2).k();
            i3++;
            int i4 = this.f;
            q23[] q23VarArr = this.d;
            q23VarK.b(i3 < i4 ? q23VarArr[i3] : q23VarArr[0]);
            float fD = q23.d(q23Var3, q23Var4);
            float f4 = 0.5f * fD;
            f2 += f4;
            float f5 = f4 * 0.33333334f;
            q23Var.a += (q23Var3.a + q23Var4.a) * f5;
            q23Var.b += f5 * (q23Var3.b + q23Var4.b);
            float f6 = q23Var3.a;
            float f7 = q23Var3.b;
            float f8 = q23Var4.a;
            float f9 = q23Var4.b;
            f3 += fD * 0.083333336f * ((f6 * f6) + (f6 * f8) + (f8 * f8) + (f7 * f7) + (f7 * f9) + (f9 * f9));
        }
        rc1Var.a = f * f2;
        q23Var.j(1.0f / f2);
        rc1Var.b.n(q23Var).b(q23Var2);
        float f10 = f3 * f;
        rc1Var.c = f10;
        float f11 = rc1Var.a;
        q23 q23Var5 = rc1Var.b;
        rc1Var.c = f10 + (f11 * q23.g(q23Var5, q23Var5));
    }

    @Override // defpackage.ck2
    public int d() {
        return 1;
    }

    public final void h(q23[] q23VarArr, int i, q23 q23Var) {
        float f = 0.0f;
        q23Var.m(0.0f, 0.0f);
        q23 q23Var2 = this.g;
        q23Var2.o();
        q23 q23Var3 = this.h;
        q23 q23Var4 = this.i;
        int i2 = 0;
        while (i2 < i) {
            q23 q23Var5 = q23VarArr[i2];
            i2++;
            q23 q23Var6 = i2 < i ? q23VarArr[i2] : q23VarArr[0];
            q23Var3.n(q23Var5).p(q23Var2);
            q23Var4.n(q23Var6).p(q23Var2);
            float fD = q23.d(q23Var3, q23Var4) * 0.5f;
            f += fD;
            q23Var3.n(q23Var2).b(q23Var5).b(q23Var6).j(fD * 0.33333334f);
            q23Var.b(q23Var3);
        }
        q23Var.j(1.0f / f);
    }

    public final void i(q23[] q23VarArr, int i) {
        j(q23VarArr, i, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(q23[] q23VarArr, int i, r23 r23Var, jz0 jz0Var) {
        if (i < 3) {
            k(1.0f, 1.0f);
            return;
        }
        int iL = fd1.l(i, 8);
        q23[] q23VarArrA = r23Var != null ? r23Var.a(iL) : new q23[iL];
        for (int i2 = 0; i2 < iL; i2++) {
            q23VarArrA[i2] = q23VarArr[i2];
        }
        float f = q23VarArrA[0].a;
        int i3 = 0;
        for (int i4 = 1; i4 < i; i4++) {
            q23 q23Var = q23VarArrA[i4];
            float f2 = q23Var.a;
            if (f2 > f || (f2 == f && q23Var.b < q23VarArrA[i3].b)) {
                i3 = i4;
                f = f2;
            }
        }
        int[] iArr = new int[8];
        int i5 = 0;
        int i6 = i3;
        while (true) {
            iArr[i5] = i6;
            int i7 = 0;
            for (int i8 = 1; i8 < iL; i8++) {
                if (i7 == i6) {
                    i7 = i8;
                } else {
                    q23 q23VarP = this.g.n(q23VarArrA[i7]).p(q23VarArrA[iArr[i5]]);
                    q23 q23VarP2 = this.h.n(q23VarArrA[i8]).p(q23VarArrA[iArr[i5]]);
                    float fD = q23.d(q23VarP, q23VarP2);
                    if (fD < 0.0f) {
                        i7 = i8;
                    }
                    if (fD != 0.0f || q23VarP2.i() <= q23VarP.i()) {
                    }
                }
            }
            i5++;
            if (i7 == i3) {
                break;
            } else {
                i6 = i7;
            }
        }
        this.f = i5;
        for (int i9 = 0; i9 < this.f; i9++) {
            q23[] q23VarArr2 = this.d;
            if (q23VarArr2[i9] == null) {
                q23VarArr2[i9] = new q23();
            }
            this.d[i9].n(q23VarArrA[iArr[i9]]);
        }
        q23 q23Var2 = this.g;
        int i10 = 0;
        while (true) {
            int i11 = this.f;
            if (i10 >= i11) {
                h(this.d, i11, this.c);
                return;
            }
            int i12 = i10 + 1;
            q23Var2.n(this.d[i12 < i11 ? i12 : 0]).p(this.d[i10]);
            q23.f(q23Var2, 1.0f, this.e[i10]);
            this.e[i10].l();
            i10 = i12;
        }
    }

    public final void k(float f, float f2) {
        this.f = 4;
        float f3 = -f;
        float f4 = -f2;
        this.d[0].m(f3, f4);
        this.d[1].m(f, f4);
        this.d[2].m(f, f2);
        this.d[3].m(f3, f2);
        this.e[0].m(0.0f, -1.0f);
        this.e[1].m(1.0f, 0.0f);
        this.e[2].m(0.0f, 1.0f);
        this.e[3].m(-1.0f, 0.0f);
        this.c.o();
    }
}
