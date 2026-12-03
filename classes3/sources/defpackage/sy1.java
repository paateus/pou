package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class sy1 extends r21 {
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public final q23 l;
    public final q23 m;
    public final q23 n;
    public final q23 o;
    public float p;
    public float q;
    public float r;
    public int s;
    public int t;
    public final q23 u;
    public final q23 v;
    public final q23 w;
    public final q23 x;
    public final q23 y;
    public final q23 z;

    public sy1(vx0 vx0Var, ty1 ty1Var) {
        super(vx0Var, ty1Var);
        this.l = new q23();
        this.m = new q23();
        this.n = new q23();
        this.o = new q23();
        this.u = new q23();
        this.v = new q23();
        this.w = new q23();
        this.x = new q23();
        this.y = new q23();
        this.z = new q23();
        throw null;
    }

    @Override // defpackage.r21
    public void g(yo2 yo2Var) {
        km kmVar = this.f;
        this.s = kmVar.c;
        this.t = this.g.c;
        this.y.n(kmVar.e.a);
        this.z.n(this.g.e.a);
        km kmVar2 = this.f;
        this.A = kmVar2.r;
        km kmVar3 = this.g;
        this.B = kmVar3.r;
        this.C = kmVar2.t;
        this.D = kmVar3.t;
        kt1[] kt1VarArr = yo2Var.b;
        int i = this.s;
        kt1 kt1Var = kt1VarArr[i];
        q23 q23Var = kt1Var.a;
        float f = kt1Var.b;
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[i];
        q23 q23Var2 = t23Var.a;
        float fD = t23Var.b;
        int i2 = this.t;
        kt1 kt1Var2 = kt1VarArr[i2];
        q23 q23Var3 = kt1Var2.a;
        float f2 = kt1Var2.b;
        t23 t23Var2 = t23VarArr[i2];
        q23 q23Var4 = t23Var2.a;
        float fD2 = t23Var2.b;
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        q23 q23VarH = this.k.h();
        p42VarE.h(f);
        p42VarE2.h(f2);
        p42.d(p42VarE, q23VarH.n(this.n).p(this.y), this.w);
        p42.d(p42VarE2, q23VarH.n(this.o).p(this.z), this.x);
        this.u.n(q23Var).b(this.w).p(this.l);
        this.v.n(q23Var3).b(this.x).p(this.m);
        float fH = this.u.h();
        float fH2 = this.v.h();
        q23 q23Var5 = this.u;
        if (fH > 0.049999997f) {
            q23Var5.j(1.0f / fH);
        } else {
            q23Var5.o();
        }
        q23 q23Var6 = this.v;
        if (fH2 > 0.049999997f) {
            q23Var6.j(1.0f / fH2);
        } else {
            q23Var6.o();
        }
        float fD3 = q23.d(this.w, this.u);
        float fD4 = q23.d(this.x, this.v);
        float f3 = this.A + (this.C * fD3 * fD3);
        float f4 = this.B + (this.D * fD4 * fD4);
        float f5 = this.q;
        float f6 = f3 + (f5 * f5 * f4);
        this.E = f6;
        if (f6 > 0.0f) {
            this.E = 1.0f / f6;
        }
        aw2 aw2Var = yo2Var.a;
        if (aw2Var.f) {
            this.r *= aw2Var.c;
            q23 q23VarH2 = this.k.h();
            q23 q23VarH3 = this.k.h();
            q23VarH2.n(this.u).j(-this.r);
            q23VarH3.n(this.v).j((-this.q) * this.r);
            float f7 = q23Var2.a;
            float f8 = this.A;
            q23Var2.a = f7 + (q23VarH2.a * f8);
            q23Var2.b += f8 * q23VarH2.b;
            fD += this.C * q23.d(this.w, q23VarH2);
            float f9 = q23Var4.a;
            float f10 = this.B;
            q23Var4.a = f9 + (q23VarH3.a * f10);
            q23Var4.b += f10 * q23VarH3.b;
            fD2 += this.D * q23.d(this.x, q23VarH3);
            this.k.r(2);
        } else {
            this.r = 0.0f;
        }
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.s].b = fD;
        t23VarArr2[this.t].b = fD2;
        this.k.r(1);
        this.k.a(2);
    }

    @Override // defpackage.r21
    public boolean h(yo2 yo2Var) {
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        q23 q23VarH3 = this.k.h();
        q23 q23VarH4 = this.k.h();
        q23 q23VarH5 = this.k.h();
        q23 q23VarH6 = this.k.h();
        q23 q23VarH7 = this.k.h();
        kt1[] kt1VarArr = yo2Var.b;
        kt1 kt1Var = kt1VarArr[this.s];
        q23 q23Var = kt1Var.a;
        float f = kt1Var.b;
        kt1 kt1Var2 = kt1VarArr[this.t];
        q23 q23Var2 = kt1Var2.a;
        float f2 = kt1Var2.b;
        p42VarE.h(f);
        p42VarE2.h(f2);
        p42.d(p42VarE, q23VarH5.n(this.n).p(this.y), q23VarH);
        p42.d(p42VarE2, q23VarH5.n(this.o).p(this.z), q23VarH2);
        q23VarH3.n(q23Var).b(q23VarH).p(this.l);
        q23VarH4.n(q23Var2).b(q23VarH2).p(this.m);
        float fH = q23VarH3.h();
        float fH2 = q23VarH4.h();
        if (fH > 0.049999997f) {
            q23VarH3.j(1.0f / fH);
        } else {
            q23VarH3.o();
        }
        if (fH2 > 0.049999997f) {
            q23VarH4.j(1.0f / fH2);
        } else {
            q23VarH4.o();
        }
        float fD = q23.d(q23VarH, q23VarH3);
        float fD2 = q23.d(q23VarH2, q23VarH4);
        float f3 = this.A + (this.C * fD * fD);
        float f4 = this.B + (this.D * fD2 * fD2);
        float f5 = this.q;
        float f6 = f3 + (f5 * f5 * f4);
        if (f6 > 0.0f) {
            f6 = 1.0f / f6;
        }
        float f7 = (this.p - fH) - (f5 * fH2);
        float fA = fd1.a(f7);
        float f8 = (-f6) * f7;
        q23VarH6.n(q23VarH3).j(-f8);
        q23VarH7.n(q23VarH4).j((-this.q) * f8);
        float f9 = q23Var.a;
        float f10 = this.A;
        q23Var.a = f9 + (q23VarH6.a * f10);
        q23Var.b += f10 * q23VarH6.b;
        float fD3 = f + (this.C * q23.d(q23VarH, q23VarH6));
        float f11 = q23Var2.a;
        float f12 = this.B;
        q23Var2.a = f11 + (q23VarH7.a * f12);
        q23Var2.b += f12 * q23VarH7.b;
        float fD4 = f2 + (this.D * q23.d(q23VarH2, q23VarH7));
        kt1[] kt1VarArr2 = yo2Var.b;
        kt1VarArr2[this.s].b = fD3;
        kt1VarArr2[this.t].b = fD4;
        this.k.a(2);
        this.k.r(7);
        return fA < 0.005f;
    }

    @Override // defpackage.r21
    public void i(yo2 yo2Var) {
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[this.s];
        q23 q23Var = t23Var.a;
        float f = t23Var.b;
        t23 t23Var2 = t23VarArr[this.t];
        q23 q23Var2 = t23Var2.a;
        float f2 = t23Var2.b;
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        q23 q23VarH3 = this.k.h();
        q23 q23VarH4 = this.k.h();
        q23.e(f, this.w, q23VarH);
        q23VarH.b(q23Var);
        q23.e(f2, this.x, q23VarH2);
        q23VarH2.b(q23Var2);
        float fG = (-this.E) * ((-q23.g(this.u, q23VarH)) - (this.q * q23.g(this.v, q23VarH2)));
        this.r += fG;
        q23VarH3.n(this.u).j(-fG);
        q23VarH4.n(this.v).j((-this.q) * fG);
        float f3 = q23Var.a;
        float f4 = this.A;
        q23Var.a = f3 + (q23VarH3.a * f4);
        q23Var.b += f4 * q23VarH3.b;
        float fD = f + (this.C * q23.d(this.w, q23VarH3));
        float f5 = q23Var2.a;
        float f6 = this.B;
        q23Var2.a = f5 + (q23VarH4.a * f6);
        q23Var2.b += f6 * q23VarH4.b;
        float fD2 = f2 + (this.D * q23.d(this.x, q23VarH4));
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.s].b = fD;
        t23VarArr2[this.t].b = fD2;
        this.k.r(4);
    }
}
