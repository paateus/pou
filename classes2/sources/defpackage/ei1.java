package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ei1 extends l60 {
    public lj1 j;
    public ut1 k;
    public ez2 l;
    public ez2 m;
    public Paint n;
    public float o;
    public float p;

    public ei1(fn1 fn1Var, lj1 lj1Var, ut1 ut1Var) {
        super(fn1Var, 215.0f, 215.0f);
        this.j = lj1Var;
        this.k = ut1Var;
        this.l = new ez2(null);
        ez2 ez2Var = new ez2(null);
        this.m = ez2Var;
        ez2Var.o();
        Paint paint = new Paint();
        this.n = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.n.setStrokeWidth(((l60) this).e);
        this.n.setColor(-16777216);
        this.o = ((l60) this).h;
        this.p = ((l60) this).i - ((l60) this).e;
    }

    public void a(Canvas canvas) {
        this.l.f(canvas);
        this.m.f(canvas);
        canvas.drawRect(((l60) this).e, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.o, this.p, this.n);
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        zp2 zp2Var = ((l60) this).c;
        if (zp2Var.j < 1.0f) {
            g33 g33Var = ((l60) this).d;
            g33Var.I(new v3(((l60) this).b, zp2Var, g33Var, ((l60) this).a));
            return;
        }
        sj1 sj1Var = zp2Var.b0;
        lj1 lj1Var = this.j;
        sj1Var.d = lj1Var;
        this.k.e0(lj1Var);
        ((l60) this).d.j();
    }

    public void f(Bitmap bitmap, float f) {
        kj1 kj1VarV = this.j.v();
        this.l.q(bitmap);
        this.l.s(((l60) this).h / 2.0f, ((l60) this).i / 2.0f);
        this.m.q(kj1VarV.o(f));
        this.m.x((this.l.i() - this.m.g) + (kj1VarV.s() * ((l60) this).e * f), this.l.j() + (kj1VarV.t() * ((l60) this).e * f));
    }

    public void e(double d) {
    }
}
