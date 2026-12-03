package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class g60 extends vt1 {
    public Paint r;
    public Paint s;
    public RectF t;
    public ez2 u;
    public ez2 v;
    public ez2 w;

    public g60(App app, ut1 ut1Var, zp2 zp2Var, int i, int i2) {
        Bitmap bitmapT;
        Bitmap bitmapT2;
        super(app, ut1Var, zp2Var);
        i = i == 0 ? 6 : i;
        i2 = i2 == 0 ? i : i2;
        String strF = mw.f(i2);
        super.i(mw.c(i));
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
        if (i2 == 1 || i2 == 6 || i2 == 18) {
            bitmapT = n23.t("outfits/devil/" + strF + " horn.png");
        } else {
            bitmapT = App.W1("outfits/devil/horns", strF);
            if (bitmapT == null) {
                bitmapT = n23.d(n23.t("outfits/devil/red horn.png"), mw.d(i2), 1.0f);
                App.C3(bitmapT, "outfits/devil/horns", strF);
            }
        }
        ez2 ez2Var = new ez2(bitmapT);
        this.v = ez2Var;
        float f2 = this.d;
        ez2Var.x(30.0f * f2, f2 * (-195.0f));
        this.v.o();
        ez2 ez2Var2 = new ez2(bitmapT);
        this.u = ez2Var2;
        ez2Var2.z(-1.0f, 1.0f);
        ez2 ez2Var3 = this.u;
        ez2 ez2Var4 = this.v;
        ez2Var3.x((-ez2Var4.k) - ez2Var3.e, ez2Var4.l);
        this.u.o();
        if (i2 == 1 || i2 == 6 || i2 == 18) {
            bitmapT2 = n23.t("outfits/devil/" + strF + " tail.png");
        } else {
            bitmapT2 = App.W1("outfits/devil/tails", strF);
            if (bitmapT2 == null) {
                bitmapT2 = n23.d(n23.t("outfits/devil/red tail.png"), mw.d(i2), 1.0f);
                App.C3(bitmapT2, "outfits/devil/tails", strF);
            }
        }
        ez2 ez2Var5 = new ez2(bitmapT2);
        this.w = ez2Var5;
        float f3 = this.d;
        ez2Var5.x((-175.0f) * f3, f3 * (-65.0f));
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.3f, ut1Var.b0 * 0.3f);
        this.u.f(canvas);
        this.v.f(canvas);
        canvas.restore();
        this.w.f(canvas);
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.drawPath(this.e, this.m);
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
    public float e() {
        return Math.min(super.e(), this.w.k);
    }

    @Override // defpackage.vt1
    public float f() {
        return Math.min(super.f(), this.u.l);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
