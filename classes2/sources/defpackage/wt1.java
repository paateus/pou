package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class wt1 extends jf0 {
    public zp2 y;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ wt1 d;

        public a(wt1 wt1Var, float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = wt1Var;
        }

        @Override // defpackage.bm
        public void a(Canvas canvas) {
            canvas.translate(this.a / 2.0f, (this.b / 2.0f) + (ut1.k() * this.d.a * this.c));
            float f = this.c;
            canvas.scale(f, f);
            this.d.h.d(canvas);
            this.d.i.d(canvas);
        }
    }

    public wt1(zp2 zp2Var) {
        super(1.0f);
        this.y = zp2Var;
        m(zp2Var.O.d);
        p(zp2Var.P.d);
        q(zp2Var.Q.d);
        o(zp2Var.R.d);
        n(zp2Var.S.d);
        s(zp2Var.r0.d);
        if (zp2Var.z || zp2Var.q) {
            F();
        } else {
            E();
        }
        if (zp2Var.m) {
            C();
        } else {
            D();
        }
        if (zp2Var.y) {
            b();
        } else {
            i();
        }
        k();
    }

    public Bitmap B(float f) {
        float fI = ut1.i() * 4 * this.a * f;
        float fJ = ut1.j() * 2 * this.a * f;
        return n23.j((int) Math.ceil(fI), (int) Math.ceil(fJ), new a(this, fI, fJ, f));
    }

    public void C() {
        jd0 jd0Var = this.h;
        this.i.F = true;
        jd0Var.F = true;
    }

    public void D() {
        jd0 jd0Var = this.h;
        this.i.F = false;
        jd0Var.F = false;
    }

    public void E() {
        jd0 jd0Var = this.h;
        jd0 jd0Var2 = this.i;
        jd0Var2.G = false;
        jd0Var.G = false;
        jd0Var2.I = 3;
        jd0Var.I = 3;
        this.o = 0.3d;
        if (this.y.y) {
            return;
        }
        jd0Var.g();
        this.i.g();
    }

    public void F() {
        jd0 jd0Var = this.h;
        jd0 jd0Var2 = this.i;
        jd0Var2.G = true;
        jd0Var.G = true;
        jd0Var2.I = 6;
        jd0Var.I = 6;
        this.o = 0.6d;
        if (this.y.y) {
            return;
        }
        jd0Var.g();
        this.i.g();
    }

    public void G(double d) {
        if (!this.y.y) {
            t(d);
        }
        if (this.y.m) {
            u(d);
        }
        this.h.j();
        this.i.j();
    }

    @Override // defpackage.jf0
    public void q(mf0 mf0Var) {
        super.q(mf0Var);
        if (this.y.y) {
            return;
        }
        i();
        k();
    }
}
