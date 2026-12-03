package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class op0 extends vt1 {
    public Paint r;
    public Paint s;
    public Paint t;
    public RectF u;
    public ez2 v;
    public Path w;

    public op0(App app, ut1 ut1Var, zp2 zp2Var, int i) {
        Bitmap bitmapT;
        super(app, ut1Var, zp2Var);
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
        ut1.t();
        float fU = ut1.u() + ut1.m() + 100;
        float f2 = this.d;
        float f3 = fU * f2;
        float f4 = f2 * 2.0f;
        Path path = new Path();
        this.w = path;
        float f5 = -f3;
        path.moveTo(f5, f5);
        this.w.lineTo(f3, f5);
        this.w.lineTo(f3, f4);
        this.w.lineTo(f5, f4);
        this.w.close();
        Paint paint2 = new Paint(1);
        this.t = paint2;
        paint2.setColor(mw.c(i));
        if (i == 6) {
            bitmapT = n23.t("outfits/ghost/o.png");
        } else {
            String str = "" + i;
            Bitmap bitmapW1 = App.W1("outfits/ghost", str);
            if (bitmapW1 == null) {
                Bitmap bitmapA = mw.a(n23.t("outfits/ghost/o.png"), i);
                App.C3(bitmapA, "outfits/ghost", str);
                bitmapT = bitmapA;
            } else {
                bitmapT = bitmapW1;
            }
        }
        ez2 ez2VarO = new ez2(bitmapT).o();
        this.v = ez2VarO;
        float f6 = -ez2VarO.g;
        float f7 = this.d;
        ez2VarO.x(f6 - (4.0f * f7), f7 * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ez2 ez2Var = this.v;
        ez2Var.w(-ez2Var.k, -ez2Var.l);
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.save();
        canvas.clipPath(this.e);
        canvas.drawPath(this.w, this.t);
        canvas.restore();
        canvas.drawPath(this.e, this.m);
        this.v.f(canvas);
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0, ut1Var.b0);
        canvas.drawOval(this.u, this.r);
        canvas.drawOval(this.u, this.s);
        canvas.restore();
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public float d() {
        float fD = super.d();
        ez2 ez2Var = this.v;
        return Math.max(fD, (ez2Var.k + ez2Var.e) * this.c.j);
    }

    @Override // defpackage.vt1
    public float e() {
        return Math.min(super.e(), this.v.k * this.c.j);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        super.i(i);
        this.r.setColor(i);
    }
}
