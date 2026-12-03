package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class vv2 extends vt1 {
    public Paint r;
    public Paint s;
    public Paint t;
    public RectF u;
    public float v;
    public ez2 w;
    public ez2 x;
    public ez2 y;

    public vv2(App app, ut1 ut1Var, zp2 zp2Var, String str) {
        super(app, ut1Var, zp2Var);
        Bitmap bitmapT = n23.t("outfits/tiger/" + str + " stripes.png");
        Paint paint = this.l;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        paint.setShader(new BitmapShader(bitmapT, tileMode, tileMode));
        Paint paint2 = new Paint(1);
        this.t = paint2;
        paint2.setColor(-1);
        this.v = this.d * 70.0f;
        float fI = ut1.i() * 2.3f * this.d;
        float fJ = ut1.j() * 1.1f * this.d;
        float f = (-ut1.k()) * this.d;
        this.u = new RectF(-fI, f - fJ, fI, f + fJ);
        this.r = new Paint(1);
        Paint paint3 = new Paint(1);
        this.s = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(this.d * 2.0f);
        this.s.setColor(-15658735);
        Bitmap bitmapT2 = n23.t("outfits/tiger/" + str + " ear.png");
        float f2 = this.d * (-145.0f);
        ez2 ez2Var = new ez2(bitmapT2);
        this.x = ez2Var;
        ez2Var.x(this.d * 50.0f, f2);
        this.x.o();
        ez2 ez2Var2 = new ez2(bitmapT2);
        this.w = ez2Var2;
        ez2Var2.z(-1.0f, 1.0f);
        ez2 ez2Var3 = this.w;
        ez2Var3.x((-this.x.k) - ez2Var3.e, f2);
        this.w.o();
        ez2 ez2Var4 = new ez2(n23.t("outfits/tiger/" + str + " tail.png"));
        this.y = ez2Var4;
        float f3 = this.d;
        ez2Var4.x(135.0f * f3, f3 * (-65.0f));
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.3f, ut1Var.b0 * 0.4f);
        this.w.f(canvas);
        this.x.f(canvas);
        canvas.restore();
        this.y.f(canvas);
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.drawPath(this.e, this.m);
        canvas.save();
        canvas.scale(0.75f, 0.6f);
        canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.v);
        canvas.drawPath(this.e, this.t);
        canvas.restore();
        canvas.save();
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0, ut1Var2.b0);
        canvas.drawOval(this.u, this.r);
        canvas.drawOval(this.u, this.s);
        canvas.restore();
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public float d() {
        float fD = super.d();
        ez2 ez2Var = this.y;
        return Math.max(fD, ez2Var.k + ez2Var.e);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
