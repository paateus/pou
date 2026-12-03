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
public class ie1 extends vt1 {
    public ez2 r;

    public ie1(App app, ut1 ut1Var, zp2 zp2Var, int i) {
        float f;
        Bitmap bitmapT;
        super(app, ut1Var, zp2Var);
        String str = i + "";
        Bitmap bitmapW1 = App.W1("outfits/military", str);
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (bitmapW1 == null) {
            float fT = ut1.t() * this.d;
            float fU = ut1.u() + ut1.m();
            float f3 = this.d;
            float f4 = fU * f3;
            float f5 = f3 * 28.0f;
            float f6 = 0.211f * fT;
            float f7 = 0.37f * fT;
            float f8 = 0.8f * fT;
            float f9 = 0.9f * f6;
            Path path = new Path();
            path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fT);
            float f10 = -f4;
            path.lineTo(f10, fT);
            path.lineTo(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f11 = -fT;
            path.lineTo(f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f12 = -f8;
            float f13 = -f5;
            path.quadTo(f12, f9, f13, (this.d * 2.0f) + f6);
            path.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f7);
            path.lineTo(f5, (this.d * 2.0f) + f6);
            path.quadTo(f8, f9, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(f4, fT);
            path.close();
            Paint paint = new Paint(1);
            if (i == 1 || i == 2 || i == 6) {
                f = 1.0f;
                bitmapT = n23.t("outfits/military/" + mw.f(i) + ".png");
            } else {
                bitmapT = n23.d(n23.t("outfits/military/red.png"), mw.d(i), 1.0f);
                f = 1.0f;
            }
            if (bitmapT != null) {
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                paint.setShader(new BitmapShader(bitmapT, tileMode, tileMode));
            }
            Path path2 = new Path();
            path2.moveTo(f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path2.quadTo(f12, f9, f13, f6);
            path2.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f7);
            path2.lineTo(f5, f6);
            path2.quadTo(f8, f9, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Paint paint2 = new Paint(1);
            paint2.setColor(-16777216);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(this.d * 2.0f);
            paint2.setStrokeCap(Paint.Cap.SQUARE);
            float f14 = f4 * 2.0f;
            float f15 = f14 / 2.0f;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) f14, 339, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.translate(f15, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.drawPath(path, paint);
            canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.d * f);
            canvas.drawPath(path2, paint2);
            ez2 ez2Var = new ez2(n23.t("outfits/military/button.png"));
            canvas.translate(-ez2Var.g, 157.5f);
            ez2Var.f(canvas);
            float f16 = ez2Var.f * 1.1f;
            f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f16);
            ez2Var.f(canvas);
            canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, ez2Var.f * 1.1f);
            ez2Var.f(canvas);
            App.C3(bitmapCreateBitmap, "outfits/military", str);
            bitmapW1 = bitmapCreateBitmap;
        }
        ez2 ez2Var2 = new ez2(bitmapW1);
        this.r = ez2Var2;
        ez2Var2.k = -ez2Var2.g;
        ez2Var2.j = f2;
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
