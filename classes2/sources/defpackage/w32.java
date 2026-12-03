package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class w32 extends vt1 {
    public ez2 A;
    public ez2 B;
    public Paint r;
    public Paint s;
    public RectF t;
    public ez2 u;
    public ez2 v;
    public ez2 w;
    public ez2 x;
    public ez2 y;
    public ez2 z;

    public w32(App app, ut1 ut1Var, zp2 zp2Var, int i, int i2) {
        super(app, ut1Var, zp2Var);
        i = i == 0 ? 20 : i;
        super.i(mw.c(i));
        i2 = i2 == 0 ? i : i2;
        float fI = ut1.i() * 2.3f * this.d;
        float fJ = ut1.j() * 1.1f * this.d;
        float f = (-ut1.k()) * this.d;
        this.t = new RectF(-fI, f - fJ, fI, f + fJ);
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(this.d * 2.0f);
        this.s.setColor(-15658735);
        ez2 ez2VarO = new ez2(n23.b("outfits/robot/body", i, false)).o();
        this.u = ez2VarO;
        float f2 = this.d;
        ez2VarO.s(f2 * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2 * 18.0f);
        Bitmap bitmapB = n23.b("outfits/robot/arm", i2, false);
        ez2 ez2VarO2 = new ez2(bitmapB).o();
        this.w = ez2VarO2;
        float f3 = this.d;
        ez2VarO2.x(115.0f * f3, f3 * (-105.0f));
        ez2 ez2VarO3 = new ez2(bitmapB).o();
        this.v = ez2VarO3;
        ez2VarO3.z(-1.0f, 1.0f);
        ez2 ez2Var = this.v;
        ez2 ez2Var2 = this.w;
        ez2Var.x((-ez2Var2.k) - ez2Var.e, ez2Var2.l);
        ez2 ez2VarO4 = new ez2(n23.b("outfits/robot/line", i2, false)).o();
        this.z = ez2VarO4;
        ez2VarO4.x(-ez2VarO4.g, this.d * (-188.0f));
        Bitmap bitmapB2 = n23.b("outfits/robot/circle", i, false);
        ez2 ez2VarO5 = new ez2(bitmapB2).o();
        this.y = ez2VarO5;
        ez2 ez2Var3 = this.w;
        float f4 = ez2Var3.k;
        float f5 = this.d;
        ez2VarO5.x(f4 + (24.0f * f5), ez2Var3.l + (f5 * 30.0f));
        ez2 ez2VarO6 = new ez2(bitmapB2).o();
        this.x = ez2VarO6;
        ez2 ez2Var4 = this.y;
        ez2VarO6.x((-ez2Var4.k) - ez2Var4.e, ez2Var4.l);
        ez2 ez2VarO7 = new ez2(bitmapB2).o();
        this.A = ez2VarO7;
        ez2VarO7.x(-ez2VarO7.g, this.z.l - (this.d * 18.0f));
        ez2 ez2VarO8 = new ez2(n23.b("outfits/robot/scr", i2, false)).o();
        this.B = ez2VarO8;
        ez2VarO8.s(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.d * 83.0f);
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.save();
        canvas.clipPath(this.e);
        this.u.f(canvas);
        canvas.restore();
        canvas.drawPath(this.e, this.m);
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0, ut1Var.b0);
        canvas.drawOval(this.t, this.r);
        canvas.drawOval(this.t, this.s);
        canvas.restore();
        canvas.save();
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0 * 0.5f, ut1Var2.b0 * 0.5f);
        this.z.f(canvas);
        this.A.f(canvas);
        canvas.restore();
        canvas.save();
        ut1 ut1Var3 = this.b;
        canvas.translate(ut1Var3.a0 * 0.3f, ut1Var3.b0 * 0.3f);
        this.v.f(canvas);
        this.x.f(canvas);
        this.w.f(canvas);
        this.y.f(canvas);
        canvas.restore();
        this.B.f(canvas);
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public float d() {
        float fD = super.d();
        ez2 ez2Var = this.w;
        return Math.max(fD, ez2Var.k + ez2Var.e);
    }

    @Override // defpackage.vt1
    public float e() {
        return Math.min(super.e(), this.v.k);
    }

    @Override // defpackage.vt1
    public float f() {
        return Math.min(super.f(), this.A.l);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
