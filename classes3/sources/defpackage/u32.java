package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class u32 extends r21 {
    public final q23 A;
    public final q23 B;
    public float C;
    public float D;
    public float E;
    public float F;
    public final tc1 G;
    public float H;
    public i91 I;
    public final q23 l;
    public final q23 m;
    public final s23 n;
    public float o;
    public boolean p;
    public float q;
    public float r;
    public boolean s;
    public float t;
    public float u;
    public float v;
    public int w;
    public int x;
    public final q23 y;
    public final q23 z;

    public u32(vx0 vx0Var, v32 v32Var) {
        super(vx0Var, v32Var);
        q23 q23Var = new q23();
        this.l = q23Var;
        q23 q23Var2 = new q23();
        this.m = q23Var2;
        this.n = new s23();
        this.y = new q23();
        this.z = new q23();
        this.A = new q23();
        this.B = new q23();
        this.G = new tc1();
        q23Var.n(v32Var.f);
        q23Var2.n(v32Var.g);
        this.t = v32Var.h;
        this.o = 0.0f;
        this.u = v32Var.j;
        this.v = v32Var.k;
        this.q = v32Var.n;
        this.r = v32Var.m;
        this.s = v32Var.i;
        this.p = v32Var.l;
        this.I = i91.INACTIVE;
    }

    @Override // defpackage.r21
    public void g(yo2 yo2Var) {
        float fD;
        float fD2;
        km kmVar = this.f;
        this.w = kmVar.c;
        this.x = this.g.c;
        this.A.n(kmVar.e.a);
        this.B.n(this.g.e.a);
        km kmVar2 = this.f;
        this.C = kmVar2.r;
        km kmVar3 = this.g;
        this.D = kmVar3.r;
        this.E = kmVar2.t;
        this.F = kmVar3.t;
        kt1[] kt1VarArr = yo2Var.b;
        int i = this.w;
        float f = kt1VarArr[i].b;
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[i];
        q23 q23Var = t23Var.a;
        float f2 = t23Var.b;
        int i2 = this.x;
        float f3 = kt1VarArr[i2].b;
        t23 t23Var2 = t23VarArr[i2];
        q23 q23Var2 = t23Var2.a;
        float f4 = t23Var2.b;
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        q23 q23VarH = this.k.h();
        p42VarE.h(f);
        p42VarE2.h(f3);
        p42.d(p42VarE, q23VarH.n(this.l).p(this.A), this.y);
        p42.d(p42VarE2, q23VarH.n(this.m).p(this.B), this.z);
        float f5 = this.C;
        float f6 = this.D;
        float f7 = this.E;
        float f8 = this.F;
        float f9 = f7 + f8;
        boolean z = f9 == 0.0f;
        tc1 tc1Var = this.G;
        s23 s23Var = tc1Var.a;
        float f10 = f5 + f6;
        q23 q23Var3 = this.y;
        float f11 = q23Var3.b;
        q23 q23Var4 = this.z;
        float f12 = q23Var4.b;
        s23Var.a = f10 + (f11 * f11 * f7) + (f12 * f12 * f8);
        s23 s23Var2 = tc1Var.b;
        float f13 = q23Var3.a;
        float f14 = q23Var4.a;
        s23Var2.a = (((-f11) * f13) * f7) - ((f12 * f14) * f8);
        s23 s23Var3 = tc1Var.c;
        float f15 = ((-f11) * f7) - (f12 * f8);
        s23Var3.a = f15;
        s23Var.b = s23Var2.a;
        s23Var2.b = f10 + (f13 * f13 * f7) + (f14 * f14 * f8);
        float f16 = (f13 * f7) + (f14 * f8);
        s23Var3.b = f16;
        s23Var.c = f15;
        s23Var2.c = f16;
        s23Var3.c = f9;
        this.H = f9;
        if (f9 > 0.0f) {
            this.H = 1.0f / f9;
        }
        if (!this.p || z) {
            this.o = 0.0f;
        }
        if (!this.s || z) {
            this.I = i91.INACTIVE;
        } else {
            float f17 = (f3 - f) - this.t;
            if (fd1.a(this.v - this.u) < 0.06981318f) {
                this.I = i91.EQUAL;
            } else if (f17 <= this.u) {
                i91 i91Var = this.I;
                i91 i91Var2 = i91.AT_LOWER;
                if (i91Var != i91Var2) {
                    this.n.c = 0.0f;
                }
                this.I = i91Var2;
            } else if (f17 >= this.v) {
                i91 i91Var3 = this.I;
                i91 i91Var4 = i91.AT_UPPER;
                if (i91Var3 != i91Var4) {
                    this.n.c = 0.0f;
                }
                this.I = i91Var4;
            } else {
                this.I = i91.INACTIVE;
                this.n.c = 0.0f;
            }
        }
        if (yo2Var.a.f) {
            q23 q23VarH2 = this.k.h();
            s23 s23Var4 = this.n;
            float f18 = s23Var4.a;
            float f19 = yo2Var.a.c;
            float f20 = f18 * f19;
            s23Var4.a = f20;
            float f21 = s23Var4.b * f19;
            s23Var4.b = f21;
            this.o *= f19;
            q23VarH2.a = f20;
            q23VarH2.b = f21;
            q23Var.a -= f20 * f5;
            q23Var.b -= f21 * f5;
            fD = f2 - (f7 * ((q23.d(this.y, q23VarH2) + this.o) + this.n.c));
            q23Var2.a += q23VarH2.a * f6;
            q23Var2.b += f6 * q23VarH2.b;
            fD2 = f4 + (f8 * (q23.d(this.z, q23VarH2) + this.o + this.n.c));
            this.k.r(1);
        } else {
            this.n.i();
            this.o = 0.0f;
            fD = f2;
            fD2 = f4;
        }
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.w].b = fD;
        t23VarArr2[this.x].b = fD2;
        this.k.r(1);
        this.k.a(2);
    }

    @Override // defpackage.r21
    public boolean h(yo2 yo2Var) {
        boolean z;
        i91 i91Var;
        float fA;
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        kt1[] kt1VarArr = yo2Var.b;
        kt1 kt1Var = kt1VarArr[this.w];
        q23 q23Var = kt1Var.a;
        float f = kt1Var.b;
        kt1 kt1Var2 = kt1VarArr[this.x];
        q23 q23Var2 = kt1Var2.a;
        float f2 = kt1Var2.b;
        p42VarE.h(f);
        p42VarE2.h(f2);
        float fC = 0.0f;
        boolean z2 = this.E + this.F == 0.0f;
        if (!this.s || (i91Var = this.I) == i91.INACTIVE || z2) {
            z = false;
        } else {
            float f3 = (f2 - f) - this.t;
            z = false;
            if (i91Var == i91.EQUAL) {
                float fC2 = fd1.c(f3 - this.u, -0.13962635f, 0.13962635f);
                fC = (-this.H) * fC2;
                fA = fd1.a(fC2);
            } else if (i91Var == i91.AT_LOWER) {
                float f4 = f3 - this.u;
                fC = (-this.H) * fd1.c(f4 + 0.03490659f, -0.13962635f, 0.0f);
                fA = -f4;
            } else if (i91Var == i91.AT_UPPER) {
                fA = f3 - this.v;
                fC = fd1.c(fA - 0.03490659f, 0.0f, 0.13962635f) * (-this.H);
            } else {
                fA = 0.0f;
            }
            f -= this.E * fC;
            f2 += this.F * fC;
            fC = fA;
        }
        p42VarE.h(f);
        p42VarE2.h(f2);
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        q23 q23VarH3 = this.k.h();
        q23 q23VarH4 = this.k.h();
        p42.d(p42VarE, q23VarH3.n(this.l).p(this.A), q23VarH);
        p42.d(p42VarE2, q23VarH3.n(this.m).p(this.B), q23VarH2);
        q23VarH3.n(q23Var2).b(q23VarH2).p(q23Var).p(q23VarH);
        float fH = q23VarH3.h();
        float f5 = this.C;
        float f6 = this.D;
        float f7 = this.E;
        float f8 = this.F;
        sc1 sc1VarT = this.k.t();
        q23 q23Var3 = sc1VarT.a;
        float f9 = f5 + f6;
        float f10 = f2;
        float f11 = q23VarH.b;
        float f12 = f9 + (f7 * f11 * f11);
        float f13 = q23VarH2.b;
        q23Var3.a = f12 + (f8 * f13 * f13);
        float f14 = ((q23VarH.a * (-f7)) * f11) - ((q23VarH2.a * f8) * f13);
        q23Var3.b = f14;
        q23 q23Var4 = sc1VarT.b;
        q23Var4.a = f14;
        float f15 = q23VarH.a;
        float f16 = f9 + (f7 * f15 * f15);
        float f17 = q23VarH2.a;
        q23Var4.b = f16 + (f8 * f17 * f17);
        sc1VarT.e(q23VarH3, q23VarH4);
        q23VarH4.k();
        q23Var.a -= q23VarH4.a * f5;
        q23Var.b -= q23VarH4.b * f5;
        float fD = f - (f7 * q23.d(q23VarH, q23VarH4));
        q23Var2.a += q23VarH4.a * f6;
        q23Var2.b += f6 * q23VarH4.b;
        float fD2 = f10 + (f8 * q23.d(q23VarH2, q23VarH4));
        this.k.r(4);
        this.k.g(1);
        kt1[] kt1VarArr2 = yo2Var.b;
        kt1VarArr2[this.w].b = fD;
        kt1VarArr2[this.x].b = fD2;
        this.k.a(2);
        if (fH > 0.005f || fC > 0.03490659f) {
            return z;
        }
        return true;
    }

    @Override // defpackage.r21
    public void i(yo2 yo2Var) {
        float fD;
        float fD2;
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[this.w];
        q23 q23Var = t23Var.a;
        float f = t23Var.b;
        t23 t23Var2 = t23VarArr[this.x];
        q23 q23Var2 = t23Var2.a;
        float f2 = t23Var2.b;
        float f3 = this.C;
        float f4 = this.D;
        float f5 = this.E;
        float f6 = this.F;
        boolean z = f5 + f6 == 0.0f;
        if (this.p && this.I != i91.EQUAL && !z) {
            float f7 = (-this.H) * ((f2 - f) - this.r);
            float f8 = this.o;
            float f9 = yo2Var.a.a * this.q;
            float fC = fd1.c(f7 + f8, -f9, f9);
            this.o = fC;
            float f10 = fC - f8;
            f -= f5 * f10;
            f2 += f10 * f6;
        }
        q23 q23VarH = this.k.h();
        if (!this.s || this.I == i91.INACTIVE || z) {
            q23 q23VarH2 = this.k.h();
            q23 q23VarH3 = this.k.h();
            q23.e(f, this.y, q23VarH);
            q23.e(f2, this.z, q23VarH2);
            q23VarH2.b(q23Var2).p(q23Var).p(q23VarH);
            this.G.e(q23VarH2.k(), q23VarH3);
            s23 s23Var = this.n;
            float f11 = s23Var.a;
            float f12 = q23VarH3.a;
            s23Var.a = f11 + f12;
            float f13 = s23Var.b;
            float f14 = q23VarH3.b;
            s23Var.b = f13 + f14;
            q23Var.a -= f12 * f3;
            q23Var.b -= f3 * f14;
            fD = f - (f5 * q23.d(this.y, q23VarH3));
            q23Var2.a += q23VarH3.a * f4;
            q23Var2.b += f4 * q23VarH3.b;
            fD2 = f2 + (f6 * q23.d(this.z, q23VarH3));
            this.k.r(2);
        } else {
            q23 q23VarH4 = this.k.h();
            s23 s23VarJ = this.k.j();
            q23.e(f, this.y, q23VarH);
            q23.e(f2, this.z, q23VarH4);
            q23VarH4.b(q23Var2).p(q23Var).p(q23VarH);
            s23VarJ.g(q23VarH4.a, q23VarH4.b, f2 - f);
            s23 s23VarJ2 = this.k.j();
            this.G.f(s23VarJ, s23VarJ2);
            s23VarJ2.f();
            i91 i91Var = this.I;
            if (i91Var == i91.EQUAL) {
                this.n.a(s23VarJ2);
            } else if (i91Var == i91.AT_LOWER) {
                s23 s23Var2 = this.n;
                if (s23Var2.c + s23VarJ2.c < 0.0f) {
                    q23 q23VarH5 = this.k.h();
                    s23 s23Var3 = this.G.c;
                    q23VarH5.m(s23Var3.a, s23Var3.b).j(this.n.c).p(q23VarH4);
                    this.G.e(q23VarH5, q23VarH);
                    float f15 = q23VarH.a;
                    s23VarJ2.a = f15;
                    float f16 = q23VarH.b;
                    s23VarJ2.b = f16;
                    s23 s23Var4 = this.n;
                    s23VarJ2.c = -s23Var4.c;
                    s23Var4.a += f15;
                    s23Var4.b += f16;
                    s23Var4.c = 0.0f;
                    this.k.r(1);
                } else {
                    s23Var2.a(s23VarJ2);
                }
            } else if (i91Var == i91.AT_UPPER) {
                s23 s23Var5 = this.n;
                if (s23Var5.c + s23VarJ2.c > 0.0f) {
                    q23 q23VarH6 = this.k.h();
                    s23 s23Var6 = this.G.c;
                    q23VarH6.m(s23Var6.a, s23Var6.b).j(this.n.c).p(q23VarH4);
                    this.G.e(q23VarH6, q23VarH);
                    float f17 = q23VarH.a;
                    s23VarJ2.a = f17;
                    float f18 = q23VarH.b;
                    s23VarJ2.b = f18;
                    s23 s23Var7 = this.n;
                    s23VarJ2.c = -s23Var7.c;
                    s23Var7.a += f17;
                    s23Var7.b += f18;
                    s23Var7.c = 0.0f;
                    this.k.r(1);
                } else {
                    s23Var5.a(s23VarJ2);
                }
            }
            q23 q23VarH7 = this.k.h();
            q23VarH7.m(s23VarJ2.a, s23VarJ2.b);
            q23Var.a -= q23VarH7.a * f3;
            q23Var.b -= f3 * q23VarH7.b;
            fD = f - (f5 * (q23.d(this.y, q23VarH7) + s23VarJ2.c));
            q23Var2.a += q23VarH7.a * f4;
            q23Var2.b += f4 * q23VarH7.b;
            fD2 = f2 + (f6 * (q23.d(this.z, q23VarH7) + s23VarJ2.c));
            this.k.r(2);
            this.k.u(2);
        }
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.w].b = fD;
        t23VarArr2[this.x].b = fD2;
        this.k.r(1);
    }
}
