package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class s71 extends vt1 {
    public Paint r;
    public Paint s;
    public RectF t;
    public ez2 u;
    public ez2 v;
    public ez2 w;
    public ez2 x;

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s71(App app, ut1 ut1Var, zp2 zp2Var, int i) {
        Bitmap bitmapT;
        Bitmap bitmapT2;
        super(app, ut1Var, zp2Var);
        i = i == 0 ? 6 : i;
        String strF = mw.f(i);
        if (i != 6) {
            switch (i) {
                case 18:
                case 19:
                case 20:
                    bitmapT = n23.t("outfits/ladybug/" + strF + " dots.png");
                    break;
                default:
                    bitmapT = App.W1("outfits/ladybug/dots", strF);
                    if (bitmapT == null) {
                        bitmapT = n23.d(n23.t("outfits/ladybug/red dots.png"), mw.d(i), 1.0f);
                        App.C3(bitmapT, "outfits/ladybug/dots", strF);
                        break;
                    }
                    break;
            }
        }
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        BitmapShader bitmapShader = new BitmapShader(bitmapT, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.d * (-20.0f));
        bitmapShader.setLocalMatrix(matrix);
        this.l.setShader(bitmapShader);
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
        if (i != 6) {
            switch (i) {
                case 18:
                case 19:
                case 20:
                    bitmapT2 = n23.t("outfits/ladybug/" + strF + " antenna.png");
                    break;
                default:
                    bitmapT2 = App.W1("outfits/ladybug/antenna", strF);
                    if (bitmapT2 == null) {
                        bitmapT2 = n23.d(n23.t("outfits/ladybug/red antenna.png"), mw.d(i), 1.0f);
                        App.C3(bitmapT2, "outfits/ladybug/antenna", strF);
                        break;
                    }
                    break;
            }
        }
        ez2 ez2Var = new ez2(bitmapT2);
        this.v = ez2Var;
        float f2 = this.d;
        ez2Var.x(40.0f * f2, f2 * (-195.0f));
        this.v.o();
        ez2 ez2Var2 = new ez2(bitmapT2);
        this.u = ez2Var2;
        ez2Var2.z(-1.0f, 1.0f);
        ez2 ez2Var3 = this.u;
        ez2 ez2Var4 = this.v;
        ez2Var3.x((-ez2Var4.k) - ez2Var3.e, ez2Var4.l);
        this.u.o();
        Bitmap bitmapT3 = n23.t("outfits/ladybug/wing.png");
        ez2 ez2Var5 = new ez2(bitmapT3);
        this.x = ez2Var5;
        float f3 = this.d;
        ez2Var5.x(85.0f * f3, f3 * (-95.0f));
        this.x.o();
        ez2 ez2Var6 = new ez2(bitmapT3);
        this.w = ez2Var6;
        ez2Var6.z(-1.0f, 1.0f);
        ez2 ez2Var7 = this.w;
        ez2 ez2Var8 = this.x;
        ez2Var7.x((-ez2Var8.k) - ez2Var7.e, ez2Var8.l);
        this.w.o();
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.4f, ut1Var.b0 * 0.4f);
        this.u.f(canvas);
        this.v.f(canvas);
        canvas.restore();
        canvas.save();
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0 * 0.3f, ut1Var2.b0 * 0.3f);
        this.w.f(canvas);
        this.x.f(canvas);
        canvas.restore();
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.drawPath(this.e, this.m);
        canvas.save();
        ut1 ut1Var3 = this.b;
        canvas.translate(ut1Var3.a0, ut1Var3.b0);
        canvas.drawOval(this.t, this.r);
        canvas.drawOval(this.t, this.s);
        canvas.restore();
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public float d() {
        float fD = super.d();
        ez2 ez2Var = this.x;
        return Math.max(fD, ez2Var.k + ez2Var.e);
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
