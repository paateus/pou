package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class bt extends vt1 {
    public Paint r;
    public Paint s;
    public RectF t;
    public ez2 u;
    public ez2 v;
    public ez2 w;
    public ez2 x;

    public bt(App app, ut1 ut1Var, zp2 zp2Var, int i) {
        Bitmap bitmapA;
        Bitmap bitmapT;
        super(app, ut1Var, zp2Var);
        i = i == 0 ? 1 : i;
        int iC = mw.c(i);
        super.i(iC);
        super.k(n23.n(iC, 0.5f));
        float fI = ut1.i() * 2.3f * this.d;
        float fJ = ut1.j() * 1.1f * this.d;
        float f = (-ut1.k()) * this.d;
        this.t = new RectF(-fI, f - fJ, fI, f + fJ);
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(this.d * 2.0f);
        this.s.setColor(-15658735);
        if (i == 6) {
            bitmapA = n23.t("outfits/chick/hair.png");
        } else {
            String str = "" + i;
            Bitmap bitmapW1 = App.W1("outfits/chick/hair", str);
            if (bitmapW1 == null) {
                bitmapA = mw.a(n23.t("outfits/chick/hair.png"), i);
                App.C3(bitmapA, "outfits/chick/hair", str);
            } else {
                bitmapA = bitmapW1;
            }
        }
        ez2 ez2Var = new ez2(bitmapA);
        this.u = ez2Var;
        float f2 = this.d;
        ez2Var.x((-20.0f) * f2, f2 * (-179.0f));
        this.u.o();
        if (i == 6) {
            bitmapT = n23.t("outfits/chick/wing.png");
        } else {
            String str2 = "" + i;
            Bitmap bitmapW12 = App.W1("outfits/chick/wing", str2);
            if (bitmapW12 == null) {
                Bitmap bitmapA2 = mw.a(n23.t("outfits/chick/wing.png"), i);
                App.C3(bitmapA2, "outfits/chick/wing", str2);
                bitmapT = bitmapA2;
            } else {
                bitmapT = bitmapW12;
            }
        }
        ez2 ez2Var2 = new ez2(bitmapT);
        this.w = ez2Var2;
        float f3 = this.d;
        ez2Var2.x(105.0f * f3, f3 * (-65.0f));
        this.w.o();
        ez2 ez2Var3 = new ez2(bitmapT);
        this.v = ez2Var3;
        ez2Var3.z(-1.0f, 1.0f);
        ez2 ez2Var4 = this.v;
        ez2 ez2Var5 = this.w;
        ez2Var4.x((-ez2Var5.k) - ez2Var4.e, ez2Var5.l);
        this.v.o();
        ez2 ez2Var6 = new ez2(n23.t("outfits/chick/face.png"));
        this.x = ez2Var6;
        ez2Var6.s(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.d * (-118.0f));
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.5f, ut1Var.b0 * 0.4f);
        this.u.f(canvas);
        canvas.restore();
        canvas.save();
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0 * 0.3f, ut1Var2.b0 * 0.3f);
        this.v.f(canvas);
        this.w.f(canvas);
        canvas.restore();
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.drawPath(this.e, this.m);
        canvas.save();
        ut1 ut1Var3 = this.b;
        canvas.translate(ut1Var3.a0, ut1Var3.b0);
        canvas.drawOval(this.t, this.r);
        canvas.drawOval(this.t, this.s);
        canvas.restore();
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public void b(Canvas canvas) {
        this.x.f(canvas);
    }

    @Override // defpackage.vt1
    public float d() {
        float fD = super.d();
        ez2 ez2Var = this.w;
        return Math.max(fD, ez2Var.k + ez2Var.e);
    }

    @Override // defpackage.vt1
    public float e() {
        return Math.max(super.e(), this.v.k);
    }

    @Override // defpackage.vt1
    public float f() {
        return Math.min(super.f(), this.u.l);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
