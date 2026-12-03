package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class o23 extends vt1 {
    public ez2 r;

    public o23(App app, ut1 ut1Var, zp2 zp2Var, int i) {
        super(app, ut1Var, zp2Var);
        String str = i + "";
        Bitmap bitmapW1 = App.W1("outfits/vshirt", str);
        if (bitmapW1 == null) {
            float fT = ut1.t() * this.d;
            float fU = ut1.u() + ut1.m();
            float f = this.d;
            float f2 = fU * f;
            float f3 = f * 28.0f;
            float f4 = 0.211f * fT;
            float f5 = 0.37f * fT;
            float f6 = 0.8f * fT;
            float f7 = 0.9f * f4;
            Path path = new Path();
            path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fT);
            float f8 = -f2;
            path.lineTo(f8, fT);
            path.lineTo(f8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f9 = -fT;
            path.lineTo(f9, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f10 = -f6;
            float f11 = -f3;
            path.quadTo(f10, f7, f11, f4);
            path.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5);
            path.lineTo(f3, f4);
            path.quadTo(f6, f7, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(f2, fT);
            path.close();
            Paint paint = new Paint(1);
            paint.setColor(mw.c(i));
            Path path2 = new Path();
            path2.moveTo(f9, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path2.quadTo(f10, f7, f11, f4);
            path2.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5);
            path2.lineTo(f3, f4);
            path2.quadTo(f6, f7, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Paint paint2 = new Paint(1);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(n23.n(mw.c(i), 0.5f));
            paint2.setStrokeWidth(this.d * 3.0f);
            float f12 = f2 * 2.0f;
            float f13 = f12 / 2.0f;
            bitmapW1 = Bitmap.createBitmap((int) f12, (int) fT, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapW1);
            canvas.translate(f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.drawPath(path, paint);
            canvas.drawPath(path2, paint2);
            ez2 ez2Var = new ez2(n23.t("outfits/shirt/badge.png"));
            float f14 = this.d;
            ez2Var.x(88.0f * f14, f14 * 40.0f);
            ez2Var.f(canvas);
            App.C3(bitmapW1, "outfits/vshirt", str);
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
