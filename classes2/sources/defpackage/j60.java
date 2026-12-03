package defpackage;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class j60 {
    public App a;
    public zp2 b;
    public AssetManager c;
    public g33 e;
    public j60 f;
    public boolean g;
    public boolean i;
    public Paint j;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public boolean h = true;
    public float d = 2.25f;
    public float k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT * 2.25f;
    public float l = 10.0f * 2.25f;
    public float m = 2.25f * 15.0f;

    public j60(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z) {
        this.a = app;
        this.b = zp2Var;
        this.e = g33Var;
        this.f = j60Var;
        this.g = z;
        this.c = app.getAssets();
        Paint paint = new Paint();
        this.j = paint;
        paint.setColor(-1);
        this.j.setAlpha(Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE);
    }

    public boolean a(boolean z) {
        return false;
    }

    public boolean b() {
        return true;
    }

    public void c(Canvas canvas) {
        if (this.g) {
            canvas.drawRect(this.n, this.t, this.p, this.u, this.j);
        }
    }

    public App.w d(boolean z) {
        return a(z) ? this.e instanceof uo0 ? App.w.b : App.w.d : App.w.a;
    }

    public boolean e() {
        return true;
    }

    public float f() {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public float g() {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public abstract void j(float f, float f2, float f3, float f4);

    public final void l() {
        o();
        this.i = true;
    }

    public abstract void n(float f, float f2);

    public void o() {
        v();
    }

    public abstract void p();

    public abstract boolean q(float f, float f2);

    public void s() {
        this.n = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f = this.e.b;
        this.p = f;
        this.r = (f - UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) / 2.0f;
        m();
        float f2 = this.e.o() ? this.e.o : 0.0f;
        float fG = g();
        if (fG > f2) {
            f2 = fG;
        }
        this.o = f2;
        this.t = f2;
        float fV1 = this.e.c - this.a.V1(true);
        float f3 = f();
        boolean z = f3 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f3 < fV1;
        if (z) {
            fV1 = f3;
        }
        this.q = fV1;
        this.u = z ? fV1 : this.e.c;
        float f4 = this.o;
        this.s = f4 + ((fV1 - f4) / 2.0f);
    }

    public final boolean t(float f, float f2) {
        if (f < this.n || f > this.p || f2 < this.o || f2 > this.q) {
            return false;
        }
        this.v = f;
        this.w = f2;
        return true;
    }

    public abstract void u(double d);

    public void h() {
    }

    public void i() {
    }

    public void k() {
    }

    public void m() {
    }

    public void r() {
    }

    public void v() {
    }
}
