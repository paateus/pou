package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class io2 extends vt1 {
    public Paint r;
    public Paint s;
    public RectF t;
    public ez2 u;
    public ez2 v;
    public ez2 w;
    public ez2 x;
    public ez2 y;
    public ez2 z;

    public io2(App app, ut1 ut1Var, zp2 zp2Var) {
        super(app, ut1Var, zp2Var);
        super.i(-1);
        super.k(-3355444);
        float fI = ut1.i() * 2.3f * this.d;
        float fJ = ut1.j() * 1.1f * this.d;
        float f = (-ut1.k()) * this.d;
        this.t = new RectF(-fI, f - fJ, fI, f + fJ);
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(this.d * 2.0f);
        this.s.setColor(-3355444);
        ez2 ez2Var = new ez2(n23.t("outfits/snowpou/nose.png"));
        this.w = ez2Var;
        float f2 = this.d;
        ez2Var.x((-9.0f) * f2, f2 * (-47.0f));
        this.w.o();
        Bitmap bitmapT = n23.t("outfits/snowpou/hand.png");
        ez2 ez2Var2 = new ez2(bitmapT);
        this.v = ez2Var2;
        float f3 = this.d;
        ez2Var2.x(120.0f * f3, f3 * (-90.0f));
        this.v.o();
        ez2 ez2Var3 = new ez2(bitmapT);
        this.u = ez2Var3;
        ez2Var3.z(-1.0f, 1.0f);
        ez2 ez2Var4 = this.u;
        ez2 ez2Var5 = this.v;
        ez2Var4.x((-ez2Var5.k) - ez2Var4.e, ez2Var5.l);
        this.u.o();
        Bitmap bitmapT2 = n23.t("outfits/snowpou/button.png");
        this.x = new ez2(bitmapT2);
        this.y = new ez2(bitmapT2);
        this.z = new ez2(bitmapT2);
        this.x.s(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.d * 45.0f);
        this.y.s(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.x.l + (this.d * 50.0f));
        this.z.s(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.y.l + (this.d * 50.0f));
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.drawPath(this.e, this.m);
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0, ut1Var.b0);
        canvas.drawOval(this.t, this.r);
        canvas.drawOval(this.t, this.s);
        this.w.f(canvas);
        canvas.restore();
        canvas.save();
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0 * 0.2f, ut1Var2.b0 * 0.2f);
        this.u.f(canvas);
        this.v.f(canvas);
        canvas.restore();
        this.x.f(canvas);
        this.y.f(canvas);
        this.z.f(canvas);
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public float d() {
        float fD = super.d();
        ez2 ez2Var = this.v;
        return Math.max(fD, ez2Var.k + ez2Var.e);
    }

    @Override // defpackage.vt1
    public float e() {
        return Math.min(super.e(), this.u.k);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
