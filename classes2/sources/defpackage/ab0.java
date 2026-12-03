package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ab0 extends vt1 {
    public ez2 r;

    public ab0(App app, ut1 ut1Var, zp2 zp2Var, int i, int i2, int i3) {
        super(app, ut1Var, zp2Var);
        String str = i + "_" + i2 + "_" + i3;
        Bitmap bitmapW1 = App.W1("outfits/eggs", str);
        if (bitmapW1 == null) {
            float fT = ut1.t() * this.d;
            float fU = (ut1.u() + ut1.m() + 100) * this.d;
            float f = fT * 0.3f;
            Path path = new Path();
            path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fT);
            float f2 = -fU;
            path.lineTo(f2, fT);
            path.lineTo(f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(-fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f3 = f * 0.5f;
            path.lineTo((-0.95f) * fT, f3);
            float f4 = 0.3f * f;
            path.lineTo((-0.8f) * fT, f4);
            float f5 = f * 0.6f;
            path.lineTo((-0.6f) * fT, f5);
            path.lineTo((-0.42f) * fT, f * 0.42f);
            float f6 = 0.7f * f;
            path.lineTo((-0.28f) * fT, f6);
            path.lineTo((-0.15f) * fT, f3);
            path.lineTo(0.05f * fT, f6);
            float f7 = f * 0.4f;
            path.lineTo(0.25f * fT, f7);
            path.lineTo(0.45f * fT, f6);
            path.lineTo(0.62f * fT, f4);
            path.lineTo(0.77f * fT, f5);
            path.lineTo(0.8f * fT, f4);
            path.lineTo(0.95f * fT, f7);
            path.lineTo(fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(fU, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(fU, fT);
            path.close();
            Paint paint = new Paint(1);
            paint.setColor(mw.c(i));
            Paint paint2 = new Paint(1);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(this.d * 3.0f);
            paint2.setStrokeCap(Paint.Cap.SQUARE);
            paint2.setColor(n23.n(paint.getColor(), 0.5f) - 16777216);
            Bitmap bitmapN = n(1, i2);
            if (bitmapN != null) {
                float f8 = fU * 2.0f;
                float f9 = f8 / 2.0f;
                float width = bitmapN.getWidth() / 2;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) f8, (int) fT, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.translate(f9, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                canvas.drawPath(path, paint);
                canvas.drawPath(path, paint2);
                canvas.translate(-width, this.d * 5.0f);
                new ez2(bitmapN).f(canvas);
                new ez2(n(2, i3)).f(canvas);
                bitmapW1 = bitmapCreateBitmap;
            }
            App.C3(bitmapW1, "outfits/eggs", str);
        }
        ez2 ez2Var = new ez2(bitmapW1);
        this.r = ez2Var;
        ez2Var.k = -ez2Var.g;
        ez2Var.j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ez2Var.o();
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

    public final Bitmap n(int i, int i2) {
        if (i2 == 6) {
            return n23.t("outfits/egg/l" + i + ".png");
        }
        String str = "l" + i + "_" + i2;
        Bitmap bitmapW1 = App.W1("outfits/egg", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(n23.t("outfits/egg/l" + i + ".png"), i2);
        App.C3(bitmapA, "outfits/egg", str);
        return bitmapA;
    }
}
