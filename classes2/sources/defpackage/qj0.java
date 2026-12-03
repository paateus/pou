package defpackage;

import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class qj0 extends ez2 {
    public pj0 K;
    public ez2 L;
    public ez2 M;
    public ez2 N;
    public int O;
    public int P;
    public c62 Q;
    public sj0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;

    public qj0(pj0 pj0Var, int i, int i2) {
        super(null);
        this.K = pj0Var;
        this.O = i;
        this.P = i2;
        this.Q = new c62();
    }

    public boolean I() {
        if (this.S || this.W) {
            return false;
        }
        sj0 sj0Var = this.R;
        if (sj0Var == null || sj0Var.U || sj0Var.V) {
            return sj0Var == null && this.Q.d() < 6;
        }
        return true;
    }

    public boolean J() {
        if (this.S) {
            return false;
        }
        if (this.W || this.V) {
            return true;
        }
        sj0 sj0Var = this.R;
        return (sj0Var.U || sj0Var.V || sj0Var.T) ? false : true;
    }

    public boolean K() {
        return (this.S || this.W || this.V) ? false : true;
    }

    public void L(Canvas canvas) {
        if (this.V) {
            this.M.f(canvas);
        }
        if (this.W) {
            this.N.f(canvas);
        }
    }

    public void M() {
        this.U = false;
        this.T = false;
        this.L = null;
    }

    public void N() {
        this.W = false;
        this.V = false;
        this.U = false;
        this.T = false;
        this.S = false;
        q(null);
        this.L = null;
        this.M = null;
        this.N = null;
        this.R = null;
    }

    public void O(sj0 sj0Var) {
        this.R = sj0Var;
        if (sj0Var != null) {
            sj0Var.O = this;
        }
    }

    public void P(boolean z) {
        this.W = z;
        if (!z) {
            this.N = null;
            return;
        }
        ez2 ez2Var = new ez2(this.K.j);
        this.N = ez2Var;
        float f = this.k;
        float f2 = this.K.a;
        ez2Var.s(f + f2, this.l + f2);
    }

    public void Q(boolean z) {
        this.V = z;
        if (!z) {
            this.M = null;
            return;
        }
        ez2 ez2Var = new ez2(this.K.h);
        this.M = ez2Var;
        float f = this.k;
        float f2 = this.K.a;
        ez2Var.s(f + f2, this.l + f2);
    }

    public void R(boolean z) {
        q(z ? this.K.e : null);
    }

    public void S(boolean z) {
        this.T = z;
        this.U = !z;
        if (this.L == null) {
            this.L = new ez2(null);
        }
        ez2 ez2Var = this.L;
        pj0 pj0Var = this.K;
        ez2Var.q(z ? pj0Var.f : pj0Var.g);
        ez2 ez2Var2 = this.L;
        float f = this.K.a;
        ez2Var2.s(f, f);
    }

    @Override // defpackage.ez2
    public void h(Canvas canvas) {
        super.h(canvas);
        ez2 ez2Var = this.L;
        if (ez2Var != null) {
            ez2Var.f(canvas);
        }
    }
}
