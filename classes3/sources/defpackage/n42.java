package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class n42 extends r21 {
    public float A;
    public float B;
    public i91 C;
    public final q23 l;
    public final q23 m;
    public float n;
    public float o;
    public float p;
    public int q;
    public int r;
    public final q23 s;
    public final q23 t;
    public final q23 u;
    public final q23 v;
    public final q23 w;
    public float x;
    public float y;
    public float z;

    public n42(vx0 vx0Var, o42 o42Var) {
        super(vx0Var, o42Var);
        this.l = new q23();
        this.m = new q23();
        this.s = new q23();
        this.t = new q23();
        this.u = new q23();
        this.v = new q23();
        this.w = new q23();
        throw null;
    }

    @Override // defpackage.r21
    public void g(yo2 yo2Var) {
        km kmVar = this.f;
        this.q = kmVar.c;
        this.r = this.g.c;
        this.v.n(kmVar.e.a);
        this.w.n(this.g.e.a);
        km kmVar2 = this.f;
        this.x = kmVar2.r;
        km kmVar3 = this.g;
        this.y = kmVar3.r;
        this.z = kmVar2.t;
        this.A = kmVar3.t;
        kt1[] kt1VarArr = yo2Var.b;
        int i = this.q;
        kt1 kt1Var = kt1VarArr[i];
        q23 q23Var = kt1Var.a;
        float f = kt1Var.b;
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[i];
        q23 q23Var2 = t23Var.a;
        float f2 = t23Var.b;
        int i2 = this.r;
        kt1 kt1Var2 = kt1VarArr[i2];
        q23 q23Var3 = kt1Var2.a;
        float f3 = kt1Var2.b;
        t23 t23Var2 = t23VarArr[i2];
        q23 q23Var4 = t23Var2.a;
        float f4 = t23Var2.b;
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        q23 q23VarH = this.k.h();
        p42VarE.h(f);
        p42VarE2.h(f3);
        p42.d(p42VarE, q23VarH.n(this.l).p(this.v), this.t);
        p42.d(p42VarE2, q23VarH.n(this.m).p(this.w), this.u);
        this.s.n(q23Var3).b(this.u).p(q23Var).p(this.t);
        float fH = this.s.h();
        this.o = fH;
        if (fH - this.n > 0.0f) {
            this.C = i91.AT_UPPER;
        } else {
            this.C = i91.INACTIVE;
        }
        q23 q23Var5 = this.s;
        if (fH <= 0.005f) {
            q23Var5.o();
            this.B = 0.0f;
            this.p = 0.0f;
            return;
        }
        q23Var5.j(1.0f / fH);
        float fD = q23.d(this.t, this.s);
        float fD2 = q23.d(this.u, this.s);
        float f5 = this.x;
        float f6 = this.z;
        float f7 = (f6 * fD * fD) + f5;
        float f8 = this.y;
        float f9 = this.A;
        float f10 = f7 + f8 + (f9 * fD2 * fD2);
        this.B = f10 != 0.0f ? 1.0f / f10 : 0.0f;
        aw2 aw2Var = yo2Var.a;
        if (aw2Var.f) {
            float f11 = this.p * aw2Var.c;
            this.p = f11;
            q23 q23Var6 = this.s;
            float f12 = q23Var6.a * f11;
            float f13 = f11 * q23Var6.b;
            q23Var2.a -= f5 * f12;
            q23Var2.b -= f5 * f13;
            q23 q23Var7 = this.t;
            f2 -= f6 * ((q23Var7.a * f13) - (q23Var7.b * f12));
            q23Var4.a += f8 * f12;
            q23Var4.b += f8 * f13;
            q23 q23Var8 = this.u;
            f4 += f9 * ((q23Var8.a * f13) - (q23Var8.b * f12));
        } else {
            this.p = 0.0f;
        }
        this.k.a(2);
        this.k.r(1);
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.q].b = f2;
        t23VarArr2[this.r].b = f4;
    }

    @Override // defpackage.r21
    public boolean h(yo2 yo2Var) {
        kt1[] kt1VarArr = yo2Var.b;
        kt1 kt1Var = kt1VarArr[this.q];
        q23 q23Var = kt1Var.a;
        float f = kt1Var.b;
        kt1 kt1Var2 = kt1VarArr[this.r];
        q23 q23Var2 = kt1Var2.a;
        float f2 = kt1Var2.b;
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        q23 q23VarH3 = this.k.h();
        q23 q23VarH4 = this.k.h();
        p42VarE.h(f);
        p42VarE2.h(f2);
        p42.d(p42VarE, q23VarH4.n(this.l).p(this.v), q23VarH2);
        p42.d(p42VarE2, q23VarH4.n(this.m).p(this.w), q23VarH3);
        q23VarH.n(q23Var2).b(q23VarH3).p(q23Var).p(q23VarH2);
        float fL = q23VarH.l();
        float fC = (-this.B) * fd1.c(fL - this.n, 0.0f, 0.2f);
        float f3 = q23VarH.a * fC;
        float f4 = fC * q23VarH.b;
        float f5 = q23Var.a;
        float f6 = this.x;
        q23Var.a = f5 - (f6 * f3);
        q23Var.b -= f6 * f4;
        float f7 = f - (this.z * ((q23VarH2.a * f4) - (q23VarH2.b * f3)));
        float f8 = q23Var2.a;
        float f9 = this.y;
        q23Var2.a = f8 + (f9 * f3);
        q23Var2.b += f9 * f4;
        float f10 = f2 + (this.A * ((q23VarH3.a * f4) - (q23VarH3.b * f3)));
        this.k.a(2);
        this.k.r(4);
        kt1[] kt1VarArr2 = yo2Var.b;
        kt1VarArr2[this.q].b = f7;
        kt1VarArr2[this.r].b = f10;
        return fL - this.n < 0.005f;
    }

    @Override // defpackage.r21
    public void i(yo2 yo2Var) {
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[this.q];
        q23 q23Var = t23Var.a;
        float f = t23Var.b;
        t23 t23Var2 = t23VarArr[this.r];
        q23 q23Var2 = t23Var2.a;
        float f2 = t23Var2.b;
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        q23 q23VarH3 = this.k.h();
        q23.e(f, this.t, q23VarH);
        q23VarH.b(q23Var);
        q23.e(f2, this.u, q23VarH2);
        q23VarH2.b(q23Var2);
        float f3 = this.o - this.n;
        float fG = q23.g(this.s, q23VarH3.n(q23VarH2).p(q23VarH));
        if (f3 < 0.0f) {
            fG += yo2Var.a.b * f3;
        }
        float f4 = (-this.B) * fG;
        float f5 = this.p;
        float fK = fd1.k(0.0f, f4 + f5);
        this.p = fK;
        float f6 = fK - f5;
        q23 q23Var3 = this.s;
        float f7 = q23Var3.a * f6;
        float f8 = f6 * q23Var3.b;
        float f9 = q23Var.a;
        float f10 = this.x;
        q23Var.a = f9 - (f10 * f7);
        q23Var.b -= f10 * f8;
        float f11 = this.z;
        q23 q23Var4 = this.t;
        float f12 = f - (f11 * ((q23Var4.a * f8) - (q23Var4.b * f7)));
        float f13 = q23Var2.a;
        float f14 = this.y;
        q23Var2.a = f13 + (f14 * f7);
        q23Var2.b += f14 * f8;
        float f15 = this.A;
        q23 q23Var5 = this.u;
        float f16 = f2 + (f15 * ((q23Var5.a * f8) - (q23Var5.b * f7)));
        this.k.r(3);
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.q].b = f12;
        t23VarArr2[this.r].b = f16;
    }
}
