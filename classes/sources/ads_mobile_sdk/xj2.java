package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.cn1;
import defpackage.ja4;
import defpackage.z94;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xj2 implements defpackage.wd3 {
    public final ec3 a;
    public final im2 b;
    public final al2 c;
    public final BaseRequest d;
    public final j53 e;
    public final Optional f;
    public final defpackage.cj3 g;
    public final z94 h;
    public final AtomicBoolean i;

    public xj2(ec3 ec3Var, im2 im2Var, al2 al2Var, BaseRequest baseRequest, j53 j53Var, Optional optional, defpackage.cj3 cj3Var, z94 z94Var) {
        ec3Var.getClass();
        im2Var.getClass();
        al2Var.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        optional.getClass();
        cj3Var.getClass();
        z94Var.getClass();
        this.a = ec3Var;
        this.b = im2Var;
        this.c = al2Var;
        this.d = baseRequest;
        this.e = j53Var;
        this.f = optional;
        this.g = cj3Var;
        this.h = z94Var;
        this.i = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        vj2 vj2Var;
        om2 om2Var;
        if (r10Var instanceof vj2) {
            vj2Var = (vj2) r10Var;
            int i = vj2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                vj2Var.d = i - Integer.MIN_VALUE;
            } else {
                vj2Var = new vj2(this, r10Var);
            }
        }
        Object objA = vj2Var.b;
        Object objF = xz0.f();
        int i2 = vj2Var.d;
        if (i2 == 0) {
            n32.b(objA);
            if (this.g.f() && this.a.c && !this.i.get() && (om2Var = this.a.d) != null) {
                im2 im2Var = this.b;
                vj2Var.a = this;
                vj2Var.d = 1;
                im2Var.getClass();
                objA = im2.a(im2Var, om2Var, (r10) vj2Var);
                if (objA == objF) {
                    return objF;
                }
            }
            return j03.a;
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = vj2Var.a;
        n32.b(objA);
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof i01) {
            z94 z94Var = this.h;
            Throwable thB = ((i01) ja4Var).b();
            if (thB == null) {
                thB = new Exception(ja4Var.toString());
            }
            ((as3) z94Var).a("Cache status reset failure on ad destroyed", thB);
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(r10 r10Var) {
        wj2 wj2Var;
        om2 om2Var;
        if (r10Var instanceof wj2) {
            wj2Var = (wj2) r10Var;
            int i = wj2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wj2Var.d = i - Integer.MIN_VALUE;
            } else {
                wj2Var = new wj2(this, r10Var);
            }
        }
        Object objB = wj2Var.b;
        Object objF = xz0.f();
        int i2 = wj2Var.d;
        if (i2 == 0) {
            n32.b(objB);
            if (this.g.f() && this.a.c && this.i.compareAndSet(false, true) && (om2Var = this.a.d) != null) {
                im2 im2Var = this.b;
                wj2Var.a = this;
                wj2Var.d = 1;
                im2Var.getClass();
                objB = im2.b(im2Var, om2Var, (r10) wj2Var);
                if (objB == objF) {
                    return objF;
                }
            }
            return j03.a;
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = wj2Var.a;
        n32.b(objB);
        ja4 ja4Var = (ja4) objB;
        if (ja4Var instanceof i01) {
            z94 z94Var = this.h;
            Throwable thB = ((i01) ja4Var).b();
            if (thB == null) {
                thB = new Exception(ja4Var.toString());
            }
            ((as3) z94Var).a("Cache eviction failure on impression", thB);
        } else {
            BaseRequest baseRequest = this.d;
            AdRequest adRequest = baseRequest instanceof AdRequest ? (AdRequest) baseRequest : null;
            if (adRequest != null) {
                this.c.a(adRequest, this.e, ((Number) cn1.a(this.f, 1)).intValue(), (om2) null);
            }
        }
        return j03.a;
    }
}
