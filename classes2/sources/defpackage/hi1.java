package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class hi1 extends l60 {
    public nn1 j;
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
            hi1.this.l.q(hi1.this.j.v().u(((l60) hi1.this).b, ((l60) hi1.this).c, null, 0.5f, hi1.this.j));
            ez2 ez2Var = hi1.this.l;
            hi1 hi1Var = hi1.this;
            ez2Var.s(((l60) hi1Var).h / 2.0f, ((l60) hi1Var).i / 2.0f);
        }
    }

    public hi1(fn1 fn1Var, nn1 nn1Var, ut1 ut1Var) {
        super(fn1Var, 215.0f, 215.0f);
        this.j = nn1Var;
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
        if (((l60) this).c.j < this.j.v().d) {
            g33 g33Var = ((l60) this).d;
            g33Var.I(new v3(((l60) this).b, ((l60) this).c, g33Var, ((l60) this).a));
            return;
        }
        un1 un1Var = ((l60) this).c.W;
        nn1 nn1Var = this.j;
        un1Var.d = nn1Var;
        this.k.f0(nn1Var);
        ((l60) this).d.j();
    }

    public void d() {
        super.d();
        new a().start();
    }

    public void e(double d) {
    }
}
