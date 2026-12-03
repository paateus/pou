package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class c73 extends r21 {
    public float A;
    public float B;
    public float C;
    public final tc1 D;
    public float l;
    public float m;
    public float n;
    public final q23 o;
    public final q23 p;
    public float q;
    public float r;
    public final s23 s;
    public int t;
    public int u;
    public final q23 v;
    public final q23 w;
    public final q23 x;
    public final q23 y;
    public float z;

    public c73(vx0 vx0Var, d73 d73Var) {
        super(vx0Var, d73Var);
        this.v = new q23();
        this.w = new q23();
        this.x = new q23();
        this.y = new q23();
        this.D = new tc1();
        throw null;
    }

    @Override // defpackage.r21
    public void g(yo2 yo2Var) {
        float fD;
        float fD2;
        km kmVar = this.f;
        this.t = kmVar.c;
        this.u = this.g.c;
        this.x.n(kmVar.e.a);
        this.y.n(this.g.e.a);
        km kmVar2 = this.f;
        this.z = kmVar2.r;
        km kmVar3 = this.g;
        this.A = kmVar3.r;
        this.B = kmVar2.t;
        this.C = kmVar3.t;
        kt1[] kt1VarArr = yo2Var.b;
        int i = this.t;
        float f = kt1VarArr[i].b;
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[i];
        q23 q23Var = t23Var.a;
        float f2 = t23Var.b;
        int i2 = this.u;
        float f3 = kt1VarArr[i2].b;
        t23 t23Var2 = t23VarArr[i2];
        q23 q23Var2 = t23Var2.a;
        float f4 = t23Var2.b;
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        q23 q23VarH = this.k.h();
        p42VarE.h(f);
        p42VarE2.h(f3);
        p42.d(p42VarE, q23VarH.n(this.o).p(this.x), this.v);
        p42.d(p42VarE2, q23VarH.n(this.p).p(this.y), this.w);
        float f5 = this.z;
        float f6 = this.A;
        float f7 = this.B;
        float f8 = this.C;
        tc1 tc1VarM = this.k.m();
        s23 s23Var = tc1VarM.a;
        float f9 = f5 + f6;
        q23 q23Var3 = this.v;
        float f10 = q23Var3.b;
        q23 q23Var4 = this.w;
        float f11 = q23Var4.b;
        s23Var.a = f9 + (f10 * f10 * f7) + (f11 * f11 * f8);
        s23 s23Var2 = tc1VarM.b;
        float f12 = q23Var3.a;
        float f13 = q23Var4.a;
        s23Var2.a = (((-f10) * f12) * f7) - ((f11 * f13) * f8);
        s23 s23Var3 = tc1VarM.c;
        float f14 = ((-f10) * f7) - (f11 * f8);
        s23Var3.a = f14;
        s23Var.b = s23Var2.a;
        s23Var2.b = f9 + (f12 * f12 * f7) + (f13 * f13 * f8);
        float f15 = (f12 * f7) + (f13 * f8);
        s23Var3.b = f15;
        s23Var.c = f14;
        s23Var2.c = f15;
        float f16 = f7 + f8;
        s23Var3.c = f16;
        float f17 = this.l;
        tc1 tc1Var = this.D;
        if (f17 > 0.0f) {
            tc1VarM.a(tc1Var);
            float f18 = f16 > 0.0f ? 1.0f / f16 : 0.0f;
            float f19 = (f3 - f) - this.q;
            float f20 = this.l * 6.2831855f;
            float f21 = 2.0f * f18 * this.m * f20;
            float f22 = f18 * f20 * f20;
            float f23 = yo2Var.a.a;
            float f24 = (f21 + (f23 * f22)) * f23;
            this.r = f24;
            float f25 = f24 != 0.0f ? 1.0f / f24 : 0.0f;
            this.r = f25;
            this.n = f19 * f23 * f22 * f25;
            float f26 = f16 + f25;
            this.D.c.c = f26 != 0.0f ? 1.0f / f26 : 0.0f;
        } else {
            tc1VarM.b(tc1Var);
            this.r = 0.0f;
            this.n = 0.0f;
        }
        if (yo2Var.a.f) {
            q23 q23VarH2 = this.k.h();
            this.s.e(yo2Var.a.c);
            s23 s23Var4 = this.s;
            q23VarH2.m(s23Var4.a, s23Var4.b);
            q23Var.a -= q23VarH2.a * f5;
            q23Var.b -= f5 * q23VarH2.b;
            fD2 = f2 - (f7 * (q23.d(this.v, q23VarH2) + this.s.c));
            q23Var2.a += q23VarH2.a * f6;
            q23Var2.b += f6 * q23VarH2.b;
            fD = f4 + (f8 * (q23.d(this.w, q23VarH2) + this.s.c));
            this.k.r(1);
        } else {
            this.s.i();
            fD = f4;
            fD2 = f2;
        }
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.t].b = fD2;
        t23VarArr2[this.u].b = fD;
        this.k.r(1);
        this.k.a(2);
        this.k.b(1);
    }

    @Override // defpackage.r21
    public boolean h(yo2 yo2Var) {
        float fD;
        float fD2;
        float fH;
        kt1[] kt1VarArr = yo2Var.b;
        kt1 kt1Var = kt1VarArr[this.t];
        q23 q23Var = kt1Var.a;
        float f = kt1Var.b;
        kt1 kt1Var2 = kt1VarArr[this.u];
        q23 q23Var2 = kt1Var2.a;
        float f2 = kt1Var2.b;
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        q23 q23VarH3 = this.k.h();
        p42VarE.h(f);
        p42VarE2.h(f2);
        float f3 = this.z;
        float f4 = this.A;
        float f5 = this.B;
        float f6 = this.C;
        p42.d(p42VarE, q23VarH.n(this.o).p(this.x), q23VarH2);
        p42.d(p42VarE2, q23VarH.n(this.p).p(this.y), q23VarH3);
        tc1 tc1VarM = this.k.m();
        q23 q23VarH4 = this.k.h();
        q23 q23VarH5 = this.k.h();
        s23 s23Var = tc1VarM.a;
        float f7 = f3 + f4;
        float f8 = q23VarH2.b;
        float f9 = q23VarH3.b;
        s23Var.a = f7 + (f8 * f8 * f5) + (f9 * f9 * f6);
        s23 s23Var2 = tc1VarM.b;
        float f10 = q23VarH2.a;
        float f11 = (-f8) * f10 * f5;
        float f12 = q23VarH3.a;
        s23Var2.a = f11 - ((f9 * f12) * f6);
        s23 s23Var3 = tc1VarM.c;
        float f13 = ((-f8) * f5) - (f9 * f6);
        s23Var3.a = f13;
        s23Var.b = s23Var2.a;
        s23Var2.b = f7 + (f10 * f10 * f5) + (f12 * f12 * f6);
        float f14 = (f10 * f5) + (f12 * f6);
        s23Var3.b = f14;
        s23Var.c = f13;
        s23Var2.c = f14;
        s23Var3.c = f5 + f6;
        float f15 = 0.0f;
        if (this.l > 0.0f) {
            q23VarH4.n(q23Var2).b(q23VarH3).p(q23Var).p(q23VarH2);
            fH = q23VarH4.h();
            tc1VarM.e(q23VarH4, q23VarH5);
            q23VarH5.k();
            q23Var.a -= q23VarH5.a * f3;
            q23Var.b -= q23VarH5.b * f3;
            fD = f - (f5 * q23.d(q23VarH2, q23VarH5));
            q23Var2.a += f4 * q23VarH5.a;
            q23Var2.b += f4 * q23VarH5.b;
            fD2 = f2 + (f6 * q23.d(q23VarH3, q23VarH5));
        } else {
            q23VarH4.n(q23Var2).b(q23VarH3).p(q23Var).p(q23VarH2);
            float f16 = (f2 - f) - this.q;
            float fH2 = q23VarH4.h();
            float fA = fd1.a(f16);
            s23 s23VarJ = this.k.j();
            s23 s23VarJ2 = this.k.j();
            s23VarJ.g(q23VarH4.a, q23VarH4.b, f16);
            tc1VarM.f(s23VarJ, s23VarJ2);
            s23VarJ2.f();
            q23VarH5.m(s23VarJ2.a, s23VarJ2.b);
            q23Var.a -= f3 * q23VarH5.a;
            q23Var.b -= f3 * q23VarH5.b;
            fD = f - (f5 * (q23.d(q23VarH2, q23VarH5) + s23VarJ2.c));
            q23Var2.a += q23VarH5.a * f4;
            q23Var2.b += q23VarH5.b * f4;
            fD2 = f2 + (f6 * (q23.d(q23VarH3, q23VarH5) + s23VarJ2.c));
            this.k.u(2);
            fH = fH2;
            f15 = fA;
        }
        kt1[] kt1VarArr2 = yo2Var.b;
        kt1VarArr2[this.t].b = fD;
        kt1VarArr2[this.u].b = fD2;
        this.k.r(5);
        this.k.a(2);
        this.k.b(1);
        return fH <= 0.005f && f15 <= 0.03490659f;
    }

    @Override // defpackage.r21
    public void i(yo2 yo2Var) {
        float fD;
        float fD2;
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[this.t];
        q23 q23Var = t23Var.a;
        float f = t23Var.b;
        t23 t23Var2 = t23VarArr[this.u];
        q23 q23Var2 = t23Var2.a;
        float f2 = t23Var2.b;
        float f3 = this.z;
        float f4 = this.A;
        float f5 = this.B;
        float f6 = this.C;
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        q23 q23VarH3 = this.k.h();
        if (this.l > 0.0f) {
            float f7 = -this.D.c.c;
            float f8 = (f2 - f) + this.n;
            float f9 = this.r;
            s23 s23Var = this.s;
            float f10 = s23Var.c;
            float f11 = f7 * (f8 + (f9 * f10));
            s23Var.c = f10 + f11;
            float f12 = f - (f5 * f11);
            float f13 = f2 + (f11 * f6);
            q23.e(f13, this.w, q23VarH);
            q23.e(f12, this.v, q23VarH3);
            q23VarH.b(q23Var2).p(q23Var).p(q23VarH3);
            tc1.c(this.D, q23VarH, q23VarH2);
            q23VarH2.k();
            s23 s23Var2 = this.s;
            float f14 = s23Var2.a;
            float f15 = q23VarH2.a;
            s23Var2.a = f14 + f15;
            float f16 = s23Var2.b;
            float f17 = q23VarH2.b;
            s23Var2.b = f16 + f17;
            q23Var.a -= f3 * f15;
            q23Var.b -= f3 * f17;
            fD = f12 - (f5 * q23.d(this.v, q23VarH2));
            q23Var2.a += f4 * q23VarH2.a;
            q23Var2.b += f4 * q23VarH2.b;
            fD2 = f13 + (f6 * q23.d(this.w, q23VarH2));
        } else {
            q23.e(f, this.v, q23VarH3);
            q23.e(f2, this.w, q23VarH);
            q23VarH.b(q23Var2).p(q23Var).p(q23VarH3);
            s23 s23VarJ = this.k.j();
            s23VarJ.g(q23VarH.a, q23VarH.b, f2 - f);
            s23 s23VarJ2 = this.k.j();
            tc1.d(this.D, s23VarJ, s23VarJ2);
            s23VarJ2.f();
            this.s.a(s23VarJ2);
            q23VarH2.m(s23VarJ2.a, s23VarJ2.b);
            q23Var.a -= q23VarH2.a * f3;
            q23Var.b -= q23VarH2.b * f3;
            fD = f - (f5 * (q23.d(this.v, q23VarH2) + s23VarJ2.c));
            q23Var2.a += q23VarH2.a * f4;
            q23Var2.b += q23VarH2.b * f4;
            fD2 = f2 + (f6 * (q23.d(this.w, q23VarH2) + s23VarJ2.c));
            this.k.u(2);
        }
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.t].b = fD;
        t23VarArr2[this.u].b = fD2;
        this.k.r(3);
    }
}
