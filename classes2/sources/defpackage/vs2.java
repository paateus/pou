package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class vs2 extends vt1 {
    public ez2 r;

    public vs2(App app, ut1 ut1Var, zp2 zp2Var, int i, String str, String str2, String str3, boolean z) {
        Bitmap bitmapCreateBitmap;
        super(app, ut1Var, zp2Var);
        String str4 = i + "_" + str + "_" + str2 + "_" + str3 + "_" + z;
        Bitmap bitmapW1 = App.W1("outfits/suits", str4);
        if (bitmapW1 == null) {
            Paint paint = new Paint(1);
            paint.setColor(i);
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
            Bitmap bitmapT = n23.t("outfits/suit/colar/" + str + ".png");
            if (bitmapT != null) {
                float f4 = fU * 2.0f;
                float f5 = f4 / 2.0f;
                float width = bitmapT.getWidth() / 2;
                bitmapCreateBitmap = Bitmap.createBitmap((int) f4, (int) fT, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.translate(f5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                canvas.drawPath(path, paint);
                canvas.translate(-width, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                new ez2(bitmapT).f(canvas);
                new ez2(n23.t("outfits/suit/napkin/" + str2 + ".png")).f(canvas);
                StringBuilder sb = new StringBuilder("outfits/suit/");
                sb.append(z ? "tie" : "butterfly");
                sb.append("/");
                sb.append(str3);
                sb.append(".png");
                new ez2(n23.t(sb.toString())).f(canvas);
            } else {
                bitmapCreateBitmap = null;
            }
            bitmapW1 = bitmapCreateBitmap;
            App.C3(bitmapW1, "outfits/suits", str4);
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
