package ads_mobile_sdk;

import defpackage.hc4;
import defpackage.ng1;
import defpackage.x84;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rq2 implements defpackage.wd3 {
    public final x84 a;
    public final o20 b;
    public final j53 c;
    public final ex0 d;
    public final AtomicBoolean e;
    public final ng1 f;
    public b21 g;
    public final boolean h;

    public rq2(x84 x84Var, o20 o20Var, j53 j53Var, ex0 ex0Var, g83 g83Var) {
        x84Var.getClass();
        o20Var.getClass();
        j53Var.getClass();
        ex0Var.getClass();
        g83Var.getClass();
        this.a = x84Var;
        this.b = o20Var;
        this.c = j53Var;
        this.d = ex0Var;
        boolean z = false;
        this.e = new AtomicBoolean(false);
        this.f = tg1.b(false, 1, (Object) null);
        if (ex0Var.H() && vj2.g(new j53[]{j53.h, j53.j, j53.k, j53.e}).contains(j53Var)) {
            z = true;
        }
        this.h = z;
    }

    @Override // defpackage.wd3
    public final j03 e() {
        long jW;
        if (!this.h) {
            return j03.a;
        }
        int iOrdinal = this.c.ordinal();
        if (iOrdinal == 1) {
            ex0 ex0Var = this.d;
            ex0Var.getClass();
            a aVar = s80.b;
            jW = ((s80) ex0Var.a("gads:app_open_ad_close_timeout", hc4.a(3, defpackage.w80.f, "gads:app_open_ad_close_timeout", "key"), yr.j)).W();
        } else if (iOrdinal == 4) {
            ex0 ex0Var2 = this.d;
            ex0Var2.getClass();
            a aVar2 = s80.b;
            jW = ((s80) ex0Var2.a("gads:interstitial_ad_close_timeout", hc4.a(3, defpackage.w80.f, "gads:interstitial_ad_close_timeout", "key"), yr.j)).W();
        } else if (iOrdinal == 6) {
            ex0 ex0Var3 = this.d;
            ex0Var3.getClass();
            a aVar3 = s80.b;
            jW = ((s80) ex0Var3.a("gads:rewarded_ad_close_timeout", hc4.a(3, defpackage.w80.f, "gads:rewarded_ad_close_timeout", "key"), yr.j)).W();
        } else if (iOrdinal != 7) {
            jW = s80.b.c();
        } else {
            ex0 ex0Var4 = this.d;
            ex0Var4.getClass();
            a aVar4 = s80.b;
            jW = ((s80) ex0Var4.a("gads:rewarded_interstitial_ad_close_timeout", hc4.a(3, defpackage.w80.f, "gads:rewarded_interstitial_ad_close_timeout", "key"), yr.j)).W();
        }
        if (s80.M(jW)) {
            o20 o20Var = this.b;
            qq2 qq2Var = new qq2(jW, this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(qq2Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(r10 r10Var) {
        nq2 nq2Var;
        ng1 ng1Var;
        if (r10Var instanceof nq2) {
            nq2Var = (nq2) r10Var;
            int i = nq2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                nq2Var.e = i - Integer.MIN_VALUE;
            } else {
                nq2Var = new nq2(this, r10Var);
            }
        }
        Object obj = nq2Var.c;
        Object objF = xz0.f();
        int i2 = nq2Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (!this.h) {
                    return j03.a;
                }
                if (this.e.compareAndSet(false, true)) {
                    ng1Var = this.f;
                    nq2Var.a = this;
                    nq2Var.b = ng1Var;
                    nq2Var.e = 1;
                    if (ng1Var.c(null, nq2Var) == objF) {
                        return objF;
                    }
                }
                return j03.a;
            }
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = nq2Var.b;
            rq2 rq2Var = nq2Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = rq2Var;
            b21 b21Var = this.g;
            if (b21Var != null) {
                a.a(b21Var, (CancellationException) null, 1, (Object) null);
            }
            this.g = null;
            j03 j03Var = j03.a;
            ng1Var.b(null);
            o20 o20Var = this.b;
            oq2 oq2Var = new oq2(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(oq2Var, null), 2, (Object) null);
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
