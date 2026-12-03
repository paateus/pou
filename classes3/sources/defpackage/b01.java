package defpackage;

import defpackage.u00;
import defpackage.v00;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class b01 {
    public q00 a;
    public km[] b;
    public l00[] c;
    public r21[] d;
    public kt1[] e;
    public t23[] f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public final u00 m = new u00();
    public final gw2 n = new gw2();
    public final yo2 o = new yo2();
    public final u00.a p = new u00.a();
    public final u00 q = new u00();
    public final u00.a r = new u00.a();
    public final p00 s = new p00();

    public void a(km kmVar) {
        int i = this.g;
        kmVar.c = i;
        this.b[i] = kmVar;
        this.g = i + 1;
    }

    public void b(l00 l00Var) {
        l00[] l00VarArr = this.c;
        int i = this.i;
        this.i = i + 1;
        l00VarArr[i] = l00Var;
    }

    public void c(r21 r21Var) {
        r21[] r21VarArr = this.d;
        int i = this.h;
        this.h = i + 1;
        r21VarArr[i] = r21Var;
    }

    public void d() {
        this.g = 0;
        this.i = 0;
        this.h = 0;
    }

    public void e(int i, int i2, int i3, q00 q00Var) {
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.g = 0;
        this.i = 0;
        this.h = 0;
        this.a = q00Var;
        km[] kmVarArr = this.b;
        if (kmVarArr == null || i > kmVarArr.length) {
            this.b = new km[i];
        }
        r21[] r21VarArr = this.d;
        if (r21VarArr == null || i3 > r21VarArr.length) {
            this.d = new r21[i3];
        }
        l00[] l00VarArr = this.c;
        if (l00VarArr == null || i2 > l00VarArr.length) {
            this.c = new l00[i2];
        }
        t23[] t23VarArr = this.f;
        if (t23VarArr == null || i > t23VarArr.length) {
            if (t23VarArr == null) {
                t23VarArr = new t23[0];
            }
            t23[] t23VarArr2 = new t23[i];
            this.f = t23VarArr2;
            System.arraycopy(t23VarArr, 0, t23VarArr2, 0, t23VarArr.length);
            int length = t23VarArr.length;
            while (true) {
                t23[] t23VarArr3 = this.f;
                if (length >= t23VarArr3.length) {
                    break;
                }
                t23VarArr3[length] = new t23();
                length++;
            }
        }
        kt1[] kt1VarArr = this.e;
        if (kt1VarArr != null && this.j <= kt1VarArr.length) {
            return;
        }
        if (kt1VarArr == null) {
            kt1VarArr = new kt1[0];
        }
        kt1[] kt1VarArr2 = new kt1[this.j];
        this.e = kt1VarArr2;
        System.arraycopy(kt1VarArr, 0, kt1VarArr2, 0, kt1VarArr.length);
        int length2 = kt1VarArr.length;
        while (true) {
            kt1[] kt1VarArr3 = this.e;
            if (length2 >= kt1VarArr3.length) {
                return;
            }
            kt1VarArr3[length2] = new kt1();
            length2++;
        }
    }

    public void f(v00[] v00VarArr) {
        if (this.a == null) {
            return;
        }
        for (int i = 0; i < this.i; i++) {
            l00 l00Var = this.c[i];
            v00 v00Var = v00VarArr[i];
            this.s.c = v00Var.n;
            for (int i2 = 0; i2 < v00Var.n; i2++) {
                p00 p00Var = this.s;
                float[] fArr = p00Var.a;
                v00.a aVar = v00Var.a[i2];
                fArr[i2] = aVar.c;
                p00Var.b[i2] = aVar.d;
            }
            this.a.a(l00Var, this.s);
        }
    }

    public void g(ux1 ux1Var, aw2 aw2Var, q23 q23Var, boolean z) {
        boolean z2;
        float f;
        float f2 = aw2Var.a;
        int i = 0;
        while (i < this.g) {
            km kmVar = this.b[i];
            mt2 mt2Var = kmVar.e;
            q23 q23Var2 = mt2Var.c;
            float f3 = mt2Var.e;
            q23 q23Var3 = kmVar.f;
            float fC = kmVar.g;
            mt2Var.b.n(q23Var2);
            mt2 mt2Var2 = kmVar.e;
            mt2Var2.d = mt2Var2.e;
            if (kmVar.a == vm.c) {
                float f4 = q23Var3.a;
                float f5 = kmVar.w;
                float f6 = q23Var.a * f5;
                float f7 = kmVar.r;
                q23 q23Var4 = kmVar.h;
                f = f2;
                q23Var3.a = f4 + (f * (f6 + (q23Var4.a * f7)));
                q23Var3.b += f * ((f5 * q23Var.b) + (f7 * q23Var4.b));
                float f8 = fC + (kmVar.t * f * kmVar.i);
                float fC2 = fd1.c(1.0f - (kmVar.u * f), 0.0f, 1.0f);
                q23Var3.a *= fC2;
                q23Var3.b *= fC2;
                fC = f8 * fd1.c(1.0f - (kmVar.v * f), 0.0f, 1.0f);
            } else {
                f = f2;
            }
            kt1 kt1Var = this.e[i];
            q23 q23Var5 = kt1Var.a;
            q23Var5.a = q23Var2.a;
            q23Var5.b = q23Var2.b;
            kt1Var.b = f3;
            t23 t23Var = this.f[i];
            q23 q23Var6 = t23Var.a;
            q23Var6.a = q23Var3.a;
            q23Var6.b = q23Var3.b;
            t23Var.b = fC;
            i++;
            f2 = f;
        }
        float f9 = f2;
        this.n.b();
        yo2 yo2Var = this.o;
        yo2Var.a = aw2Var;
        kt1[] kt1VarArr = this.e;
        yo2Var.b = kt1VarArr;
        t23[] t23VarArr = this.f;
        yo2Var.c = t23VarArr;
        u00.a aVar = this.p;
        aVar.a = aw2Var;
        aVar.b = this.c;
        aVar.c = this.i;
        aVar.d = kt1VarArr;
        aVar.e = t23VarArr;
        this.m.a(aVar);
        this.m.b();
        if (aw2Var.f) {
            this.m.g();
        }
        for (int i2 = 0; i2 < this.h; i2++) {
            this.d[i2].g(this.o);
        }
        ux1Var.d = this.n.a();
        this.n.b();
        for (int i3 = 0; i3 < aw2Var.d; i3++) {
            for (int i4 = 0; i4 < this.h; i4++) {
                this.d[i4].i(this.o);
            }
            this.m.e();
        }
        this.m.f();
        ux1Var.e = this.n.a();
        for (int i5 = 0; i5 < this.g; i5++) {
            kt1 kt1Var2 = this.e[i5];
            q23 q23Var7 = kt1Var2.a;
            float f10 = kt1Var2.b;
            t23 t23Var2 = this.f[i5];
            q23 q23Var8 = t23Var2.a;
            float fA = t23Var2.b;
            float f11 = q23Var8.a * f9;
            float f12 = q23Var8.b * f9;
            float f13 = (f11 * f11) + (f12 * f12);
            if (f13 > 4.0f) {
                float fP = 2.0f / fd1.p(f13);
                q23Var8.a *= fP;
                q23Var8.b *= fP;
            }
            float f14 = f9 * fA;
            if (f14 * f14 > zj2.i) {
                fA *= 1.5707964f / fd1.a(f14);
            }
            q23Var7.a += q23Var8.a * f9;
            q23Var7.b += q23Var8.b * f9;
            this.e[i5].b = f10 + (f9 * fA);
            this.f[i5].b = fA;
        }
        this.n.b();
        int i6 = 0;
        while (true) {
            if (i6 >= aw2Var.e) {
                z2 = false;
                break;
            }
            boolean zC = this.m.c();
            z2 = true;
            boolean z3 = true;
            for (int i7 = 0; i7 < this.h; i7++) {
                z3 = z3 && this.d[i7].h(this.o);
            }
            if (zC && z3) {
                break;
            } else {
                i6++;
            }
        }
        for (int i8 = 0; i8 < this.g; i8++) {
            km kmVar2 = this.b[i8];
            mt2 mt2Var3 = kmVar2.e;
            q23 q23Var9 = mt2Var3.c;
            kt1 kt1Var3 = this.e[i8];
            q23 q23Var10 = kt1Var3.a;
            q23Var9.a = q23Var10.a;
            q23Var9.b = q23Var10.b;
            mt2Var3.e = kt1Var3.b;
            q23 q23Var11 = kmVar2.f;
            t23 t23Var3 = this.f[i8];
            q23 q23Var12 = t23Var3.a;
            q23Var11.a = q23Var12.a;
            q23Var11.b = q23Var12.b;
            kmVar2.g = t23Var3.b;
            kmVar2.z();
        }
        ux1Var.f = this.n.a();
        f(this.m.e);
        if (z) {
            float fK = Float.MAX_VALUE;
            for (int i9 = 0; i9 < this.g; i9++) {
                km kmVar3 = this.b[i9];
                if (kmVar3.m() != vm.a) {
                    if ((kmVar3.b & 4) != 0) {
                        float f15 = kmVar3.g;
                        if (f15 * f15 <= 0.0012184699f) {
                            q23 q23Var13 = kmVar3.f;
                            if (q23.g(q23Var13, q23Var13) <= 1.0E-4f) {
                                float f16 = kmVar3.x + f9;
                                kmVar3.x = f16;
                                fK = fd1.k(fK, f16);
                            }
                        }
                    }
                    kmVar3.x = 0.0f;
                    fK = 0.0f;
                }
            }
            if (fK < 0.5f || !z2) {
                return;
            }
            for (int i10 = 0; i10 < this.g; i10++) {
                this.b[i10].t(false);
            }
        }
    }

    public void h(aw2 aw2Var, int i, int i2) {
        for (int i3 = 0; i3 < this.g; i3++) {
            kt1 kt1Var = this.e[i3];
            q23 q23Var = kt1Var.a;
            km kmVar = this.b[i3];
            mt2 mt2Var = kmVar.e;
            q23 q23Var2 = mt2Var.c;
            q23Var.a = q23Var2.a;
            q23Var.b = q23Var2.b;
            kt1Var.b = mt2Var.e;
            t23 t23Var = this.f[i3];
            q23 q23Var3 = t23Var.a;
            q23 q23Var4 = kmVar.f;
            q23Var3.a = q23Var4.a;
            q23Var3.b = q23Var4.b;
            t23Var.b = kmVar.g;
        }
        u00.a aVar = this.r;
        aVar.b = this.c;
        aVar.c = this.i;
        aVar.a = aw2Var;
        aVar.d = this.e;
        aVar.e = this.f;
        this.q.a(aVar);
        for (int i4 = 0; i4 < aw2Var.e && !this.q.d(i, i2); i4++) {
        }
        km[] kmVarArr = this.b;
        mt2 mt2Var2 = kmVarArr[i].e;
        q23 q23Var5 = mt2Var2.b;
        kt1[] kt1VarArr = this.e;
        kt1 kt1Var2 = kt1VarArr[i];
        q23 q23Var6 = kt1Var2.a;
        q23Var5.a = q23Var6.a;
        q23Var5.b = q23Var6.b;
        mt2Var2.d = kt1Var2.b;
        kmVarArr[i2].e.b.n(kt1VarArr[i2].a);
        this.b[i2].e.d = this.e[i2].b;
        this.q.b();
        for (int i5 = 0; i5 < aw2Var.d; i5++) {
            this.q.e();
        }
        float f = aw2Var.a;
        for (int i6 = 0; i6 < this.g; i6++) {
            kt1 kt1Var3 = this.e[i6];
            q23 q23Var7 = kt1Var3.a;
            float f2 = kt1Var3.b;
            t23 t23Var2 = this.f[i6];
            q23 q23Var8 = t23Var2.a;
            float fA = t23Var2.b;
            float f3 = q23Var8.a * f;
            float f4 = q23Var8.b * f;
            float f5 = (f3 * f3) + (f4 * f4);
            if (f5 > 4.0f) {
                q23Var8.j(2.0f / fd1.p(f5));
            }
            float f6 = f * fA;
            if (f6 * f6 > zj2.i) {
                fA *= 1.5707964f / fd1.a(f6);
            }
            float f7 = q23Var7.a + (q23Var8.a * f);
            q23Var7.a = f7;
            float f8 = q23Var7.b + (q23Var8.b * f);
            q23Var7.b = f8;
            float f9 = f2 + (f * fA);
            kt1 kt1Var4 = this.e[i6];
            q23 q23Var9 = kt1Var4.a;
            q23Var9.a = f7;
            q23Var9.b = f8;
            kt1Var4.b = f9;
            t23 t23Var3 = this.f[i6];
            q23 q23Var10 = t23Var3.a;
            q23Var10.a = q23Var8.a;
            q23Var10.b = q23Var8.b;
            t23Var3.b = fA;
            km kmVar2 = this.b[i6];
            mt2 mt2Var3 = kmVar2.e;
            q23 q23Var11 = mt2Var3.c;
            q23Var11.a = q23Var7.a;
            q23Var11.b = q23Var7.b;
            mt2Var3.e = f9;
            q23 q23Var12 = kmVar2.f;
            q23Var12.a = q23Var8.a;
            q23Var12.b = q23Var8.b;
            kmVar2.g = fA;
            kmVar2.z();
        }
        f(this.q.e);
    }
}
