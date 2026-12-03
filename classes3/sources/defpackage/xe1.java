package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class xe1 extends r21 {
    public final q23 l;
    public final q23 m;
    public float n;
    public float o;
    public float p;
    public final q23 q;
    public float r;
    public float s;
    public int t;
    public final q23 u;
    public final q23 v;
    public float w;
    public float x;
    public final sc1 y;
    public final q23 z;

    public xe1(vx0 vx0Var, ye1 ye1Var) {
        super(vx0Var, ye1Var);
        this.l = new q23();
        this.m = new q23();
        this.q = new q23();
        this.u = new q23();
        this.v = new q23();
        this.y = new sc1();
        this.z = new q23();
        throw null;
    }

    @Override // defpackage.r21
    public void g(yo2 yo2Var) {
        km kmVar = this.g;
        this.t = kmVar.c;
        this.v.n(kmVar.e.a);
        km kmVar2 = this.g;
        this.w = kmVar2.r;
        this.x = kmVar2.t;
        kt1[] kt1VarArr = yo2Var.b;
        int i = this.t;
        kt1 kt1Var = kt1VarArr[i];
        q23 q23Var = kt1Var.a;
        float f = kt1Var.b;
        t23 t23Var = yo2Var.c[i];
        q23 q23Var2 = t23Var.a;
        float f2 = t23Var.b;
        p42 p42VarE = this.k.e();
        p42VarE.h(f);
        float fI = this.g.i();
        float f3 = this.n * 6.2831855f;
        float f4 = 2.0f * fI * this.o * f3;
        float f5 = fI * f3 * f3;
        float f6 = yo2Var.a.a;
        float f7 = f5 * f6;
        float f8 = f6 * (f4 + f7);
        this.s = f8;
        if (f8 != 0.0f) {
            this.s = 1.0f / f8;
        }
        this.p = f7 * this.s;
        p42.d(p42VarE, this.k.h().n(this.l).p(this.v), this.u);
        sc1 sc1VarT = this.k.t();
        q23 q23Var3 = sc1VarT.a;
        float f9 = this.w;
        float f10 = this.x;
        q23 q23Var4 = this.u;
        float f11 = q23Var4.b;
        float f12 = this.s;
        q23Var3.a = (f10 * f11 * f11) + f9 + f12;
        float f13 = (-f10) * q23Var4.a * f11;
        q23Var3.b = f13;
        q23 q23Var5 = sc1VarT.b;
        q23Var5.a = f13;
        float f14 = q23Var4.a;
        q23Var5.b = f9 + (f10 * f14 * f14) + f12;
        sc1VarT.b(this.y);
        this.z.n(q23Var).b(this.u).p(this.m);
        this.z.j(this.p);
        float fD = f2 * 0.98f;
        aw2 aw2Var = yo2Var.a;
        boolean z = aw2Var.f;
        q23 q23Var6 = this.q;
        if (z) {
            q23Var6.j(aw2Var.c);
            float f15 = q23Var2.a;
            float f16 = this.w;
            q23 q23Var7 = this.q;
            q23Var2.a = f15 + (q23Var7.a * f16);
            q23Var2.b += f16 * q23Var7.b;
            fD += this.x * q23.d(this.u, q23Var7);
        } else {
            q23Var6.o();
        }
        yo2Var.c[this.t].b = fD;
        this.k.r(1);
        this.k.g(1);
        this.k.a(1);
    }

    @Override // defpackage.r21
    public boolean h(yo2 yo2Var) {
        return true;
    }

    @Override // defpackage.r21
    public void i(yo2 yo2Var) {
        t23 t23Var = yo2Var.c[this.t];
        q23 q23Var = t23Var.a;
        float f = t23Var.b;
        q23 q23VarH = this.k.h();
        q23.e(f, this.u, q23VarH);
        q23VarH.b(q23Var);
        q23 q23VarH2 = this.k.h();
        q23 q23VarH3 = this.k.h();
        q23VarH3.n(this.q).j(this.s).b(this.z).b(q23VarH).k();
        sc1.c(this.y, q23VarH3, q23VarH2);
        q23VarH3.n(this.q);
        this.q.b(q23VarH2);
        float f2 = yo2Var.a.a * this.r;
        if (this.q.i() > f2 * f2) {
            q23 q23Var2 = this.q;
            q23Var2.j(f2 / q23Var2.h());
        }
        q23VarH2.n(this.q).p(q23VarH3);
        float f3 = q23Var.a;
        float f4 = this.w;
        q23Var.a = f3 + (q23VarH2.a * f4);
        q23Var.b += f4 * q23VarH2.b;
        yo2Var.c[this.t].b = f + (this.x * q23.d(this.u, q23VarH2));
        this.k.r(3);
    }
}
