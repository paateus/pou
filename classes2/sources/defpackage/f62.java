package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class f62 extends vt1 {
    public ez2 r;

    public f62(App app, ut1 ut1Var, zp2 zp2Var, boolean z) {
        super(app, ut1Var, zp2Var);
        String str = z ? "green1" : "red1";
        Bitmap bitmapW1 = App.W1("outfits/santa", str);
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
            paint.setColor(z ? -16711936 : -65536);
            float f4 = (-0.25f) * fT;
            float f5 = fT * 0.87f;
            float f6 = fT * 1.14f;
            float f7 = fT + (0.5f * fT);
            float f8 = fT + (0.7f * fT);
            Path path2 = new Path();
            float f9 = -f8;
            path2.moveTo(f9, f4);
            path2.cubicTo(f9, f6, f8, f6, f8, f4);
            path2.lineTo(f7, f4);
            float f10 = -f7;
            path2.cubicTo(f7, f5, f10, f5, f10, f4);
            path2.close();
            Paint paint2 = new Paint(1);
            paint2.setColor(-16777216);
            app.getAssets();
            Bitmap bitmapT = n23.t("outfits/santa/colar.png");
            float f11 = fU * 2.0f;
            float f12 = f11 / 2.0f;
            float width = bitmapT.getWidth() / 2;
            bitmapW1 = Bitmap.createBitmap((int) f11, bitmapT.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapW1);
            canvas.translate(f12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.drawPath(path, paint);
            float f13 = -width;
            canvas.translate(f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            new ez2(bitmapT).f(canvas);
            canvas.translate(width, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.drawPath(path2, paint2);
            canvas.translate(f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            new ez2(n23.t("outfits/santa/buckle.png")).f(canvas);
            App.C3(bitmapW1, "outfits/santa", str);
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
