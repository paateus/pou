package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class sj0 extends ez2 {
    public pj0 K;
    public int L;
    public ez2 M;
    public ez2 N;
    public qj0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;

    public sj0(pj0 pj0Var, int i) {
        super(pj0Var.c[i]);
        o();
        this.K = pj0Var;
        this.L = i;
    }

    public final void I() {
        Bitmap bitmap;
        int i = this.L;
        if (i == 3 || i == 4) {
            bitmap = this.K.m;
        } else {
            pj0 pj0Var = this.K;
            bitmap = i == 5 ? pj0Var.l : pj0Var.n;
        }
        ez2 ez2Var = new ez2(bitmap);
        this.M = ez2Var;
        ez2Var.s(this.g, this.h);
    }

    public Bitmap J() {
        return this.K.d[this.L];
    }

    public boolean K() {
        return this.P || this.Q || this.R;
    }

    public void L() {
        this.M = null;
    }

    public void M() {
        this.R = true;
        ez2 ez2Var = new ez2(this.K.o);
        this.M = ez2Var;
        ez2Var.s(this.g, this.h);
    }

    public void N(boolean z) {
        this.a0 = z;
        if (!z) {
            this.N = null;
            return;
        }
        ez2 ez2Var = new ez2(this.K.s);
        this.N = ez2Var;
        ez2Var.s(i(), j());
    }

    public void O() {
        this.P = true;
        I();
    }

    public void P() {
        this.U = true;
        q(this.K.c[6]);
    }

    public void Q() {
        this.Q = true;
        I();
        this.M.y = 90.0f;
    }

    @Override // defpackage.ez2
    public void h(Canvas canvas) {
        super.h(canvas);
        if (this.a0) {
            this.N.f(canvas);
        }
        ez2 ez2Var = this.M;
        if (ez2Var != null) {
            ez2Var.f(canvas);
        }
    }
}
