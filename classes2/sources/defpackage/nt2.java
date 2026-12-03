package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class nt2 extends vt1 {
    public Bitmap r;
    public Paint s;
    public float t;

    public nt2(App app, ut1 ut1Var, zp2 zp2Var, int i) {
        float f;
        Bitmap bitmapT;
        super(app, ut1Var, zp2Var);
        String str = i + "";
        Bitmap bitmapW1 = App.W1("outfits/swimshorts", str);
        if (bitmapW1 != null) {
            this.r = bitmapW1;
        } else {
            float fT = ut1.t() * this.d;
            float fU = ut1.u() + ut1.m();
            float f2 = this.d;
            float f3 = fU * f2;
            float f4 = f2 * 15.0f;
            float f5 = 0.211f * fT;
            float f6 = 0.37f * fT;
            float f7 = 0.8f * fT;
            float f8 = 0.9f * f5;
            Path path = new Path();
            path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fT);
            float f9 = -f3;
            path.lineTo(f9, fT);
            path.lineTo(f9, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f10 = -fT;
            path.lineTo(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f11 = -f7;
            float f12 = -f4;
            path.quadTo(f11, f8, f12, (this.d * 2.0f) + f5);
            path.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f6);
            path.lineTo(f4, (this.d * 2.0f) + f5);
            path.quadTo(f7, f8, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(f3, fT);
            path.close();
            Paint paint = new Paint(1);
            if (i == 1 || i == 2 || i == 6 || i == 18 || i == 19) {
                f = 1.0f;
                bitmapT = n23.t("outfits/swimshorts/" + mw.f(i) + ".png");
            } else {
                bitmapT = n23.d(n23.t("outfits/swimshorts/red.png"), mw.d(i), 1.0f);
                f = 1.0f;
            }
            if (bitmapT != null) {
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                paint.setShader(new BitmapShader(bitmapT, tileMode, tileMode));
            }
            Path path2 = new Path();
            path2.moveTo(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path2.quadTo(f11, f8, f12, f5);
            path2.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f6);
            path2.lineTo(f4, f5);
            path2.quadTo(f7, f8, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Paint paint2 = new Paint(1);
            paint2.setColor(-16777216);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(this.d * 2.0f);
            paint2.setStrokeCap(Paint.Cap.SQUARE);
            float f13 = f3 * 2.0f;
            this.r = Bitmap.createBitmap((int) f13, 339, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.r);
            canvas.translate(f13 / 2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.drawPath(path, paint);
            canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.d * f);
            canvas.drawPath(path2, paint2);
            canvas.translate(this.d * (-45.0f), 90.0f);
            new ez2(n23.t("outfits/swimshorts/laces.png")).f(canvas);
            App.C3(this.r, "outfits/swimshorts", str);
        }
        this.t = (-this.r.getWidth()) / 2;
        this.s = new Paint(1);
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.save();
        canvas.clipPath(this.e);
        canvas.drawBitmap(this.r, this.t, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.s);
        canvas.restore();
        canvas.drawPath(this.e, this.m);
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }
}
