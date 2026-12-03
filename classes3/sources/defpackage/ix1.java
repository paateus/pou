package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ix1 extends r21 {
    public int A;
    public final q23 B;
    public final q23 C;
    public float D;
    public float E;
    public float F;
    public float G;
    public final q23 H;
    public final q23 I;
    public float J;
    public float K;
    public float L;
    public float M;
    public final tc1 N;
    public float O;
    public final q23 l;
    public final q23 m;
    public final q23 n;
    public final q23 o;
    public float p;
    public final s23 q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public boolean w;
    public boolean x;
    public i91 y;
    public int z;

    public ix1(vx0 vx0Var, jx1 jx1Var) {
        super(vx0Var, jx1Var);
        this.B = new q23();
        this.C = new q23();
        throw null;
    }

    @Override // defpackage.r21
    public void g(yo2 yo2Var) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        km kmVar = this.f;
        this.z = kmVar.c;
        this.A = this.g.c;
        this.B.n(kmVar.e.a);
        this.C.n(this.g.e.a);
        km kmVar2 = this.f;
        this.D = kmVar2.r;
        km kmVar3 = this.g;
        this.E = kmVar3.r;
        this.F = kmVar2.t;
        this.G = kmVar3.t;
        kt1[] kt1VarArr = yo2Var.b;
        int i = this.z;
        kt1 kt1Var = kt1VarArr[i];
        q23 q23Var = kt1Var.a;
        float f6 = kt1Var.b;
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[i];
        q23 q23Var2 = t23Var.a;
        float f7 = t23Var.b;
        int i2 = this.A;
        kt1 kt1Var2 = kt1VarArr[i2];
        q23 q23Var3 = kt1Var2.a;
        float f8 = kt1Var2.b;
        t23 t23Var2 = t23VarArr[i2];
        q23 q23Var4 = t23Var2.a;
        float f9 = t23Var2.b;
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        q23 q23VarH3 = this.k.h();
        q23 q23VarH4 = this.k.h();
        p42VarE.h(f6);
        p42VarE2.h(f8);
        p42.d(p42VarE, q23VarH.n(this.l).p(this.B), q23VarH3);
        p42.d(p42VarE2, q23VarH.n(this.m).p(this.C), q23VarH4);
        q23VarH.n(q23Var3).p(q23Var).b(q23VarH4).p(q23VarH3);
        float f10 = this.D;
        float f11 = this.E;
        float f12 = this.F;
        float f13 = this.G;
        p42.d(p42VarE, this.n, this.H);
        q23VarH2.n(q23VarH).b(q23VarH3);
        this.L = q23.d(q23VarH2, this.H);
        float fD = q23.d(q23VarH4, this.H);
        this.M = fD;
        float f14 = f10 + f11;
        float f15 = this.L;
        float f16 = f14 + (f12 * f15 * f15) + (f13 * fD * fD);
        this.O = f16;
        if (f16 > 0.0f) {
            f = 0.0f;
            this.O = 1.0f / f16;
        } else {
            f = 0.0f;
        }
        p42.d(p42VarE, this.o, this.I);
        q23VarH2.n(q23VarH).b(q23VarH3);
        this.J = q23.d(q23VarH2, this.I);
        float fD2 = q23.d(q23VarH4, this.I);
        this.K = fD2;
        float f17 = this.J;
        float f18 = (f12 * f17 * f17) + f14 + (f13 * fD2 * fD2);
        float f19 = (f12 * f17) + (f13 * fD2);
        float f20 = this.L;
        float f21 = fD2 * f13;
        float f22 = this.M;
        float f23 = (f17 * f12 * f20) + (f21 * f22);
        float f24 = f12 + f13;
        if (f24 == f) {
            f2 = f22;
            f3 = 1.0f;
        } else {
            f2 = f22;
            f3 = f24;
        }
        float f25 = (f12 * f20) + (f13 * f2);
        this.N.a.g(f18, f19, f23);
        this.N.b.g(f19, f3, f25);
        this.N.c.g(f23, f25, f14 + (f12 * f20 * f20) + (f13 * f2 * f2));
        if (this.w) {
            float fG = q23.g(this.H, q23VarH);
            if (fd1.a(this.t - this.s) < 0.01f) {
                this.y = i91.EQUAL;
            } else if (fG <= this.s) {
                i91 i91Var = this.y;
                i91 i91Var2 = i91.AT_LOWER;
                if (i91Var != i91Var2) {
                    this.y = i91Var2;
                    f4 = f;
                    this.q.c = f4;
                }
            } else {
                f4 = f;
                if (fG >= this.t) {
                    i91 i91Var3 = this.y;
                    i91 i91Var4 = i91.AT_UPPER;
                    if (i91Var3 != i91Var4) {
                        this.y = i91Var4;
                        this.q.c = f4;
                    }
                } else {
                    this.y = i91.INACTIVE;
                    this.q.c = f4;
                }
            }
            f4 = f;
        } else {
            f4 = f;
            this.y = i91.INACTIVE;
            this.q.c = f4;
        }
        if (!this.x) {
            this.r = f4;
        }
        aw2 aw2Var = yo2Var.a;
        boolean z = aw2Var.f;
        s23 s23Var = this.q;
        if (z) {
            s23Var.e(aw2Var.c);
            this.r *= yo2Var.a.c;
            q23 q23VarH5 = this.k.h();
            q23VarH2.n(this.H).j(this.r + this.q.c);
            q23VarH5.n(this.I).j(this.q.a).b(q23VarH2);
            s23 s23Var2 = this.q;
            float f26 = s23Var2.a;
            float f27 = this.J * f26;
            float f28 = s23Var2.b;
            float f29 = this.r;
            float f30 = s23Var2.c;
            float f31 = f27 + f28 + ((f29 + f30) * this.L);
            float f32 = (f26 * this.K) + f28 + ((f29 + f30) * this.M);
            q23Var2.a -= q23VarH5.a * f10;
            q23Var2.b -= q23VarH5.b * f10;
            f5 = f7 - (f12 * f31);
            q23Var4.a += q23VarH5.a * f11;
            q23Var4.b += q23VarH5.b * f11;
            f9 += f13 * f32;
            this.k.r(1);
        } else {
            s23Var.i();
            this.r = 0.0f;
            f5 = f7;
        }
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.z].b = f5;
        t23VarArr2[this.A].b = f9;
        this.k.a(2);
        this.k.r(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0276  */
    @Override // defpackage.r21
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean h(yo2 yo2Var) {
        float f;
        boolean z;
        float f2;
        float f3;
        float f4;
        float f5;
        float fC;
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        q23 q23VarH3 = this.k.h();
        q23 q23VarH4 = this.k.h();
        q23 q23VarH5 = this.k.h();
        q23 q23VarH6 = this.k.h();
        q23 q23VarH7 = this.k.h();
        s23 s23VarJ = this.k.j();
        kt1[] kt1VarArr = yo2Var.b;
        kt1 kt1Var = kt1VarArr[this.z];
        q23 q23Var = kt1Var.a;
        float f6 = kt1Var.b;
        kt1 kt1Var2 = kt1VarArr[this.A];
        q23 q23Var2 = kt1Var2.a;
        float f7 = kt1Var2.b;
        p42VarE.h(f6);
        p42VarE2.h(f7);
        float f8 = this.D;
        float f9 = this.E;
        float f10 = this.F;
        float f11 = this.G;
        p42.d(p42VarE, q23VarH6.n(this.l).p(this.B), q23VarH);
        p42.d(p42VarE2, q23VarH6.n(this.m).p(this.C), q23VarH2);
        q23VarH3.n(q23Var2).b(q23VarH2).p(q23Var).p(q23VarH);
        p42.d(p42VarE, this.n, q23VarH4);
        float fD = q23.d(q23VarH6.n(q23VarH3).b(q23VarH), q23VarH4);
        float fD2 = q23.d(q23VarH2, q23VarH4);
        p42.d(p42VarE, this.o, q23VarH5);
        float fD3 = q23.d(q23VarH6.n(q23VarH3).b(q23VarH), q23VarH5);
        float fD4 = q23.d(q23VarH2, q23VarH5);
        float fG = q23.g(q23VarH5, q23VarH3);
        q23VarH7.a = fG;
        q23VarH7.b = (f7 - f6) - this.p;
        float fA = fd1.a(fG);
        float fA2 = fd1.a(q23VarH7.b);
        if (this.w) {
            float fG2 = q23.g(q23VarH4, q23VarH3);
            if (fd1.a(this.t - this.s) < 0.01f) {
                fC = fd1.c(fG2, -0.2f, 0.2f);
                fA = fd1.i(fA, fd1.a(fG2));
                f = fD4;
            } else {
                float f12 = this.s;
                if (fG2 <= f12) {
                    f = fD4;
                    float fC2 = fd1.c((fG2 - f12) + 0.005f, -0.2f, 0.0f);
                    fA = fd1.i(fA, this.s - fG2);
                    f2 = fC2;
                    z = true;
                    if (z) {
                        float f13 = f8 + f9;
                        float f14 = f10 * fD3;
                        float f15 = f11 * f;
                        float f16 = (f14 * fD3) + f13 + (f15 * f);
                        float f17 = f14 + f15;
                        float f18 = (f14 * fD) + (f15 * fD2);
                        float f19 = f10 + f11;
                        f3 = fA;
                        float f20 = f19 == 0.0f ? 1.0f : f19;
                        float f21 = f10 * fD;
                        float f22 = f11 * fD2;
                        float f23 = f21 + f22;
                        f4 = fA2;
                        float f24 = f13 + (f21 * fD) + (f22 * fD2);
                        f5 = fD2;
                        tc1 tc1VarM = this.k.m();
                        tc1VarM.a.g(f16, f17, f18);
                        tc1VarM.b.g(f17, f20, f23);
                        tc1VarM.c.g(f18, f23, f24);
                        s23 s23VarJ2 = this.k.j();
                        s23VarJ2.a = q23VarH7.a;
                        s23VarJ2.b = q23VarH7.b;
                        s23VarJ2.c = f2;
                        tc1VarM.f(s23VarJ2.f(), s23VarJ);
                        this.k.u(1);
                        this.k.b(1);
                    } else {
                        f3 = fA;
                        f4 = fA2;
                        f5 = fD2;
                        float f25 = f10 * fD3;
                        float f26 = f8 + f9 + (f25 * fD3);
                        float f27 = f11 * f;
                        float f28 = f26 + (f27 * f);
                        float f29 = f25 + f27;
                        float f30 = f10 + f11;
                        float f31 = f30 == 0.0f ? 1.0f : f30;
                        sc1 sc1VarT = this.k.t();
                        sc1VarT.a.m(f28, f29);
                        sc1VarT.b.m(f29, f31);
                        sc1VarT.e(q23VarH7.k(), q23VarH6);
                        q23VarH7.k();
                        s23VarJ.a = q23VarH6.a;
                        s23VarJ.b = q23VarH6.b;
                        s23VarJ.c = 0.0f;
                        this.k.g(1);
                    }
                    float f32 = s23VarJ.a;
                    float f33 = q23VarH5.a * f32;
                    float f34 = s23VarJ.c;
                    float f35 = f33 + (q23VarH4.a * f34);
                    float f36 = (q23VarH5.b * f32) + (q23VarH4.b * f34);
                    float f37 = s23VarJ.b;
                    q23Var.a -= f8 * f35;
                    q23Var.b -= f8 * f36;
                    float f38 = f6 - (f10 * (((f32 * fD3) + f37) + (f34 * fD)));
                    q23Var2.a += f9 * f35;
                    q23Var2.b += f9 * f36;
                    float f39 = f7 + (f11 * ((f32 * f) + f37 + (f34 * f5)));
                    kt1[] kt1VarArr2 = yo2Var.b;
                    kt1VarArr2[this.z].b = f38;
                    kt1VarArr2[this.A].b = f39;
                    this.k.r(7);
                    this.k.u(1);
                    this.k.a(2);
                    return f3 > 0.005f && f4 <= 0.03490659f;
                }
                f = fD4;
                float f40 = this.t;
                if (fG2 >= f40) {
                    fC = fd1.c((fG2 - f40) - 0.005f, 0.0f, 0.2f);
                    fA = fd1.i(fA, fG2 - this.t);
                }
            }
            f2 = fC;
            z = true;
            if (z) {
            }
            float f322 = s23VarJ.a;
            float f332 = q23VarH5.a * f322;
            float f342 = s23VarJ.c;
            float f352 = f332 + (q23VarH4.a * f342);
            float f362 = (q23VarH5.b * f322) + (q23VarH4.b * f342);
            float f372 = s23VarJ.b;
            q23Var.a -= f8 * f352;
            q23Var.b -= f8 * f362;
            float f382 = f6 - (f10 * (((f322 * fD3) + f372) + (f342 * fD)));
            q23Var2.a += f9 * f352;
            q23Var2.b += f9 * f362;
            float f392 = f7 + (f11 * ((f322 * f) + f372 + (f342 * f5)));
            kt1[] kt1VarArr22 = yo2Var.b;
            kt1VarArr22[this.z].b = f382;
            kt1VarArr22[this.A].b = f392;
            this.k.r(7);
            this.k.u(1);
            this.k.a(2);
            if (f3 > 0.005f) {
            }
        }
        f = fD4;
        z = false;
        f2 = 0.0f;
        if (z) {
        }
        float f3222 = s23VarJ.a;
        float f3322 = q23VarH5.a * f3222;
        float f3422 = s23VarJ.c;
        float f3522 = f3322 + (q23VarH4.a * f3422);
        float f3622 = (q23VarH5.b * f3222) + (q23VarH4.b * f3422);
        float f3722 = s23VarJ.b;
        q23Var.a -= f8 * f3522;
        q23Var.b -= f8 * f3622;
        float f3822 = f6 - (f10 * (((f3222 * fD3) + f3722) + (f3422 * fD)));
        q23Var2.a += f9 * f3522;
        q23Var2.b += f9 * f3622;
        float f3922 = f7 + (f11 * ((f3222 * f) + f3722 + (f3422 * f5)));
        kt1[] kt1VarArr222 = yo2Var.b;
        kt1VarArr222[this.z].b = f3822;
        kt1VarArr222[this.A].b = f3922;
        this.k.r(7);
        this.k.u(1);
        this.k.a(2);
        if (f3 > 0.005f) {
        }
    }

    @Override // defpackage.r21
    public void i(yo2 yo2Var) {
        float f;
        float f2;
        int i;
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[this.z];
        q23 q23Var = t23Var.a;
        float f3 = t23Var.b;
        t23 t23Var2 = t23VarArr[this.A];
        q23 q23Var2 = t23Var2.a;
        float f4 = t23Var2.b;
        float f5 = this.D;
        float f6 = this.E;
        float f7 = this.F;
        float f8 = this.G;
        q23 q23VarH = this.k.h();
        if (this.x && this.y != i91.EQUAL) {
            q23VarH.n(q23Var2).p(q23Var);
            float fG = this.O * (this.v - ((q23.g(this.H, q23VarH) + (this.M * f4)) - (this.L * f3)));
            float f9 = this.r;
            float f10 = yo2Var.a.a * this.u;
            float fC = fd1.c(fG + f9, -f10, f10);
            this.r = fC;
            float f11 = fC - f9;
            q23 q23VarH2 = this.k.h();
            q23VarH2.n(this.H).j(f11);
            float f12 = this.L * f11;
            float f13 = f11 * this.M;
            q23Var.a -= q23VarH2.a * f5;
            q23Var.b -= q23VarH2.b * f5;
            f3 -= f12 * f7;
            q23Var2.a += q23VarH2.a * f6;
            q23Var2.b += q23VarH2.b * f6;
            f4 += f13 * f8;
            this.k.r(1);
        }
        q23 q23VarH3 = this.k.h();
        q23VarH.n(q23Var2).p(q23Var);
        q23VarH3.a = (q23.g(this.I, q23VarH) + (this.K * f4)) - (this.J * f3);
        q23VarH3.b = f4 - f3;
        if (!this.w || this.y == i91.INACTIVE) {
            float f14 = f4;
            float f15 = f3;
            q23 q23VarH4 = this.k.h();
            this.N.e(q23VarH3.k(), q23VarH4);
            q23VarH3.k();
            s23 s23Var = this.q;
            s23Var.a += q23VarH4.a;
            s23Var.b += q23VarH4.b;
            q23 q23VarH5 = this.k.h();
            q23VarH5.n(this.I).j(q23VarH4.a);
            float f16 = q23VarH4.a;
            float f17 = this.J * f16;
            float f18 = q23VarH4.b;
            float f19 = (f16 * this.K) + f18;
            q23Var.a -= q23VarH5.a * f5;
            q23Var.b -= q23VarH5.b * f5;
            f = f15 - (f7 * (f17 + f18));
            q23Var2.a += q23VarH5.a * f6;
            q23Var2.b += f6 * q23VarH5.b;
            f2 = f14 + (f8 * f19);
            i = 2;
            this.k.r(2);
        } else {
            q23VarH.n(q23Var2).p(q23Var);
            float fG2 = (q23.g(this.H, q23VarH) + (this.M * f4)) - (this.L * f3);
            s23 s23VarJ = this.k.j();
            s23VarJ.g(q23VarH3.a, q23VarH3.b, fG2);
            s23 s23VarJ2 = this.k.j();
            s23 s23VarJ3 = this.k.j();
            s23VarJ2.h(this.q);
            this.N.f(s23VarJ.f(), s23VarJ3);
            this.q.a(s23VarJ3);
            i91 i91Var = this.y;
            float f20 = f4;
            if (i91Var == i91.AT_LOWER) {
                s23 s23Var2 = this.q;
                s23Var2.c = fd1.i(s23Var2.c, 0.0f);
            } else if (i91Var == i91.AT_UPPER) {
                s23 s23Var3 = this.q;
                s23Var3.c = fd1.k(s23Var3.c, 0.0f);
            }
            q23 q23VarH6 = this.k.h();
            q23 q23VarH7 = this.k.h();
            s23 s23Var4 = this.N.c;
            float f21 = f3;
            q23VarH.m(s23Var4.a, s23Var4.b).j(this.q.c - s23VarJ2.c);
            q23VarH6.n(q23VarH3).k().p(q23VarH);
            this.N.e(q23VarH6, q23VarH7);
            q23VarH7.a(s23VarJ2.a, s23VarJ2.b);
            s23 s23Var5 = this.q;
            s23Var5.a = q23VarH7.a;
            s23Var5.b = q23VarH7.b;
            s23VarJ3.h(s23Var5).j(s23VarJ2);
            q23 q23VarH8 = this.k.h();
            q23VarH.n(this.H).j(s23VarJ3.c);
            q23VarH8.n(this.I).j(s23VarJ3.a).b(q23VarH);
            float f22 = s23VarJ3.a;
            float f23 = this.J * f22;
            float f24 = s23VarJ3.b;
            float f25 = s23VarJ3.c;
            float f26 = f23 + f24 + (this.L * f25);
            float f27 = (f22 * this.K) + f24 + (f25 * this.M);
            q23Var.a -= q23VarH8.a * f5;
            q23Var.b -= q23VarH8.b * f5;
            f = f21 - (f7 * f26);
            q23Var2.a += q23VarH8.a * f6;
            q23Var2.b += f6 * q23VarH8.b;
            f2 = f20 + (f8 * f27);
            this.k.r(3);
            this.k.u(3);
            i = 2;
        }
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.z].b = f;
        t23VarArr2[this.A].b = f2;
        this.k.r(i);
    }
}
