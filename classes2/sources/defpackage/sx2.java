package defpackage;

import android.graphics.Bitmap;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class sx2 extends bo0 {
    public ua3 i;
    public float j;
    public float k;
    public km l;
    public q23 m;
    public float n;
    public float o;
    public float p;

    public sx2(Bitmap bitmap, ua3 ua3Var, float f) {
        super(bitmap, false);
        this.i = ua3Var;
        this.j = f;
        this.h = 45.0f;
        this.m = new q23(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public void e() {
        km kmVar = this.l;
        if (kmVar != null) {
            this.i.e(kmVar);
            this.l = null;
        }
    }

    public void f(float f, float f2, float f3, float f4) {
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.p = f4;
        this.k = f3 / 2.0f;
        km kmVar = this.l;
        if (kmVar != null) {
            this.i.e(kmVar);
        }
        um umVar = new um();
        umVar.a = f4 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? vm.KINEMATIC : vm.STATIC;
        q23 q23Var = umVar.c;
        float f5 = f + this.k;
        float f6 = this.j;
        q23Var.m(f5 / f6, (-(f2 + 2.25f)) / f6);
        this.m.b = umVar.c.b;
        this.l = this.i.c(umVar);
        us1 us1Var = new us1();
        float f7 = this.k;
        float f8 = this.j;
        us1Var.k(f7 / f8, 2.25f / f8);
        wg0 wg0Var = new wg0();
        wg0Var.a = us1Var;
        wg0Var.e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        wg0Var.c = 0.1f;
        this.l.c(wg0Var);
        this.l.y = this;
    }

    public void g() {
        km kmVar = this.l;
        if (kmVar != null) {
            float f = this.e + this.p;
            this.e = f;
            q23 q23Var = this.m;
            q23Var.a = (f + this.k) / this.j;
            kmVar.w(q23Var, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f2 = this.e;
            if (f2 < this.n || f2 > this.o) {
                this.p = -this.p;
            }
        }
    }
}
