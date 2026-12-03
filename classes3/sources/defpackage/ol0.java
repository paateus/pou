package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ol0 extends r21 {
    public float A;
    public final sc1 B;
    public float C;
    public final q23 l;
    public final q23 m;
    public final q23 n;
    public float o;
    public float p;
    public float q;
    public int r;
    public int s;
    public final q23 t;
    public final q23 u;
    public final q23 v;
    public final q23 w;
    public float x;
    public float y;
    public float z;

    public ol0(vx0 vx0Var, pl0 pl0Var) {
        super(vx0Var, pl0Var);
        this.t = new q23();
        this.u = new q23();
        this.v = new q23();
        this.w = new q23();
        this.B = new sc1();
        throw null;
    }

    @Override // defpackage.r21
    public void g(yo2 yo2Var) {
        float f;
        float fD;
        km kmVar = this.f;
        this.r = kmVar.c;
        this.s = this.g.c;
        this.v.n(kmVar.e.a);
        this.w.n(this.g.e.a);
        km kmVar2 = this.f;
        this.x = kmVar2.r;
        km kmVar3 = this.g;
        this.y = kmVar3.r;
        this.z = kmVar2.t;
        this.A = kmVar3.t;
        kt1[] kt1VarArr = yo2Var.b;
        int i = this.r;
        float f2 = kt1VarArr[i].b;
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[i];
        q23 q23Var = t23Var.a;
        float f3 = t23Var.b;
        int i2 = this.s;
        float f4 = kt1VarArr[i2].b;
        t23 t23Var2 = t23VarArr[i2];
        q23 q23Var2 = t23Var2.a;
        float f5 = t23Var2.b;
        q23 q23VarH = this.k.h();
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        p42VarE.h(f2);
        p42VarE2.h(f4);
        p42.d(p42VarE, q23VarH.n(this.l).p(this.v), this.t);
        p42.d(p42VarE2, q23VarH.n(this.m).p(this.w), this.u);
        float f6 = this.x;
        float f7 = this.y;
        float f8 = this.z;
        float f9 = this.A;
        sc1 sc1VarT = this.k.t();
        q23 q23Var3 = sc1VarT.a;
        float f10 = f6 + f7;
        q23 q23Var4 = this.t;
        float f11 = q23Var4.b;
        q23 q23Var5 = this.u;
        float f12 = q23Var5.b;
        q23Var3.a = f10 + (f8 * f11 * f11) + (f9 * f12 * f12);
        float f13 = ((q23Var4.a * (-f8)) * f11) - ((q23Var5.a * f9) * f12);
        q23Var3.b = f13;
        q23 q23Var6 = sc1VarT.b;
        q23Var6.a = f13;
        float f14 = q23Var4.a;
        float f15 = q23Var5.a;
        q23Var6.b = f10 + (f8 * f14 * f14) + (f9 * f15 * f15);
        sc1VarT.b(this.B);
        float f16 = f8 + f9;
        this.C = f16;
        if (f16 > 0.0f) {
            this.C = 1.0f / f16;
        }
        aw2 aw2Var = yo2Var.a;
        boolean z = aw2Var.f;
        q23 q23Var7 = this.n;
        if (z) {
            q23Var7.j(aw2Var.c);
            this.o *= yo2Var.a.c;
            q23 q23VarH2 = this.k.h();
            q23VarH2.n(this.n);
            q23VarH.n(q23VarH2).j(f6);
            q23Var.p(q23VarH);
            float fD2 = f3 - (f8 * (q23.d(this.t, q23VarH2) + this.o));
            q23VarH.n(q23VarH2).j(f7);
            q23Var2.b(q23VarH);
            fD = f5 + (f9 * (q23.d(this.u, q23VarH2) + this.o));
            this.k.r(1);
            f = fD2;
        } else {
            q23Var7.o();
            this.o = 0.0f;
            f = f3;
            fD = f5;
        }
        t23[] t23VarArr2 = yo2Var.c;
        t23 t23Var3 = t23VarArr2[this.r];
        float f17 = t23Var3.b;
        t23Var3.b = f;
        t23VarArr2[this.s].b = fD;
        this.k.a(2);
        this.k.r(1);
        this.k.g(1);
    }

    @Override // defpackage.r21
    public boolean h(yo2 yo2Var) {
        return true;
    }

    @Override // defpackage.r21
    public void i(yo2 yo2Var) {
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[this.r];
        q23 q23Var = t23Var.a;
        float f = t23Var.b;
        t23 t23Var2 = t23VarArr[this.s];
        q23 q23Var2 = t23Var2.a;
        float f2 = t23Var2.b;
        float f3 = this.x;
        float f4 = this.y;
        float f5 = this.z;
        float f6 = this.A;
        float f7 = yo2Var.a.a;
        float f8 = (-this.C) * (f2 - f);
        float f9 = this.o;
        float f10 = this.q * f7;
        float fC = fd1.c(f8 + f9, -f10, f10);
        this.o = fC;
        float f11 = fC - f9;
        float f12 = f - (f5 * f11);
        float f13 = f2 + (f11 * f6);
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        q23.e(f12, this.t, q23VarH2);
        q23.e(f13, this.u, q23VarH);
        q23VarH.b(q23Var2).p(q23Var).p(q23VarH2);
        q23 q23VarH3 = this.k.h();
        sc1.c(this.B, q23VarH, q23VarH3);
        q23VarH3.k();
        q23 q23VarH4 = this.k.h();
        q23VarH4.n(this.n);
        this.n.b(q23VarH3);
        float f14 = f7 * this.p;
        if (this.n.i() > f14 * f14) {
            this.n.l();
            this.n.j(f14);
        }
        q23VarH3.n(this.n).p(q23VarH4);
        q23VarH2.n(q23VarH3).j(f3);
        q23Var.p(q23VarH2);
        float fD = f12 - (f5 * q23.d(this.t, q23VarH3));
        q23VarH2.n(q23VarH3).j(f4);
        q23Var2.b(q23VarH2);
        float fD2 = f13 + (f6 * q23.d(this.u, q23VarH3));
        t23[] t23VarArr2 = yo2Var.c;
        t23 t23Var3 = t23VarArr2[this.r];
        float f15 = t23Var3.b;
        t23Var3.b = fD;
        t23VarArr2[this.s].b = fD2;
        this.k.r(4);
    }
}
