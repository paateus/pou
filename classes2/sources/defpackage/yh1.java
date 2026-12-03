package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class yh1 extends l60 {
    public ic1 j;
    public ut1 k;
    public ez2 l;
    public Paint m;
    public float n;
    public float o;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            yh1.this.l.q(yh1.this.j.v().q(0.7f));
            ez2 ez2Var = yh1.this.l;
            yh1 yh1Var = yh1.this;
            ez2Var.s(((l60) yh1Var).h / 2.0f, ((l60) yh1Var).i / 2.0f);
            float f = yh1.this.l.e + (((l60) yh1.this).e * 30.0f);
            yh1 yh1Var2 = yh1.this;
            float f2 = ((l60) yh1Var2).h;
            if (f > f2) {
                float f3 = f2 / (yh1Var2.l.e + (((l60) yh1.this).e * 30.0f));
                yh1.this.l.z(f3, f3);
                yh1.this.l.o();
                return;
            }
            float f4 = yh1Var2.l.f + (((l60) yh1.this).e * 30.0f);
            yh1 yh1Var3 = yh1.this;
            float f5 = ((l60) yh1Var3).i;
            if (f4 > f5) {
                float f6 = f5 / (yh1Var3.l.f + (((l60) yh1.this).e * 30.0f));
                yh1.this.l.z(f6, f6);
                yh1.this.l.o();
            }
        }
    }

    public yh1(fn1 fn1Var, ic1 ic1Var, ut1 ut1Var) {
        super(fn1Var, 215.0f, 170.0f);
        this.j = ic1Var;
        this.k = ut1Var;
        this.l = new ez2(null);
        Paint paint = new Paint();
        this.m = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.m.setStrokeWidth(((l60) this).e);
        this.m.setColor(-16777216);
        this.n = ((l60) this).h;
        this.o = ((l60) this).i - ((l60) this).e;
    }

    public void a(Canvas canvas) {
        this.l.f(canvas);
        canvas.drawRect(((l60) this).e, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.n, this.o, this.m);
    }

    public void b() {
        super.b();
        this.l.q(null);
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        pc1 pc1Var = ((l60) this).c.r0;
        ic1 ic1Var = this.j;
        pc1Var.d = ic1Var;
        this.k.V.s(ic1Var);
        ((l60) this).d.j();
    }

    public void d() {
        super.d();
        new a().start();
    }

    public void e(double d) {
    }
}
