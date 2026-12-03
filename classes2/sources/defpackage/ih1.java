package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ih1 extends l60 {
    public oe0 j;
    public ut1 k;
    public ez2 l;
    public Paint m;
    public float n;
    public float o;

    public ih1(fn1 fn1Var, oe0 oe0Var, ut1 ut1Var) {
        super(fn1Var, 215.0f, 100.0f);
        this.j = oe0Var;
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
        pe0 pe0Var = ((l60) this).c.R;
        oe0 oe0Var = this.j;
        pe0Var.d = oe0Var;
        this.k.V.o(oe0Var);
        ((l60) this).d.j();
    }

    public void f() {
        this.l.q(this.j.v().n());
        this.l.s(((l60) this).h / 2.0f, ((l60) this).i / 2.0f);
        float f = ((l60) this).h;
        ez2 ez2Var = this.l;
        float f2 = f / ez2Var.e;
        if (f2 < 1.0f) {
            ez2Var.z(f2, f2);
            this.l.o();
        }
    }

    public void e(double d) {
    }
}
