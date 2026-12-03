package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class e73 extends r21 {
    public final q23 A;
    public float B;
    public float C;
    public float D;
    public float E;
    public final q23 F;
    public final q23 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public final q23 Q;
    public final q23 R;
    public final q23 S;
    public float l;
    public float m;
    public final q23 n;
    public final q23 o;
    public final q23 p;
    public final q23 q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public boolean w;
    public int x;
    public int y;
    public final q23 z;

    public e73(vx0 vx0Var, f73 f73Var) {
        super(vx0Var, f73Var);
        q23 q23Var = new q23();
        this.n = q23Var;
        q23 q23Var2 = new q23();
        this.o = q23Var2;
        q23 q23Var3 = new q23();
        this.p = q23Var3;
        q23 q23Var4 = new q23();
        this.q = q23Var4;
        this.z = new q23();
        this.A = new q23();
        this.F = new q23();
        this.G = new q23();
        this.Q = new q23();
        this.R = new q23();
        this.S = new q23();
        q23Var.n(f73Var.f);
        q23Var2.n(f73Var.g);
        q23Var3.n(f73Var.h);
        q23.e(1.0f, q23Var3, q23Var4);
        this.M = 0.0f;
        this.s = 0.0f;
        this.u = f73Var.j;
        this.v = f73Var.k;
        this.w = f73Var.i;
        this.l = f73Var.l;
        this.m = f73Var.m;
    }

    @Override // defpackage.r21
    public void g(yo2 yo2Var) {
        km kmVar = this.f;
        this.x = kmVar.c;
        this.y = this.g.c;
        this.z.n(kmVar.e.a);
        this.A.n(this.g.e.a);
        km kmVar2 = this.f;
        float f = kmVar2.r;
        this.B = f;
        km kmVar3 = this.g;
        float f2 = kmVar3.r;
        this.C = f2;
        float f3 = kmVar2.t;
        this.D = f3;
        float f4 = kmVar3.t;
        this.E = f4;
        kt1[] kt1VarArr = yo2Var.b;
        int i = this.x;
        kt1 kt1Var = kt1VarArr[i];
        q23 q23Var = kt1Var.a;
        float f5 = kt1Var.b;
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[i];
        q23 q23Var2 = t23Var.a;
        float f6 = t23Var.b;
        int i2 = this.y;
        kt1 kt1Var2 = kt1VarArr[i2];
        q23 q23Var3 = kt1Var2.a;
        float f7 = kt1Var2.b;
        t23 t23Var2 = t23VarArr[i2];
        q23 q23Var4 = t23Var2.a;
        float f8 = t23Var2.b;
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        q23 q23VarH = this.k.h();
        p42VarE.h(f5);
        p42VarE2.h(f7);
        p42.d(p42VarE, q23VarH.n(this.n).p(this.z), this.Q);
        p42.d(p42VarE2, q23VarH.n(this.o).p(this.A), this.R);
        this.S.n(q23Var3).b(this.R).p(q23Var).p(this.Q);
        p42.c(p42VarE, this.q, this.G);
        this.J = q23.d(q23VarH.n(this.S).b(this.Q), this.G);
        float fD = q23.d(this.R, this.G);
        this.K = fD;
        float f9 = f + f2;
        float f10 = this.J;
        float f11 = (f3 * f10 * f10) + f9 + (f4 * fD * fD);
        this.L = f11;
        if (f11 > 0.0f) {
            this.L = 1.0f / f11;
        }
        this.N = 0.0f;
        this.O = 0.0f;
        this.P = 0.0f;
        if (this.l > 0.0f) {
            p42.c(p42VarE, this.p, this.F);
            this.H = q23.d(q23VarH.n(this.S).b(this.Q), this.F);
            float fD2 = q23.d(this.R, this.F);
            this.I = fD2;
            float f12 = this.H;
            float f13 = f9 + (f3 * f12 * f12) + (f4 * fD2 * fD2);
            if (f13 > 0.0f) {
                this.N = 1.0f / f13;
                float fG = q23.g(this.S, this.F);
                float f14 = this.l * 6.2831855f;
                float f15 = this.N;
                float f16 = 2.0f * f15 * this.m * f14;
                float f17 = f15 * f14 * f14;
                float f18 = yo2Var.a.a;
                float f19 = (f16 + (f18 * f17)) * f18;
                this.P = f19;
                if (f19 > 0.0f) {
                    this.P = 1.0f / f19;
                }
                float f20 = fG * f18 * f17;
                float f21 = this.P;
                this.O = f20 * f21;
                float f22 = f13 + f21;
                this.N = f22;
                if (f22 > 0.0f) {
                    this.N = 1.0f / f22;
                }
            }
        } else {
            this.t = 0.0f;
        }
        if (this.w) {
            float f23 = f3 + f4;
            this.M = f23;
            if (f23 > 0.0f) {
                this.M = 1.0f / f23;
            }
        } else {
            this.M = 0.0f;
            this.s = 0.0f;
        }
        if (yo2Var.a.f) {
            q23 q23VarH2 = this.k.h();
            float f24 = this.r;
            float f25 = yo2Var.a.c;
            float f26 = f24 * f25;
            this.r = f26;
            float f27 = this.t * f25;
            this.t = f27;
            float f28 = this.s * f25;
            this.s = f28;
            q23 q23Var5 = this.G;
            float f29 = q23Var5.a * f26;
            q23 q23Var6 = this.F;
            float f30 = f29 + (q23Var6.a * f27);
            q23VarH2.a = f30;
            float f31 = (q23Var5.b * f26) + (q23Var6.b * f27);
            q23VarH2.b = f31;
            float f32 = (this.J * f26) + (this.H * f27) + f28;
            float f33 = (f26 * this.K) + (f27 * this.I) + f28;
            float f34 = q23Var2.a;
            float f35 = this.B;
            q23Var2.a = f34 - (f30 * f35);
            q23Var2.b -= f35 * f31;
            f6 -= this.D * f32;
            float f36 = q23Var4.a;
            float f37 = this.C;
            q23Var4.a = f36 + (q23VarH2.a * f37);
            q23Var4.b += f37 * q23VarH2.b;
            f8 += this.E * f33;
            this.k.r(1);
        } else {
            this.r = 0.0f;
            this.t = 0.0f;
            this.s = 0.0f;
        }
        this.k.a(2);
        this.k.r(1);
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.x].b = f6;
        t23VarArr2[this.y].b = f8;
    }

    @Override // defpackage.r21
    public boolean h(yo2 yo2Var) {
        kt1[] kt1VarArr = yo2Var.b;
        kt1 kt1Var = kt1VarArr[this.x];
        q23 q23Var = kt1Var.a;
        float f = kt1Var.b;
        kt1 kt1Var2 = kt1VarArr[this.y];
        q23 q23Var2 = kt1Var2.a;
        float f2 = kt1Var2.b;
        p42 p42VarE = this.k.e();
        p42 p42VarE2 = this.k.e();
        q23 q23VarH = this.k.h();
        p42VarE.h(f);
        p42VarE2.h(f2);
        p42.c(p42VarE, q23VarH.n(this.n).p(this.z), this.Q);
        p42.c(p42VarE2, q23VarH.n(this.o).p(this.A), this.R);
        this.S.n(q23Var2).p(q23Var).b(this.R).p(this.Q);
        q23 q23VarH2 = this.k.h();
        p42.c(p42VarE, this.q, q23VarH2);
        float fD = q23.d(q23VarH.n(this.S).b(this.Q), q23VarH2);
        float fD2 = q23.d(this.R, q23VarH2);
        float fG = q23.g(this.S, q23VarH2);
        float f3 = this.B + this.C;
        float f4 = this.D;
        float f5 = this.J;
        float f6 = f3 + (f4 * f5 * f5);
        float f7 = this.E;
        float f8 = this.K;
        float f9 = f6 + (f7 * f8 * f8);
        float f10 = f9 != 0.0f ? (-fG) / f9 : 0.0f;
        q23 q23VarH3 = this.k.h();
        float f11 = q23VarH2.a * f10;
        q23VarH3.a = f11;
        float f12 = q23VarH2.b * f10;
        q23VarH3.b = f12;
        float f13 = fD * f10;
        float f14 = f10 * fD2;
        float f15 = q23Var.a;
        float f16 = this.B;
        q23Var.a = f15 - (f11 * f16);
        q23Var.b -= f16 * f12;
        float f17 = f - (this.D * f13);
        float f18 = q23Var2.a;
        float f19 = this.C;
        q23Var2.a = f18 + (q23VarH3.a * f19);
        q23Var2.b += f19 * q23VarH3.b;
        float f20 = f2 + (this.E * f14);
        this.k.r(3);
        this.k.a(2);
        kt1[] kt1VarArr2 = yo2Var.b;
        kt1VarArr2[this.x].b = f17;
        kt1VarArr2[this.y].b = f20;
        return fd1.a(fG) <= 0.005f;
    }

    @Override // defpackage.r21
    public void i(yo2 yo2Var) {
        float f = this.B;
        float f2 = this.C;
        float f3 = this.D;
        float f4 = this.E;
        t23[] t23VarArr = yo2Var.c;
        t23 t23Var = t23VarArr[this.x];
        q23 q23Var = t23Var.a;
        float f5 = t23Var.b;
        t23 t23Var2 = t23VarArr[this.y];
        q23 q23Var2 = t23Var2.a;
        float f6 = t23Var2.b;
        q23 q23VarH = this.k.h();
        q23 q23VarH2 = this.k.h();
        float fG = q23.g(this.F, q23VarH.n(q23Var2).p(q23Var));
        float f7 = this.I;
        float f8 = this.H;
        float f9 = -this.N;
        float f10 = ((fG + (f7 * f6)) - (f8 * f5)) + this.O;
        float f11 = this.P;
        float f12 = this.t;
        float f13 = f9 * (f10 + (f11 * f12));
        this.t = f12 + f13;
        q23 q23Var3 = this.F;
        float f14 = q23Var3.a * f13;
        q23VarH2.a = f14;
        float f15 = q23Var3.b * f13;
        q23VarH2.b = f15;
        q23Var.a -= f14 * f;
        q23Var.b -= f15 * f;
        float f16 = f5 - ((f8 * f13) * f3);
        q23Var2.a += q23VarH2.a * f2;
        q23Var2.b += q23VarH2.b * f2;
        float f17 = f6 + (f13 * f7 * f4);
        float f18 = (-this.M) * ((f17 - f16) - this.v);
        float f19 = this.s;
        float f20 = yo2Var.a.a * this.u;
        float fC = fd1.c(f18 + f19, -f20, f20);
        this.s = fC;
        float f21 = fC - f19;
        float f22 = f16 - (f3 * f21);
        float f23 = f17 + (f21 * f4);
        float fG2 = q23.g(this.G, q23VarH.n(q23Var2).p(q23Var));
        float f24 = this.K;
        float f25 = this.J;
        float f26 = (-this.L) * ((fG2 + (f24 * f23)) - (f25 * f22));
        this.r += f26;
        q23 q23Var4 = this.G;
        float f27 = q23Var4.a * f26;
        q23VarH2.a = f27;
        float f28 = q23Var4.b * f26;
        q23VarH2.b = f28;
        q23Var.a -= f27 * f;
        q23Var.b -= f28 * f;
        q23Var2.a += q23VarH2.a * f2;
        q23Var2.b += f2 * q23VarH2.b;
        this.k.r(2);
        t23[] t23VarArr2 = yo2Var.c;
        t23VarArr2[this.x].b = f22 - (f3 * (f25 * f26));
        t23VarArr2[this.y].b = f23 + (f4 * f26 * f24);
    }

    public void j(boolean z) {
        this.f.t(true);
        this.g.t(true);
        this.w = z;
    }

    public float k() {
        return this.f.g - this.g.g;
    }

    public void l(float f) {
        this.f.t(true);
        this.g.t(true);
        this.v = f;
    }
}
