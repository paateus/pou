package defpackage;

import defpackage.v00;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class u00 {
    public aw2 a;
    public kt1[] b;
    public t23[] c;
    public l00[] f;
    public int g;
    public final q23 h = new q23();
    public final q23 i = new q23();
    public final q23 j = new q23();
    public final q23 k = new q23();
    public final q23 l = new q23();
    public final dx2 m = new dx2();
    public final dx2 n = new dx2();
    public final va3 o = new va3();
    public final q23 p = new q23();
    public final q23 q = new q23();
    public final q23 r = new q23();
    public final q23 s = new q23();
    public final q23 t = new q23();
    public final q23 u = new q23();
    public final q23 v = new q23();
    public final q23 w = new q23();
    public final mt1 x = new mt1();
    public final q23 y = new q23();
    public final q23 z = new q23();
    public s00[] d = new s00[256];
    public v00[] e = new v00[256];

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public aw2 a;
        public l00[] b;
        public int c;
        public kt1[] d;
        public t23[] e;
    }

    public u00() {
        for (int i = 0; i < 256; i++) {
            this.d[i] = new s00();
            this.e[i] = new v00();
        }
    }

    public final void a(a aVar) {
        this.a = aVar.a;
        int i = aVar.c;
        this.g = i;
        s00[] s00VarArr = this.d;
        if (s00VarArr.length < i) {
            s00[] s00VarArr2 = new s00[fd1.j(s00VarArr.length * 2, i)];
            this.d = s00VarArr2;
            System.arraycopy(s00VarArr, 0, s00VarArr2, 0, s00VarArr.length);
            int length = s00VarArr.length;
            while (true) {
                s00[] s00VarArr3 = this.d;
                if (length >= s00VarArr3.length) {
                    break;
                }
                s00VarArr3[length] = new s00();
                length++;
            }
        }
        v00[] v00VarArr = this.e;
        int length2 = v00VarArr.length;
        int i2 = this.g;
        if (length2 < i2) {
            v00[] v00VarArr2 = new v00[fd1.j(v00VarArr.length * 2, i2)];
            this.e = v00VarArr2;
            System.arraycopy(v00VarArr, 0, v00VarArr2, 0, v00VarArr.length);
            int length3 = v00VarArr.length;
            while (true) {
                v00[] v00VarArr3 = this.e;
                if (length3 >= v00VarArr3.length) {
                    break;
                }
                v00VarArr3[length3] = new v00();
                length3++;
            }
        }
        this.b = aVar.d;
        this.c = aVar.e;
        this.f = aVar.b;
        for (int i3 = 0; i3 < this.g; i3++) {
            l00 l00Var = this.f[i3];
            vg0 vg0Var = l00Var.f;
            vg0 vg0Var2 = l00Var.g;
            ck2 ck2VarH = vg0Var.h();
            ck2 ck2VarH2 = vg0Var2.h();
            float f = ck2VarH.b;
            float f2 = ck2VarH2.b;
            km kmVarE = vg0Var.e();
            km kmVarE2 = vg0Var2.e();
            qb1 qb1VarG = l00Var.g();
            int i4 = qb1VarG.e;
            v00 v00Var = this.e[i3];
            v00Var.k = l00Var.m;
            v00Var.l = l00Var.n;
            v00Var.m = l00Var.o;
            v00Var.e = kmVarE.c;
            v00Var.f = kmVarE2.c;
            v00Var.g = kmVarE.r;
            v00Var.h = kmVarE2.r;
            v00Var.i = kmVarE.t;
            v00Var.j = kmVarE2.t;
            v00Var.o = i3;
            v00Var.n = i4;
            v00Var.d.d();
            v00Var.c.d();
            s00 s00Var = this.d[i3];
            s00Var.d = kmVarE.c;
            s00Var.e = kmVarE2.c;
            s00Var.f = kmVarE.r;
            s00Var.g = kmVarE2.r;
            s00Var.h.n(kmVarE.e.a);
            s00Var.i.n(kmVarE2.e.a);
            s00Var.j = kmVarE.t;
            s00Var.k = kmVarE2.t;
            s00Var.b.n(qb1VarG.b);
            s00Var.c.n(qb1VarG.c);
            s00Var.o = i4;
            s00Var.m = f;
            s00Var.n = f2;
            s00Var.l = qb1VarG.d;
            for (int i5 = 0; i5 < i4; i5++) {
                rb1 rb1Var = qb1VarG.a[i5];
                v00.a aVar2 = v00Var.a[i5];
                aw2 aw2Var = this.a;
                if (aw2Var.f) {
                    float f3 = aw2Var.c;
                    aVar2.c = rb1Var.b * f3;
                    aVar2.d = f3 * rb1Var.c;
                } else {
                    aVar2.c = 0.0f;
                    aVar2.d = 0.0f;
                }
                aVar2.a.o();
                aVar2.b.o();
                aVar2.e = 0.0f;
                aVar2.f = 0.0f;
                aVar2.g = 0.0f;
                q23 q23Var = s00Var.a[i5];
                q23 q23Var2 = rb1Var.a;
                q23Var.a = q23Var2.a;
                q23Var.b = q23Var2.b;
            }
        }
    }

    public final void b() {
        float f;
        u00 u00Var = this;
        int i = 0;
        while (i < u00Var.g) {
            v00 v00Var = u00Var.e[i];
            s00 s00Var = u00Var.d[i];
            float f2 = s00Var.m;
            float f3 = s00Var.n;
            qb1 qb1VarG = u00Var.f[v00Var.o].g();
            int i2 = v00Var.e;
            int i3 = v00Var.f;
            float f4 = v00Var.g;
            float f5 = v00Var.h;
            float f6 = v00Var.i;
            float f7 = v00Var.j;
            q23 q23Var = s00Var.h;
            q23 q23Var2 = s00Var.i;
            kt1[] kt1VarArr = u00Var.b;
            kt1 kt1Var = kt1VarArr[i2];
            int i4 = i;
            q23 q23Var3 = kt1Var.a;
            float f8 = kt1Var.b;
            t23[] t23VarArr = u00Var.c;
            t23 t23Var = t23VarArr[i2];
            q23 q23Var4 = t23Var.a;
            float f9 = t23Var.b;
            kt1 kt1Var2 = kt1VarArr[i3];
            q23 q23Var5 = kt1Var2.a;
            float f10 = kt1Var2.b;
            t23 t23Var2 = t23VarArr[i3];
            q23 q23Var6 = t23Var2.a;
            float f11 = t23Var2.b;
            u00Var.m.b.h(f8);
            u00Var.n.b.h(f10);
            dx2 dx2Var = u00Var.m;
            q23 q23Var7 = dx2Var.a;
            float f12 = q23Var3.a;
            p42 p42Var = dx2Var.b;
            float f13 = p42Var.b;
            float f14 = q23Var.a * f13;
            float f15 = p42Var.a;
            float f16 = q23Var.b;
            q23Var7.a = f12 - (f14 - (f15 * f16));
            q23Var7.b = q23Var3.b - ((q23Var.a * f15) + (f16 * f13));
            dx2 dx2Var2 = u00Var.n;
            q23 q23Var8 = dx2Var2.a;
            float f17 = q23Var5.a;
            p42 p42Var2 = dx2Var2.b;
            float f18 = p42Var2.b;
            float f19 = q23Var2.a * f18;
            float f20 = p42Var2.a;
            float f21 = q23Var2.b;
            q23Var8.a = f17 - (f19 - (f20 * f21));
            q23Var8.b = q23Var5.b - ((f20 * q23Var2.a) + (f18 * f21));
            u00Var.o.a(qb1VarG, dx2Var, f2, dx2Var2, f3);
            v00Var.b.n(u00Var.o.a);
            int i5 = v00Var.n;
            int i6 = 0;
            while (i6 < i5) {
                v00.a aVar = v00Var.a[i6];
                aVar.a.n(u00Var.o.b[i6]).p(q23Var3);
                aVar.b.n(u00Var.o.b[i6]).p(q23Var5);
                q23 q23Var9 = aVar.a;
                float f22 = q23Var9.a;
                q23 q23Var10 = v00Var.b;
                float f23 = q23Var10.b;
                float f24 = q23Var9.b;
                float f25 = q23Var10.a;
                float f26 = (f22 * f23) - (f24 * f25);
                q23 q23Var11 = aVar.b;
                q23 q23Var12 = q23Var3;
                float f27 = q23Var11.a;
                float f28 = q23Var11.b;
                float f29 = (f27 * f23) - (f28 * f25);
                float f30 = f4 + f5;
                float f31 = f30 + (f6 * f26 * f26) + (f7 * f29 * f29);
                float f32 = 0.0f;
                if (f31 > 0.0f) {
                    f = 0.0f;
                    f32 = 1.0f / f31;
                } else {
                    f = 0.0f;
                }
                aVar.e = f32;
                float f33 = f23 * 1.0f;
                float f34 = f25 * (-1.0f);
                float f35 = (f22 * f34) - (f24 * f33);
                float f36 = (f34 * f27) - (f33 * f28);
                float f37 = f30 + (f6 * f35 * f35) + (f7 * f36 * f36);
                aVar.f = f37 > f ? 1.0f / f37 : f;
                aVar.g = f;
                float f38 = (f25 * (((q23Var6.a + ((-f11) * f28)) - q23Var4.a) - ((-f9) * f24))) + (f23 * (((q23Var6.b + (f27 * f11)) - q23Var4.b) - (f9 * f22)));
                if (f38 < -1.0f) {
                    aVar.g = (-v00Var.l) * f38;
                }
                i6++;
                u00Var = this;
                q23Var3 = q23Var12;
            }
            if (v00Var.n == 2) {
                v00.a[] aVarArr = v00Var.a;
                v00.a aVar2 = aVarArr[0];
                v00.a aVar3 = aVarArr[1];
                float fD = q23.d(aVar2.a, v00Var.b);
                float fD2 = q23.d(aVar2.b, v00Var.b);
                float fD3 = q23.d(aVar3.a, v00Var.b);
                float fD4 = q23.d(aVar3.b, v00Var.b);
                float f39 = f4 + f5;
                float f40 = f6 * fD;
                float f41 = f7 * fD2;
                float f42 = (fD * f40) + f39 + (fD2 * f41);
                float f43 = (f6 * fD3 * fD3) + f39 + (f7 * fD4 * fD4);
                float f44 = f39 + (f40 * fD3) + (f41 * fD4);
                if (f42 * f42 < ((f42 * f43) - (f44 * f44)) * 100.0f) {
                    v00Var.d.a.m(f42, f44);
                    v00Var.d.b.m(f44, f43);
                    v00Var.d.b(v00Var.c);
                } else {
                    v00Var.n = 1;
                }
            }
            i = i4 + 1;
            u00Var = this;
        }
    }

    public final boolean c() {
        int i = 0;
        float f = 0.0f;
        while (i < this.g) {
            s00 s00Var = this.d[i];
            int i2 = s00Var.d;
            int i3 = s00Var.e;
            float f2 = s00Var.f;
            float f3 = s00Var.j;
            q23 q23Var = s00Var.h;
            float f4 = s00Var.g;
            float f5 = s00Var.k;
            q23 q23Var2 = s00Var.i;
            int i4 = s00Var.o;
            kt1[] kt1VarArr = this.b;
            kt1 kt1Var = kt1VarArr[i2];
            q23 q23Var3 = kt1Var.a;
            float f6 = kt1Var.b;
            kt1 kt1Var2 = kt1VarArr[i3];
            q23 q23Var4 = kt1Var2.a;
            int i5 = i;
            float fD = kt1Var2.b;
            float fK = f;
            float fD2 = f6;
            int i6 = 0;
            while (i6 < i4) {
                int i7 = i3;
                this.m.b.h(fD2);
                this.n.b.h(fD);
                dx2 dx2Var = this.m;
                float f7 = f3;
                p42.d(dx2Var.b, q23Var, dx2Var.a);
                this.m.a.k().b(q23Var3);
                dx2 dx2Var2 = this.n;
                p42.d(dx2Var2.b, q23Var2, dx2Var2.a);
                this.n.a.k().b(q23Var4);
                mt1 mt1Var = this.x;
                q23 q23Var5 = q23Var;
                mt1Var.a(s00Var, this.m, this.n, i6);
                q23 q23Var6 = mt1Var.a;
                q23 q23Var7 = mt1Var.b;
                float f8 = mt1Var.c;
                s00 s00Var2 = s00Var;
                this.y.n(q23Var7).p(q23Var3);
                this.z.n(q23Var7).p(q23Var4);
                fK = fd1.k(fK, f8);
                float fC = fd1.c((f8 + 0.005f) * 0.2f, -0.2f, 0.0f);
                float fD3 = q23.d(this.y, q23Var6);
                float fD4 = q23.d(this.z, q23Var6);
                float f9 = f2 + f4 + (f7 * fD3 * fD3) + (f5 * fD4 * fD4);
                this.k.n(q23Var6).j(f9 > 0.0f ? (-fC) / f9 : 0.0f);
                q23Var3.p(this.l.n(this.k).j(f2));
                fD2 -= f7 * q23.d(this.y, this.k);
                q23Var4.b(this.l.n(this.k).j(f4));
                fD += q23.d(this.z, this.k) * f5;
                i6++;
                i3 = i7;
                f3 = f7;
                q23Var = q23Var5;
                s00Var = s00Var2;
            }
            kt1[] kt1VarArr2 = this.b;
            kt1VarArr2[i2].b = fD2;
            kt1VarArr2[i3].b = fD;
            i = i5 + 1;
            f = fK;
        }
        return f >= -0.015f;
    }

    public boolean d(int i, int i2) {
        float f;
        float f2;
        float f3;
        int i3;
        float f4;
        int i4 = i;
        int i5 = i2;
        int i6 = 0;
        float f5 = 0.0f;
        while (i6 < this.g) {
            s00 s00Var = this.d[i6];
            int i7 = s00Var.d;
            int i8 = s00Var.e;
            q23 q23Var = s00Var.h;
            q23 q23Var2 = s00Var.i;
            int i9 = s00Var.o;
            if (i7 == i4 || i7 == i5) {
                f = s00Var.f;
                f2 = s00Var.j;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (i8 == i4 || i8 == i5) {
                f3 = s00Var.g;
                i3 = 0;
                f4 = s00Var.k;
            } else {
                f4 = 0.0f;
                f3 = 0.0f;
                i3 = 0;
            }
            kt1[] kt1VarArr = this.b;
            kt1 kt1Var = kt1VarArr[i7];
            q23 q23Var3 = kt1Var.a;
            float f6 = kt1Var.b;
            kt1 kt1Var2 = kt1VarArr[i8];
            q23 q23Var4 = kt1Var2.a;
            float f7 = f5;
            float fD = kt1Var2.b;
            float fD2 = f6;
            float f8 = f4;
            float fK = f7;
            int i10 = i6;
            int i11 = i3;
            while (i11 < i9) {
                int i12 = i7;
                this.m.b.h(fD2);
                this.n.b.h(fD);
                dx2 dx2Var = this.m;
                int i13 = i8;
                p42.d(dx2Var.b, q23Var, dx2Var.a);
                this.m.a.k().b(q23Var3);
                dx2 dx2Var2 = this.n;
                p42.d(dx2Var2.b, q23Var2, dx2Var2.a);
                this.n.a.k().b(q23Var4);
                mt1 mt1Var = this.x;
                q23 q23Var5 = q23Var;
                mt1Var.a(s00Var, this.m, this.n, i11);
                q23 q23Var6 = mt1Var.a;
                q23 q23Var7 = mt1Var.b;
                float f9 = mt1Var.c;
                int i14 = i11;
                this.y.n(q23Var7).p(q23Var3);
                this.z.n(q23Var7).p(q23Var4);
                fK = fd1.k(fK, f9);
                float fC = fd1.c((f9 + 0.005f) * 0.75f, -0.2f, 0.0f);
                float fD3 = q23.d(this.y, q23Var6);
                float fD4 = q23.d(this.z, q23Var6);
                float f10 = f + f3 + (f2 * fD3 * fD3) + (f8 * fD4 * fD4);
                this.k.n(q23Var6).j(f10 > 0.0f ? (-fC) / f10 : 0.0f);
                q23Var3.p(this.l.n(this.k).j(f));
                fD2 -= q23.d(this.y, this.k) * f2;
                q23Var4.b(this.l.n(this.k).j(f3));
                fD += q23.d(this.z, this.k) * f8;
                i11 = i14 + 1;
                i7 = i12;
                i8 = i13;
                q23Var = q23Var5;
            }
            kt1[] kt1VarArr2 = this.b;
            kt1VarArr2[i7].b = fD2;
            kt1VarArr2[i8].b = fD;
            i6 = i10 + 1;
            i4 = i;
            i5 = i2;
            f5 = fK;
        }
        return f5 >= -0.0075f;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0427 A[PHI: r9
      0x0427: PHI (r9v26 float) = (r9v25 float), (r9v28 float) binds: [B:27:0x0399, B:31:0x0426] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x04bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        float f;
        float f2;
        float fD;
        int i = 0;
        while (i < this.g) {
            v00 v00Var = this.e[i];
            int i2 = v00Var.e;
            int i3 = v00Var.f;
            float f3 = v00Var.g;
            float f4 = v00Var.h;
            float f5 = v00Var.i;
            float f6 = v00Var.j;
            int i4 = v00Var.n;
            t23[] t23VarArr = this.c;
            t23 t23Var = t23VarArr[i2];
            q23 q23Var = t23Var.a;
            float fD2 = t23Var.b;
            t23 t23Var2 = t23VarArr[i3];
            q23 q23Var2 = t23Var2.a;
            float f7 = t23Var2.b;
            q23 q23Var3 = v00Var.b;
            q23 q23Var4 = this.h;
            int i5 = i;
            q23Var4.a = q23Var3.b * 1.0f;
            q23Var4.b = q23Var3.a * (-1.0f);
            float f8 = v00Var.k;
            int i6 = 0;
            while (i6 < i4) {
                float f9 = f8;
                v00.a aVar = v00Var.a[i6];
                int i7 = i6;
                q23 q23Var5 = aVar.a;
                int i8 = i2;
                q23 q23Var6 = aVar.b;
                int i9 = i3;
                float f10 = (((q23Var6.b * (-f7)) + q23Var2.a) - q23Var.a) + (q23Var5.b * fD2);
                float f11 = (((q23Var6.a * f7) + q23Var2.b) - q23Var.b) - (q23Var5.a * fD2);
                q23 q23Var7 = this.h;
                float f12 = aVar.f * (-(((f10 * q23Var7.a) + (f11 * q23Var7.b)) - v00Var.m));
                float f13 = aVar.c * f9;
                float fC = fd1.c(aVar.d + f12, -f13, f13);
                float f14 = fC - aVar.d;
                aVar.d = fC;
                q23 q23Var8 = this.h;
                float f15 = q23Var8.a * f14;
                float f16 = q23Var8.b * f14;
                q23Var.a -= f15 * f3;
                q23Var.b -= f16 * f3;
                q23 q23Var9 = aVar.a;
                fD2 -= ((q23Var9.a * f16) - (q23Var9.b * f15)) * f5;
                q23Var2.a += f15 * f4;
                q23Var2.b += f16 * f4;
                q23 q23Var10 = aVar.b;
                f7 += ((q23Var10.a * f16) - (q23Var10.b * f15)) * f6;
                i6 = i7 + 1;
                f8 = f9;
                i2 = i8;
                i3 = i9;
            }
            int i10 = i2;
            int i11 = i3;
            int i12 = v00Var.n;
            v00.a[] aVarArr = v00Var.a;
            if (i12 == 1) {
                v00.a aVar2 = aVarArr[0];
                q23 q23Var11 = aVar2.b;
                float f17 = ((-f7) * q23Var11.b) + q23Var2.a;
                float f18 = q23Var.a;
                q23 q23Var12 = aVar2.a;
                float f19 = (f17 - f18) + (q23Var12.b * fD2);
                float f20 = (q23Var11.a * f7) + q23Var2.b;
                float f21 = q23Var.b;
                float f22 = (f20 - f21) - (q23Var12.a * fD2);
                float f23 = q23Var3.a;
                float f24 = q23Var3.b;
                float f25 = (-aVar2.e) * (((f19 * f23) + (f22 * f24)) - aVar2.g);
                float f26 = aVar2.c;
                float f27 = f25 + f26;
                if (f27 <= 0.0f) {
                    f27 = 0.0f;
                }
                float f28 = f27 - f26;
                aVar2.c = f27;
                float f29 = f23 * f28;
                float f30 = f24 * f28;
                q23Var.a = f18 - (f29 * f3);
                q23Var.b = f21 - (f3 * f30);
                fD2 -= f5 * ((q23Var12.a * f30) - (q23Var12.b * f29));
                q23Var2.a += f29 * f4;
                q23Var2.b += f4 * f30;
                fD = f7 + (f6 * ((q23Var11.a * f30) - (q23Var11.b * f29)));
            } else {
                v00.a aVar3 = aVarArr[0];
                v00.a aVar4 = aVarArr[1];
                q23 q23Var13 = this.p;
                q23Var13.a = aVar3.c;
                q23Var13.b = aVar4.c;
                q23 q23Var14 = this.r;
                float f31 = -f7;
                q23 q23Var15 = aVar3.b;
                float f32 = ((q23Var15.b * f31) + q23Var2.a) - q23Var.a;
                q23 q23Var16 = aVar3.a;
                q23Var14.a = f32 + (q23Var16.b * fD2);
                q23Var14.b = (((q23Var15.a * f7) + q23Var2.b) - q23Var.b) - (q23Var16.a * fD2);
                q23 q23Var17 = this.s;
                q23 q23Var18 = aVar4.b;
                float f33 = ((q23Var18.b * f31) + q23Var2.a) - q23Var.a;
                q23 q23Var19 = aVar4.a;
                float f34 = f7;
                float f35 = f33 + (q23Var19.b * fD2);
                q23Var17.a = f35;
                float f36 = (((q23Var18.a * f34) + q23Var2.b) - q23Var.b) - (q23Var19.a * fD2);
                q23Var17.b = f36;
                float f37 = q23Var14.a;
                float f38 = q23Var3.a;
                float f39 = q23Var14.b;
                float f40 = q23Var3.b;
                float f41 = (f37 * f38) + (f39 * f40);
                float f42 = (f35 * f38) + (f36 * f40);
                q23 q23Var20 = this.q;
                float f43 = f41 - aVar3.g;
                q23Var20.a = f43;
                float f44 = f42 - aVar4.g;
                q23Var20.b = f44;
                sc1 sc1Var = v00Var.d;
                q23 q23Var21 = sc1Var.a;
                float f45 = q23Var13.a * q23Var21.a;
                q23 q23Var22 = sc1Var.b;
                float f46 = q23Var22.a;
                float f47 = q23Var13.b;
                q23Var20.a = f43 - (f45 + (f46 * f47));
                q23Var20.b = f44 - ((q23Var21.b * q23Var13.a) + (q23Var22.b * f47));
                sc1.c(v00Var.c, q23Var20, this.t);
                q23 q23Var23 = this.t;
                float f48 = q23Var23.a * (-1.0f);
                q23Var23.a = f48;
                float f49 = q23Var23.b * (-1.0f);
                q23Var23.b = f49;
                if (f48 < 0.0f || f49 < 0.0f) {
                    float f50 = -aVar3.e;
                    q23 q23Var24 = this.q;
                    float f51 = f50 * q23Var24.a;
                    q23Var23.a = f51;
                    float f52 = 0.0f;
                    q23Var23.b = 0.0f;
                    sc1 sc1Var2 = v00Var.d;
                    float f53 = sc1Var2.a.b * f51;
                    float f54 = q23Var24.b;
                    float f55 = f53 + f54;
                    if (f51 < 0.0f) {
                        q23Var23.a = f52;
                        f = (-aVar4.e) * f54;
                        q23Var23.b = f;
                        float f56 = (sc1Var2.b.a * f) + q23Var24.a;
                        if (f < f52) {
                            q23Var23.a = f52;
                            q23Var23.b = f52;
                            f2 = q23Var24.a;
                            float f57 = q23Var24.b;
                            if (f2 >= f52 || f57 < f52) {
                                fD = f34;
                            } else {
                                this.u.n(q23Var23).p(this.p);
                                this.v.n(q23Var3).j(this.u.a);
                                this.w.n(q23Var3).j(this.u.b);
                                this.i.n(this.v).b(this.w);
                                this.j.n(this.i).j(f3);
                                q23Var.p(this.j);
                                this.j.n(this.i).j(f4);
                                q23Var2.b(this.j);
                                fD2 -= f5 * (q23.d(aVar3.a, this.v) + q23.d(aVar4.a, this.w));
                                fD = f34 + (f6 * (q23.d(aVar3.b, this.v) + q23.d(aVar4.b, this.w)));
                                q23 q23Var25 = this.t;
                                aVar3.c = q23Var25.a;
                                aVar4.c = q23Var25.b;
                            }
                        } else if (f56 >= f52) {
                            this.u.n(q23Var23).p(this.p);
                            this.v.n(q23Var3).j(this.u.a);
                            this.w.n(q23Var3).j(this.u.b);
                            this.i.n(this.v).b(this.w);
                            this.j.n(this.i).j(f3);
                            q23Var.p(this.j);
                            this.j.n(this.i).j(f4);
                            q23Var2.b(this.j);
                            fD2 -= f5 * (q23.d(aVar3.a, this.v) + q23.d(aVar4.a, this.w));
                            fD = f34 + (f6 * (q23.d(aVar3.b, this.v) + q23.d(aVar4.b, this.w)));
                            q23 q23Var26 = this.t;
                            aVar3.c = q23Var26.a;
                            aVar4.c = q23Var26.b;
                        } else {
                            f52 = 0.0f;
                            q23Var23.a = f52;
                            q23Var23.b = f52;
                            f2 = q23Var24.a;
                            float f572 = q23Var24.b;
                            if (f2 >= f52) {
                                fD = f34;
                            }
                        }
                    } else if (f55 >= 0.0f) {
                        this.u.n(q23Var23).p(this.p);
                        this.v.n(q23Var3).j(this.u.a);
                        this.w.n(q23Var3).j(this.u.b);
                        this.i.n(this.v).b(this.w);
                        this.j.n(this.i).j(f3);
                        q23Var.p(this.j);
                        this.j.n(this.i).j(f4);
                        q23Var2.b(this.j);
                        fD2 -= f5 * (q23.d(aVar3.a, this.v) + q23.d(aVar4.a, this.w));
                        fD = f34 + (f6 * (q23.d(aVar3.b, this.v) + q23.d(aVar4.b, this.w)));
                        q23 q23Var27 = this.t;
                        aVar3.c = q23Var27.a;
                        aVar4.c = q23Var27.b;
                    } else {
                        f52 = 0.0f;
                        q23Var23.a = f52;
                        f = (-aVar4.e) * f54;
                        q23Var23.b = f;
                        float f562 = (sc1Var2.b.a * f) + q23Var24.a;
                        if (f < f52) {
                        }
                    }
                } else {
                    this.u.n(q23Var23).p(this.p);
                    this.v.n(q23Var3).j(this.u.a);
                    this.w.n(q23Var3).j(this.u.b);
                    this.i.n(this.v).b(this.w);
                    this.j.n(this.i).j(f3);
                    q23Var.p(this.j);
                    this.j.n(this.i).j(f4);
                    q23Var2.b(this.j);
                    fD2 -= f5 * (q23.d(aVar3.a, this.v) + q23.d(aVar4.a, this.w));
                    fD = f34 + (f6 * (q23.d(aVar3.b, this.v) + q23.d(aVar4.b, this.w)));
                    q23 q23Var28 = this.t;
                    aVar3.c = q23Var28.a;
                    aVar4.c = q23Var28.b;
                }
            }
            t23[] t23VarArr2 = this.c;
            t23VarArr2[i10].b = fD2;
            t23VarArr2[i11].b = fD;
            i = i5 + 1;
        }
    }

    public void f() {
        for (int i = 0; i < this.g; i++) {
            v00 v00Var = this.e[i];
            qb1 qb1VarG = this.f[v00Var.o].g();
            for (int i2 = 0; i2 < v00Var.n; i2++) {
                rb1 rb1Var = qb1VarG.a[i2];
                v00.a aVar = v00Var.a[i2];
                rb1Var.b = aVar.c;
                rb1Var.c = aVar.d;
            }
        }
    }

    public void g() {
        int i = 0;
        while (i < this.g) {
            v00 v00Var = this.e[i];
            int i2 = v00Var.e;
            int i3 = v00Var.f;
            float f = v00Var.g;
            float f2 = v00Var.i;
            float f3 = v00Var.h;
            float f4 = v00Var.j;
            int i4 = v00Var.n;
            t23[] t23VarArr = this.c;
            t23 t23Var = t23VarArr[i2];
            q23 q23Var = t23Var.a;
            float f5 = t23Var.b;
            t23 t23Var2 = t23VarArr[i3];
            q23 q23Var2 = t23Var2.a;
            float f6 = t23Var2.b;
            q23 q23Var3 = v00Var.b;
            float f7 = q23Var3.b * 1.0f;
            float f8 = q23Var3.a * (-1.0f);
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5;
                v00.a aVar = v00Var.a[i6];
                int i7 = i;
                float f9 = aVar.d;
                float f10 = f7 * f9;
                float f11 = q23Var3.a;
                float f12 = aVar.c;
                float f13 = f10 + (f11 * f12);
                float f14 = (f9 * f8) + (q23Var3.b * f12);
                q23 q23Var4 = aVar.a;
                f5 -= ((q23Var4.a * f14) - (q23Var4.b * f13)) * f2;
                q23Var.a -= f13 * f;
                q23Var.b -= f14 * f;
                q23 q23Var5 = aVar.b;
                f6 += ((q23Var5.a * f14) - (q23Var5.b * f13)) * f4;
                q23Var2.a += f13 * f3;
                q23Var2.b += f14 * f3;
                i5 = i6 + 1;
                i = i7;
                v00Var = v00Var;
            }
            t23[] t23VarArr2 = this.c;
            t23VarArr2[i2].b = f5;
            t23VarArr2[i3].b = f6;
            i++;
        }
    }
}
