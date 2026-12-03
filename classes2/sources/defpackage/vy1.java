package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class vy1 extends vt1 {
    public Paint r;
    public Paint s;
    public RectF t;
    public ez2 u;
    public ez2 v;

    public vy1(App app, ut1 ut1Var, zp2 zp2Var, int i, int i2) {
        super(app, ut1Var, zp2Var);
        i = i == 0 ? 5 : i;
        super.i(mw.c(i));
        i2 = i2 == 0 ? 16 : i2;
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
        ez2 ez2VarO = new ez2(n23.b("outfits/pumpkin/lines", i, false)).o();
        this.u = ez2VarO;
        float f2 = this.d;
        ez2VarO.s(f2 * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2 * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ez2 ez2VarO2 = new ez2(n23.b("outfits/pumpkin/stem", i2, false)).o();
        this.v = ez2VarO2;
        float f3 = this.d;
        ez2VarO2.x((-55.0f) * f3, f3 * (-205.0f));
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.save();
        canvas.clipPath(this.e);
        this.u.f(canvas);
        canvas.restore();
        canvas.drawPath(this.e, this.m);
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0, ut1Var.b0);
        canvas.drawOval(this.t, this.r);
        canvas.drawOval(this.t, this.s);
        canvas.restore();
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
        canvas.save();
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0 * 0.7f, ut1Var2.b0 * 0.7f);
        this.v.f(canvas);
        canvas.restore();
    }

    @Override // defpackage.vt1
    public float f() {
        return Math.min(super.f(), this.v.l);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
