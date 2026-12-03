package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ni1 extends l60 {
    public nq2 j;
    public ut1 k;
    public ez2 l;
    public Paint m;
    public float n;
    public float o;

    public ni1(fn1 fn1Var, nq2 nq2Var, ut1 ut1Var) {
        super(fn1Var, 143.0f, 143.0f);
        this.j = nq2Var;
        this.k = ut1Var;
        this.l = new ez2(null);
        Paint paint = new Paint();
        this.m = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.m.setStrokeWidth(((l60) this).e);
        this.m.setColor(-16777216);
        this.n = ((l60) this).h;
        this.o = ((l60) this).i - ((l60) this).e;
    }

    public void a(Canvas canvas) {
        this.l.f(canvas);
        canvas.drawRect(((l60) this).e, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.n, this.o, this.m);
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        zp2 zp2Var = ((l60) this).c;
        if (zp2Var.j < 1.0f) {
            g33 g33Var = ((l60) this).d;
            g33Var.I(new v3(((l60) this).b, zp2Var, g33Var, ((l60) this).a));
            return;
        }
        uq2 uq2Var = zp2Var.a0;
        nq2 nq2Var = this.j;
        uq2Var.d = nq2Var;
        this.k.j0(nq2Var);
        ((l60) this).d.j();
    }

    public void f() {
        this.l.q(this.j.v().q());
        this.l.s(((l60) this).h / 2.0f, ((l60) this).i / 2.0f);
        ez2 ez2Var = this.l;
        float f = ez2Var.e;
        float f2 = ((l60) this).e;
        float f3 = (f2 * 30.0f) + f;
        float f4 = ((l60) this).h;
        if (f3 > f4) {
            float f5 = f4 / (f + (f2 * 30.0f));
            ez2Var.z(f5, f5);
            this.l.o();
            return;
        }
        float f6 = ez2Var.f;
        float f7 = (f2 * 30.0f) + f6;
        float f8 = ((l60) this).i;
        if (f7 > f8) {
            float f9 = f8 / (f6 + (f2 * 30.0f));
            ez2Var.z(f9, f9);
            this.l.o();
        }
    }

    public void e(double d) {
    }
}
