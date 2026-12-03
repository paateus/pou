package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class uy1 extends vt1 {
    public ez2 r;

    public uy1(App app, ut1 ut1Var, zp2 zp2Var) {
        super(app, ut1Var, zp2Var);
        Bitmap bitmapW1 = App.W1("outfits/pumpkin", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        if (bitmapW1 == null) {
            int i = 1;
            Paint paint = new Paint(1);
            paint.setColor(-38400);
            paint.setStyle(Paint.Style.FILL);
            Paint paint2 = new Paint(1);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(-8375040);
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
            float f4 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            path.lineTo(f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.cubicTo(f3, f, fT, f, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(fU, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(fU, fT);
            path.close();
            Path path2 = new Path();
            path2.moveTo(f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path2.cubicTo(f3, f, fT, f, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Path path3 = new Path();
            path3.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path3.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fT);
            Path path4 = new Path();
            while (i < 5) {
                float f5 = i;
                float f6 = f4;
                float f7 = (f5 / 4.0f) * fT;
                path4.moveTo(f7, (f5 * f6) / 4.0f);
                path4.quadTo(f7 * 1.25f, fT / 2.0f, f7, fT);
                i++;
                f4 = f6;
            }
            ez2 ez2Var = new ez2(n23.t("outfits/pumpkin/face.png"));
            ez2Var.x(-ez2Var.g, f + (this.d * 5.0f));
            float f8 = fU * 2.0f;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) f8, (int) (fT - f4), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.translate(f8 / 2.0f, -0.0f);
            canvas.drawPath(path, paint);
            canvas.drawPath(path2, paint2);
            canvas.save();
            canvas.clipPath(path);
            canvas.drawPath(path3, paint2);
            canvas.drawPath(path4, paint2);
            canvas.save();
            canvas.scale(-1.0f, 1.0f);
            canvas.drawPath(path4, paint2);
            canvas.restore();
            canvas.restore();
            ez2Var.f(canvas);
            App.C3(bitmapCreateBitmap, "outfits/pumpkin", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            bitmapW1 = bitmapCreateBitmap;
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
