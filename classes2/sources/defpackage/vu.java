package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class vu extends vt1 {
    public ez2 r;

    public vu(App app, ut1 ut1Var, zp2 zp2Var, int i) {
        super(app, ut1Var, zp2Var);
        String str = i + "";
        Bitmap bitmapW1 = App.W1("outfits/coat", str);
        if (bitmapW1 == null) {
            float fT = ut1.t() * this.d;
            float fU = (ut1.u() + ut1.m()) * this.d;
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
            Paint paint = new Paint(1);
            paint.setColor(mw.c(i));
            Bitmap bitmapT = n23.t("outfits/coat/overlay.png");
            float f4 = fU * 2.0f;
            float f5 = f4 / 2.0f;
            float width = bitmapT.getWidth() / 2;
            bitmapW1 = Bitmap.createBitmap((int) f4, bitmapT.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapW1);
            canvas.translate(f5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.drawPath(path, paint);
            canvas.translate(-width, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            new ez2(bitmapT).f(canvas);
            App.C3(bitmapW1, "outfits/coat", str);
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
}
