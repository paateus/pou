package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class jo extends vt1 {
    public Paint r;
    public Paint s;
    public Path t;
    public Path u;
    public ez2 v;
    public ez2 w;
    public ez2 x;
    public ez2 y;

    /* JADX WARN: Removed duplicated region for block: B:11:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jo(App app, ut1 ut1Var, zp2 zp2Var, int i) {
        Bitmap bitmapT;
        super(app, ut1Var, zp2Var);
        i = i == 0 ? 18 : i;
        String strF = mw.f(i);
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
        Bitmap bitmapT2 = n23.t("outfits/butterfly/antenna.png");
        ez2 ez2Var = new ez2(bitmapT2);
        this.w = ez2Var;
        float f4 = this.d;
        ez2Var.x(30.0f * f4, f4 * (-195.0f));
        this.w.o();
        ez2 ez2Var2 = new ez2(bitmapT2);
        this.v = ez2Var2;
        ez2Var2.z(-1.0f, 1.0f);
        ez2 ez2Var3 = this.v;
        ez2 ez2Var4 = this.w;
        ez2Var3.x((-ez2Var4.k) - ez2Var3.e, ez2Var4.l);
        this.v.o();
        if (i != 6) {
            switch (i) {
                case 18:
                case 19:
                case 20:
                    bitmapT = n23.t("outfits/butterfly/" + strF + " wing.png");
                    break;
                default:
                    bitmapT = App.W1("outfits/butterfly/wings", strF);
                    if (bitmapT == null) {
                        bitmapT = n23.d(n23.t("outfits/butterfly/red wing.png"), mw.d(i), 1.0f);
                        App.C3(bitmapT, "outfits/butterfly/wings", strF);
                        break;
                    }
                    break;
            }
        }
        ez2 ez2Var5 = new ez2(bitmapT);
        this.y = ez2Var5;
        float f5 = this.d;
        ez2Var5.x(105.0f * f5, f5 * (-180.0f));
        this.y.o();
        ez2 ez2Var6 = new ez2(bitmapT);
        this.x = ez2Var6;
        ez2Var6.z(-1.0f, 1.0f);
        ez2 ez2Var7 = this.x;
        ez2 ez2Var8 = this.y;
        ez2Var7.x((-ez2Var8.k) - ez2Var7.e, ez2Var8.l);
        this.x.o();
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.5f, ut1Var.b0 * 0.4f);
        this.v.f(canvas);
        this.w.f(canvas);
        canvas.restore();
        canvas.save();
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0 * 0.3f, ut1Var2.b0 * 0.3f);
        this.x.f(canvas);
        this.y.f(canvas);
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
        ez2 ez2Var = this.y;
        return Math.max(fD, ez2Var.k + ez2Var.e);
    }

    @Override // defpackage.vt1
    public float e() {
        return Math.max(super.e(), this.x.k);
    }

    @Override // defpackage.vt1
    public float f() {
        return Math.min(super.f(), this.w.l);
    }
}
