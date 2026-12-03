package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class kl0 extends vt1 {
    public Paint r;
    public Paint s;
    public RectF t;
    public ez2 u;
    public ez2 v;
    public ez2 w;
    public ez2 x;
    public ez2 y;

    public kl0(App app, ut1 ut1Var, zp2 zp2Var) {
        super(app, ut1Var, zp2Var);
        super.i(-7752069);
        app.getAssets();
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
        Bitmap bitmapT = n23.t("outfits/frankenpou/ear.png");
        ez2 ez2Var = new ez2(bitmapT);
        this.v = ez2Var;
        float f2 = this.d;
        ez2Var.x(70.0f * f2, f2 * (-120.0f));
        this.v.o();
        ez2 ez2Var2 = new ez2(bitmapT);
        this.u = ez2Var2;
        ez2Var2.z(-1.0f, 1.0f);
        ez2 ez2Var3 = this.u;
        ez2 ez2Var4 = this.v;
        ez2Var3.x((-ez2Var4.k) - ez2Var3.e, ez2Var4.l);
        this.u.o();
        ez2 ez2Var5 = new ez2(n23.t("outfits/frankenpou/otab1.png"));
        this.w = ez2Var5;
        float f3 = this.d;
        ez2Var5.x(f3 * 60.0f, f3 * 60.0f);
        ez2 ez2Var6 = new ez2(n23.t("outfits/frankenpou/otab3.png"));
        this.x = ez2Var6;
        float f4 = this.d;
        ez2Var6.x((-110.0f) * f4, f4 * 20.0f);
        ez2 ez2Var7 = new ez2(n23.t("outfits/frankenpou/otab2.png"));
        this.y = ez2Var7;
        float f5 = this.d;
        ez2Var7.x((-30.0f) * f5, f5 * (-135.0f));
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.4f, ut1Var.b0 * 0.3f);
        this.u.f(canvas);
        this.v.f(canvas);
        canvas.restore();
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.drawPath(this.e, this.m);
        this.w.f(canvas);
        this.x.f(canvas);
        this.y.f(canvas);
        canvas.save();
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0, ut1Var2.b0);
        canvas.drawOval(this.t, this.r);
        canvas.drawOval(this.t, this.s);
        canvas.restore();
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
