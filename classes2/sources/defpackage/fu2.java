package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class fu2 extends vt1 {
    public ez2 r;

    public fu2(App app, ut1 ut1Var, zp2 zp2Var, int i, String str) {
        super(app, ut1Var, zp2Var);
        String str2 = i + "";
        Bitmap bitmapW1 = App.W1("outfits/tshirt", str2);
        if (bitmapW1 == null) {
            int iC = mw.c(i);
            Paint paint = new Paint(1);
            if (i > 0) {
                paint.setColor(iC);
                paint.setStyle(Paint.Style.FILL);
            } else {
                Bitmap bitmapT = n23.t("outfits/patterns/" + str + ".png");
                if (bitmapT != null) {
                    Matrix matrix = new Matrix();
                    matrix.setTranslate((-bitmapT.getWidth()) / 2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                    BitmapShader bitmapShader = new BitmapShader(bitmapT, tileMode, tileMode);
                    bitmapShader.setLocalMatrix(matrix);
                    paint.setShader(bitmapShader);
                } else {
                    paint.setColor(0);
                }
            }
            Paint paint2 = new Paint(1);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(n23.n(iC, 0.5f));
            paint2.setStrokeWidth(this.d * 3.0f);
            float fT = ut1.t() * this.d;
            float fU = (ut1.u() + ut1.m() + 100) * this.d;
            float f = fT * 0.3f;
            Path path = new Path();
            path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fT);
            float f2 = -fU;
            path.lineTo(f2, fT);
            path.lineTo(f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f3 = -fT;
            path.lineTo(f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.cubicTo(f3, f, fT, f, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(fU, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(fU, fT);
            path.close();
            Path path2 = new Path();
            path2.moveTo(f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path2.cubicTo(f3, f, fT, f, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f4 = fU * 2.0f;
            float f5 = f4 / 2.0f;
            bitmapW1 = Bitmap.createBitmap((int) f4, (int) fT, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapW1);
            canvas.translate(f5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.drawPath(path, paint);
            canvas.drawPath(path2, paint2);
            ez2 ez2Var = new ez2(n23.t("outfits/shirt/badge.png"));
            float f6 = this.d;
            ez2Var.x(88.0f * f6, f6 * 40.0f);
            ez2Var.f(canvas);
            App.C3(bitmapW1, "outfits/tshirt", str2);
        }
        ez2 ez2Var2 = new ez2(bitmapW1);
        this.r = ez2Var2;
        ez2Var2.k = -ez2Var2.g;
        ez2Var2.j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ez2Var2.o();
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.save();
        canvas.clipPath(this.e);
        this.r.f(canvas);
        canvas.restore();
        canvas.drawPath(this.e, this.m);
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public void j(float f) {
        super.j(f);
        this.r.z(f, f);
    }
}
