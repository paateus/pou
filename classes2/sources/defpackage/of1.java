package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class of1 extends vt1 {
    public Paint r;
    public Paint s;
    public RectF t;
    public ez2 u;

    public of1(App app, ut1 ut1Var, zp2 zp2Var, int i) {
        Bitmap bitmapT;
        Bitmap bitmapT2;
        super(app, ut1Var, zp2Var);
        app.getAssets();
        float fI = ut1.i() * 2.3f * this.d;
        float fJ = ut1.j() * 0.9f * this.d;
        float f = (-ut1.k()) * this.d;
        this.t = new RectF(-fI, f - fJ, fI, f + fJ);
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(this.d * 2.0f);
        this.s.setColor(-15658735);
        if (i == 6 || i == 18) {
            bitmapT = n23.t("outfits/mummy/patch/" + mw.f(i) + ".png");
        } else {
            bitmapT = App.W1("outfits/mummy/patch/", "" + i);
            if (bitmapT == null && (bitmapT = n23.d(n23.t("outfits/mummy/patch/red.png"), mw.d(i), 1.0f)) != null) {
                App.C3(bitmapT, "outfits/mummy/patch/", "" + i);
            }
        }
        if (bitmapT != null) {
            Paint paint2 = this.l;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            paint2.setShader(new BitmapShader(bitmapT, tileMode, tileMode));
        }
        if (i == 6 || i == 18) {
            bitmapT2 = n23.t("outfits/mummy/ribbon/" + mw.f(i) + ".png");
        } else {
            bitmapT2 = App.W1("outfits/mummy/ribbon/", "" + i);
            if (bitmapT2 == null && (bitmapT2 = n23.d(n23.t("outfits/mummy/ribbon/red.png"), mw.d(i), 1.0f)) != null) {
                App.C3(bitmapT2, "outfits/mummy/ribbon/", "" + i);
            }
        }
        ez2 ez2Var = new ez2(bitmapT2);
        this.u = ez2Var;
        float f2 = this.d;
        ez2Var.x(75.0f * f2, f2 * (-150.0f));
        this.u.o();
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.3f, ut1Var.b0 * 0.3f);
        this.u.f(canvas);
        canvas.restore();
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
    public float f() {
        return Math.min(super.f(), this.u.l);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
