package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class uv2 extends l60 {
    public boolean A;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;
    public int r;
    public ez2 s;
    public ez2 t;
    public Paint u;
    public Paint v;
    public float w;
    public float x;
    public float y;
    public float z;

    /* JADX WARN: Illegal instructions before constructor call */
    public uv2(fn1 fn1Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, ez2 ez2Var, boolean z) {
        float f = i;
        super(fn1Var, f, f);
        this.j = i2;
        this.k = i4;
        this.q = i6;
        this.l = i6;
        this.r = i7;
        this.s = ez2Var;
        this.t = ez2Var;
        this.A = z;
        Paint paint = new Paint();
        this.u = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.u.setStrokeWidth(((l60) this).e);
        this.u.setColor(-16777216);
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.w = i4 == 0 ? -((l60) this).e : 0.0f;
        this.x = i2 == 0 ? -((l60) this).e : 0.0f;
        this.y = ((l60) this).h - (i4 == i5 + (-1) ? 0.0f : ((l60) this).e);
        this.z = ((l60) this).i - (i2 != i3 + (-1) ? ((l60) this).e : f2);
        Paint paint2 = new Paint();
        this.v = paint2;
        paint2.setColor(i7);
    }

    public void a(Canvas canvas) {
        canvas.drawRect(this.w, this.x, this.y, this.z, this.v);
        canvas.drawRect(this.w, this.x, this.y, this.z, this.u);
        ez2 ez2Var = this.t;
        if (ez2Var != null) {
            ez2Var.f(canvas);
        }
    }

    public void c(float f, float f2) {
        if (this.A) {
            return;
        }
        ((l60) this).b.m.d(ap2.B);
        ((tv2) ((l60) this).a).c0(this);
    }

    public void f() {
        this.v.setColor(1711341312);
    }

    public void g() {
        this.l = this.q;
        this.t = this.s;
        this.v.setColor(this.r);
    }

    public void h(int i, int i2, ez2 ez2Var) {
        this.l = i;
        this.t = ez2Var;
        this.v.setColor(i2);
    }

    public void e(double d) {
    }
}
