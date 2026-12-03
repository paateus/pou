package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class jd extends vt1 {
    public Paint r;
    public Paint s;
    public Path t;
    public Path u;
    public ez2 v;
    public ez2 w;
    public ez2 x;

    public jd(App app, ut1 ut1Var, zp2 zp2Var, int i, int i2) {
        Bitmap bitmapT;
        Bitmap bitmapT2;
        super(app, ut1Var, zp2Var);
        i = i == 0 ? 18 : i;
        i2 = i2 == 0 ? 18 : i2;
        String strF = mw.f(i);
        String strF2 = mw.f(i2);
        Paint paint = new Paint(1);
        this.r = paint;
        paint.setColor(mw.c(i));
        Paint paint2 = new Paint(1);
        this.s = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.s.setColor(-15658735);
        this.s.setStrokeWidth(this.d * 3.0f);
        float fT = ut1.t() * this.d;
        float fU = (ut1.u() + ut1.m() + 100) * this.d;
        float f = fT * 0.3f;
        Path path = new Path();
        this.t = path;
        path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fT);
        float f2 = -fU;
        this.t.lineTo(f2, fT);
        this.t.lineTo(f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float f3 = -fT;
        this.t.lineTo(f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.t.cubicTo(f3, f, fT, f, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.t.lineTo(fU, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.t.lineTo(fU, fT);
        this.t.close();
        Path path2 = new Path();
        this.u = path2;
        path2.moveTo(f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.u.cubicTo(f3, f, fT, f, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (i2 == 6 || i2 == 18 || i2 == 19) {
            bitmapT = n23.t("outfits/angel/" + strF2 + " wing.png");
        } else {
            bitmapT = App.W1("outfits/angel/wings", strF2);
            if (bitmapT == null) {
                bitmapT = n23.d(n23.t("outfits/angel/red wing.png"), mw.d(i2), 1.0f);
                App.C3(bitmapT, "outfits/angel/wings", strF2);
            }
        }
        ez2 ez2Var = new ez2(bitmapT);
        this.w = ez2Var;
        float f4 = this.d;
        ez2Var.x(88.0f * f4, f4 * (-130.0f));
        this.w.o();
        ez2 ez2Var2 = new ez2(bitmapT);
        this.v = ez2Var2;
        ez2Var2.z(-1.0f, 1.0f);
        ez2 ez2Var3 = this.v;
        ez2 ez2Var4 = this.w;
        ez2Var3.x((-ez2Var4.k) - ez2Var3.e, ez2Var4.l);
        this.v.o();
        if (i == 6 || i == 18 || i == 19) {
            bitmapT2 = n23.t("outfits/angel/" + strF + " halo.png");
        } else {
            bitmapT2 = App.W1("outfits/angel/halos", strF);
            if (bitmapT2 == null) {
                bitmapT2 = n23.d(n23.t("outfits/angel/red halo.png"), mw.d(i), 1.0f);
                App.C3(bitmapT2, "outfits/angel/halos", strF);
            }
        }
        ez2 ez2Var5 = new ez2(bitmapT2);
        this.x = ez2Var5;
        ez2Var5.s(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.d * (-180.0f));
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.3f, ut1Var.b0 * 0.3f);
        this.v.f(canvas);
        this.w.f(canvas);
        this.x.f(canvas);
        canvas.restore();
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.save();
        canvas.clipPath(this.e);
        canvas.drawPath(this.t, this.r);
        canvas.drawPath(this.u, this.s);
        canvas.restore();
        canvas.drawPath(this.e, this.m);
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public float d() {
        float fD = super.d();
        ez2 ez2Var = this.w;
        return Math.max(fD, ez2Var.k + ez2Var.e);
    }

    @Override // defpackage.vt1
    public float e() {
        return Math.min(super.e(), this.v.k);
    }

    @Override // defpackage.vt1
    public float f() {
        return Math.min(super.f(), this.x.l);
    }
}
