package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class m70 extends r21 {
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float l;
    public float m;
    public float n;
    public final q23 o;
    public final q23 p;
    public float q;
    public float r;
    public float s;
    public int t;
    public int u;
    public final q23 v;
    public final q23 w;
    public final q23 x;
    public final q23 y;
    public final q23 z;

    public m70(vx0 vx0Var, n70 n70Var) {
        super(vx0Var, n70Var);
        this.v = new q23();
        this.w = new q23();
        this.x = new q23();
        this.y = new q23();
        this.z = new q23();
        this.o = n70Var.f.clone();
        this.p = n70Var.g.clone();
        this.s = n70Var.h;
        this.r = 0.0f;
        this.l = n70Var.i;
        this.m = n70Var.j;
        this.q = 0.0f;
        this.n = 0.0f;
    }

    @Override // defpackage.r21
    public void g(yo2 yo2Var) {
        km kmVar = this.f;
        this.t = kmVar.c;
        this.u = this.g.c;
        this.y.n(kmVar.e.a);
        this.z.n(this.g.e.a);
        km kmVar2 = this.f;
        this.A = kmVar2.r;
        km kmVar3 = this.g;
        this.B = kmVar3.r;
        this.C = kmVar2.t;
        this.D = kmVar3.t;
        kt1[] kt1VarArr = yo2Var.b;
        int i = this.t;
        kt1 kt1Var = kt1VarArr[i];
        q23 q23Var = kt1Var.a;
        float f = kt1Var.b;
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[i];
        q23 q23Var2 = t23Var.a;
        float fD = t23Var.b;
        int i2 = this.u;
        kt1 kt1Var2 = kt1VarArr[i2];
        q23 q23Var3 = kt1Var2.a;
        float f2 = kt1Var2.b;
        t23 t23Var2 = t23VarArr[i2];
        q23 q23Var4 = t23Var2.a;
        float fD2 = t23Var2.b;
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        p42VarE.h(f);
        p42VarE2.h(f2);
        p42.d(p42VarE, this.v.n(this.o).p(this.y), this.w);
        p42.d(p42VarE2, this.v.n(this.p).p(this.z), this.x);
        this.v.n(q23Var3).b(this.x).p(q23Var).p(this.w);
        this.k.a(2);
        float fH = this.v.h();
        q23 q23Var5 = this.v;
        if (fH > 0.005f) {
            float f3 = 1.0f / fH;
            q23Var5.a *= f3;
            q23Var5.b *= f3;
        } else {
            q23Var5.m(0.0f, 0.0f);
        }
        float fD3 = q23.d(this.w, this.v);
        float fD4 = q23.d(this.x, this.v);
        float f4 = this.A + (this.C * fD3 * fD3) + this.B + (this.D * fD4 * fD4);
        float f5 = f4 != 0.0f ? 1.0f / f4 : 0.0f;
        this.E = f5;
        float f6 = this.l;
        if (f6 > 0.0f) {
            float f7 = fH - this.s;
            float f8 = f6 * 6.2831855f;
            float f9 = 2.0f * f5 * this.m * f8;
            float f10 = f5 * f8 * f8;
            float f11 = yo2Var.a.a;
            float f12 = (f9 + (f11 * f10)) * f11;
            this.q = f12;
            float f13 = f12 != 0.0f ? 1.0f / f12 : 0.0f;
            this.q = f13;
            this.n = f7 * f11 * f10 * f13;
            float f14 = f4 + f13;
            this.E = f14 != 0.0f ? 1.0f / f14 : 0.0f;
        } else {
            this.q = 0.0f;
            this.n = 0.0f;
        }
        aw2 aw2Var = yo2Var.a;
        if (aw2Var.f) {
            this.r *= aw2Var.c;
            q23 q23VarH = this.k.h();
            q23VarH.n(this.v).j(this.r);
            float f15 = q23Var2.a;
            float f16 = this.A;
            q23Var2.a = f15 - (q23VarH.a * f16);
            q23Var2.b -= f16 * q23VarH.b;
            fD -= this.C * q23.d(this.w, q23VarH);
            float f17 = q23Var4.a;
            float f18 = this.B;
            q23Var4.a = f17 + (q23VarH.a * f18);
            q23Var4.b += f18 * q23VarH.b;
            fD2 += this.D * q23.d(this.x, q23VarH);
            this.k.r(1);
        } else {
            this.r = 0.0f;
        }
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.t].b = fD;
        t23VarArr2[this.u].b = fD2;
    }

    @Override // defpackage.r21
    public boolean h(yo2 yo2Var) {
        if (this.l > 0.0f) {
            return true;
        }
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        q23 q23VarH3 = this.k.h();
        kt1[] kt1VarArr = yo2Var.b;
        kt1 kt1Var = kt1VarArr[this.t];
        q23 q23Var = kt1Var.a;
        float f = kt1Var.b;
        kt1 kt1Var2 = kt1VarArr[this.u];
        q23 q23Var2 = kt1Var2.a;
        float f2 = kt1Var2.b;
        p42VarE.h(f);
        p42VarE2.h(f2);
        p42.d(p42VarE, q23VarH3.n(this.o).p(this.y), q23VarH);
        p42.d(p42VarE2, q23VarH3.n(this.p).p(this.z), q23VarH2);
        q23VarH3.n(q23Var2).b(q23VarH2).p(q23Var).p(q23VarH);
        float fC = fd1.c(q23VarH3.l() - this.s, -0.2f, 0.2f);
        float f3 = (-this.E) * fC;
        float f4 = q23VarH3.a * f3;
        float f5 = f3 * q23VarH3.b;
        float f6 = q23Var.a;
        float f7 = this.A;
        q23Var.a = f6 - (f7 * f4);
        q23Var.b -= f7 * f5;
        float f8 = f - (this.C * ((q23VarH.a * f5) - (q23VarH.b * f4)));
        float f9 = q23Var2.a;
        float f10 = this.B;
        q23Var2.a = f9 + (f10 * f4);
        q23Var2.b += f10 * f5;
        float f11 = f2 + (this.D * ((q23VarH2.a * f5) - (q23VarH2.b * f4)));
        kt1[] kt1VarArr2 = yo2Var.b;
        kt1VarArr2[this.t].b = f8;
        kt1VarArr2[this.u].b = f11;
        this.k.r(3);
        this.k.a(2);
        return fd1.a(fC) < 0.005f;
    }

    @Override // defpackage.r21
    public void i(yo2 yo2Var) {
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[this.t];
        q23 q23Var = t23Var.a;
        float f = t23Var.b;
        t23 t23Var2 = t23VarArr[this.u];
        q23 q23Var2 = t23Var2.a;
        float f2 = t23Var2.b;
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        q23.e(f, this.w, q23VarH);
        q23VarH.b(q23Var);
        q23.e(f2, this.x, q23VarH2);
        q23VarH2.b(q23Var2);
        float fG = q23.g(this.v, q23VarH2.p(q23VarH));
        float f3 = -this.E;
        float f4 = fG + this.n;
        float f5 = this.q;
        float f6 = this.r;
        float f7 = f3 * (f4 + (f5 * f6));
        this.r = f6 + f7;
        q23 q23Var3 = this.v;
        float f8 = q23Var3.a * f7;
        float f9 = f7 * q23Var3.b;
        float f10 = q23Var.a;
        float f11 = this.A;
        q23Var.a = f10 - (f11 * f8);
        q23Var.b -= f11 * f9;
        float f12 = this.C;
        q23 q23Var4 = this.w;
        float f13 = f - (f12 * ((q23Var4.a * f9) - (q23Var4.b * f8)));
        float f14 = q23Var2.a;
        float f15 = this.B;
        q23Var2.a = f14 + (f15 * f8);
        q23Var2.b += f15 * f9;
        float f16 = this.D;
        q23 q23Var5 = this.x;
        float f17 = f2 + (f16 * ((q23Var5.a * f9) - (q23Var5.b * f8)));
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.t].b = f13;
        t23VarArr2[this.u].b = f17;
        this.k.r(2);
    }
}
