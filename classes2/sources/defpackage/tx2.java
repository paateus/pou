package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class tx2 {
    public ua3 a;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public sx2 h;
    public sx2 i;
    public km j;
    public float l;
    public float m;
    public boolean n;
    public boolean o;
    public float b = 2.25f;
    public q23 k = new q23(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    public tx2(Bitmap bitmap, ua3 ua3Var, float f) {
        this.a = ua3Var;
        this.c = f;
        this.h = new sx2(bitmap, ua3Var, f);
        this.i = new sx2(bitmap, ua3Var, f);
    }

    public void a(float f, float f2) {
        this.d = f;
        this.e = f2;
    }

    public void b() {
        this.h.e();
        this.i.e();
        km kmVar = this.j;
        if (kmVar != null) {
            this.a.e(kmVar);
            this.j = null;
        }
    }

    public void c(Canvas canvas) {
        this.h.a(canvas);
        this.i.a(canvas);
    }

    public float d() {
        if (!this.n) {
            return this.f;
        }
        sx2 sx2Var = this.h;
        return sx2Var.e + sx2Var.g;
    }

    public void e() {
        sx2 sx2Var = this.h;
        sx2 sx2Var2 = this.i;
        float f = -this.d;
        sx2Var2.f = f;
        sx2Var.f = f;
    }

    public void f(float f, float f2, float f3) {
        this.l = f;
        this.m = f2;
        float f4 = f2 / 2.0f;
        this.g = f4 / this.c;
        float f5 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.n = f3 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f6 = this.d - f2;
        float fRandom = ((float) Math.random()) * f6;
        this.f = fRandom;
        sx2 sx2Var = this.h;
        float f7 = this.e;
        float f8 = -f7;
        boolean z = this.n;
        if (z) {
            f5 = f6 - fRandom;
        }
        float f9 = f8 - f5;
        if (z) {
            fRandom = f6;
        }
        sx2Var.f(f9, f, f7 + fRandom, f3);
        sx2 sx2Var2 = this.i;
        float f10 = this.f;
        float f11 = f10 + f2;
        if (!this.n) {
            f6 -= f10;
        }
        sx2Var2.f(f11, f, f6 + this.e, f3);
        if (this.n) {
            sx2 sx2Var3 = this.h;
            sx2Var3.n = -sx2Var3.g;
            sx2Var3.o = -this.e;
            sx2 sx2Var4 = this.i;
            sx2Var4.n = f2;
            sx2Var4.o = this.d;
        }
        km kmVar = this.j;
        if (kmVar != null) {
            this.a.e(kmVar);
        }
        um umVar = new um();
        q23 q23Var = umVar.c;
        float f12 = this.f + f4;
        float f13 = this.c;
        q23Var.m(f12 / f13, (-(f + (this.e * 2.0f))) / f13);
        this.k.b = umVar.c.b;
        this.j = this.a.c(umVar);
        us1 us1Var = new us1();
        us1Var.k(this.g * 1.5f, this.b / this.c);
        wg0 wg0Var = new wg0();
        wg0Var.a = us1Var;
        wg0Var.f = true;
        this.j.c(wg0Var);
        this.j.y = this;
        this.o = false;
    }

    public void g() {
        this.h.g();
        this.i.g();
        km kmVar = this.j;
        if (kmVar != null) {
            q23 q23Var = this.k;
            q23Var.a = (this.i.e / this.c) - this.g;
            kmVar.w(q23Var, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
    }
}
