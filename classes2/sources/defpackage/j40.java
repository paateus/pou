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
public class j40 extends vt1 {
    public Paint r;
    public Paint s;
    public RectF t;
    public ez2 u;
    public ez2 v;

    public j40(App app, ut1 ut1Var, zp2 zp2Var, String str) {
        super(app, ut1Var, zp2Var);
        app.getAssets();
        Paint paint = this.l;
        Bitmap bitmapT = n23.t("outfits/dog/dalmatian/texture.png");
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        paint.setShader(new BitmapShader(bitmapT, tileMode, tileMode));
        float fI = ut1.i() * 2.3f * this.d;
        float fJ = ut1.j() * 1.1f * this.d;
        float f = (-ut1.k()) * this.d;
        this.t = new RectF(-fI, f - fJ, fI, f + fJ);
        this.r = new Paint(1);
        Paint paint2 = new Paint(1);
        this.s = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(this.d * 2.0f);
        this.s.setColor(-16777216);
        ez2 ez2Var = new ez2(n23.t("outfits/dog/dalmatian/right " + str + " ear.png"));
        this.v = ez2Var;
        float f2 = this.d;
        ez2Var.x(48.0f * f2, f2 * (-135.0f));
        this.v.o();
        ez2 ez2Var2 = new ez2(n23.t("outfits/dog/dalmatian/left " + str + " ear.png"));
        this.u = ez2Var2;
        ez2 ez2Var3 = this.v;
        ez2Var2.x((-ez2Var3.k) - ez2Var2.e, ez2Var3.l);
        this.u.o();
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
        canvas.restore();
        canvas.save();
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0 * 0.4f, ut1Var2.b0 * 0.5f);
        this.u.f(canvas);
        this.v.f(canvas);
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
