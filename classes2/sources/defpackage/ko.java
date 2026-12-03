package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ko extends vt1 {
    public ez2 r;

    public ko(App app, ut1 ut1Var, zp2 zp2Var, int i, int i2) {
        Bitmap bitmapT;
        super(app, ut1Var, zp2Var);
        i2 = i2 == 0 ? i : i2;
        String str = i + "_" + i2;
        Bitmap bitmapW1 = App.W1("outfits/shirt/buttons", str);
        if (bitmapW1 == null) {
            float fT = ut1.t() * this.d;
            float fU = ut1.u() + ut1.m();
            float f = this.d;
            float f2 = fU * f;
            float f3 = f * 28.0f;
            float f4 = 0.211f * fT;
            float f5 = 0.8f * fT;
            float f6 = 0.9f * f4;
            Path path = new Path();
            path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fT);
            float f7 = -f2;
            path.lineTo(f7, fT);
            path.lineTo(f7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(-fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.quadTo(-f5, f6, -f3, f4);
            path.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.37f * fT);
            path.lineTo(f3, f4);
            path.quadTo(f5, f6, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(f2, fT);
            path.close();
            Paint paint = new Paint(1);
            paint.setColor(mw.c(i));
            if (i2 == 6) {
                bitmapT = n23.t("outfits/shirt/buttons/collar.png");
            } else {
                String str2 = "" + i2;
                Bitmap bitmapW12 = App.W1("outfits/shirts/buttons/collar", str2);
                if (bitmapW12 == null) {
                    Bitmap bitmapA = mw.a(n23.t("outfits/shirt/buttons/collar.png"), i2);
                    App.C3(bitmapA, "outfits/shirts/buttons/collar", str2);
                    bitmapT = bitmapA;
                } else {
                    bitmapT = bitmapW12;
                }
            }
            float f8 = f2 * 2.0f;
            float f9 = f8 / 2.0f;
            bitmapW1 = Bitmap.createBitmap((int) f8, (int) fT, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapW1);
            canvas.translate(f9, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.drawPath(path, paint);
            ez2 ez2Var = new ez2(bitmapT);
            ez2Var.x(-ez2Var.g, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            ez2Var.f(canvas);
            ez2 ez2Var2 = new ez2(n23.t("outfits/shirt/badge.png"));
            float f10 = this.d;
            ez2Var2.x(88.0f * f10, f10 * 40.0f);
            ez2Var2.f(canvas);
            App.C3(bitmapW1, "outfits/shirt/buttons", str);
        }
        ez2 ez2Var3 = new ez2(bitmapW1);
        this.r = ez2Var3;
        ez2Var3.k = -ez2Var3.g;
        ez2Var3.j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ez2Var3.o();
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
