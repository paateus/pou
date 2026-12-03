package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ho extends vt1 {
    public Paint r;
    public Paint s;
    public Paint t;
    public RectF u;
    public float v;
    public ez2 w;
    public ez2 x;

    public ho(App app, ut1 ut1Var, zp2 zp2Var, int i) {
        Bitmap bitmapT;
        super(app, ut1Var, zp2Var);
        i = i == 0 ? 1 : i;
        super.i(mw.c(i));
        float fI = ut1.i() * 2.3f * this.d;
        float fJ = ut1.j() * 1.1f * this.d;
        float f = (-ut1.k()) * this.d;
        this.u = new RectF(-fI, f - fJ, fI, f + fJ);
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(this.d * 2.0f);
        this.s.setColor(-15658735);
        Paint paint2 = new Paint(1);
        this.t = paint2;
        paint2.setColor(i == 18 ? mw.c(19) : -1);
        this.v = this.d * 70.0f;
        if (i == 6 || i == 18) {
            bitmapT = n23.t("outfits/bunny/" + mw.f(i) + ".png");
        } else {
            String str = "" + i;
            bitmapT = App.W1("outfits/bunny", str);
            if (bitmapT == null) {
                bitmapT = mw.b(n23.t("outfits/bunny/red.png"), i, true);
                App.C3(bitmapT, "outfits/bunny", str);
            }
        }
        float f2 = this.d * (-263.0f);
        ez2 ez2Var = new ez2(bitmapT);
        this.x = ez2Var;
        ez2Var.x(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2);
        this.x.o();
        ez2 ez2Var2 = new ez2(bitmapT);
        this.w = ez2Var2;
        ez2Var2.z(-1.0f, 1.0f);
        ez2 ez2Var3 = this.w;
        ez2Var3.x(-ez2Var3.e, f2);
        this.w.o();
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.4f, ut1Var.b0 * 0.4f);
        this.w.f(canvas);
        this.x.f(canvas);
        canvas.restore();
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.drawPath(this.e, this.m);
        canvas.save();
        canvas.scale(0.75f, 0.6f);
        canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.v);
        canvas.drawPath(this.e, this.t);
        canvas.restore();
        canvas.save();
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0, ut1Var2.b0);
        canvas.drawOval(this.u, this.r);
        canvas.drawOval(this.u, this.s);
        canvas.restore();
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public float f() {
        return Math.min(super.f(), this.w.l);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
