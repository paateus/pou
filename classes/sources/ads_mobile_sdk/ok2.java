package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import defpackage.ja4;
import defpackage.z94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ok2 implements defpackage.bx3, defpackage.hp3 {
    public final al2 a;
    public final im2 b;
    public final BaseRequest c;
    public final j53 d;
    public final int e;
    public final z94 f;
    public final defpackage.cj3 g;
    public om2 h;

    public ok2(al2 al2Var, im2 im2Var, BaseRequest baseRequest, j53 j53Var, int i, z94 z94Var, defpackage.cj3 cj3Var) {
        al2Var.getClass();
        im2Var.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        z94Var.getClass();
        cj3Var.getClass();
        this.a = al2Var;
        this.b = im2Var;
        this.c = baseRequest;
        this.d = j53Var;
        this.e = i;
        this.f = z94Var;
        this.g = cj3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(i01 i01Var, ResponseInfo responseInfo, r10 r10Var) {
        nk2 nk2Var;
        AdRequest adRequest;
        if (r10Var instanceof nk2) {
            nk2Var = (nk2) r10Var;
            int i = nk2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                nk2Var.d = i - Integer.MIN_VALUE;
            } else {
                nk2Var = new nk2(this, r10Var);
            }
        }
        Object objB = nk2Var.b;
        Object objF = xz0.f();
        int i2 = nk2Var.d;
        if (i2 == 0) {
            n32.b(objB);
            om2 om2Var = this.h;
            if (om2Var != null) {
                im2 im2Var = this.b;
                nk2Var.a = this;
                nk2Var.d = 1;
                im2Var.getClass();
                objB = im2.b(im2Var, om2Var, (r10) nk2Var);
                if (objB == objF) {
                    return objF;
                }
            }
            BaseRequest baseRequest = this.c;
            adRequest = !(baseRequest instanceof AdRequest) ? (AdRequest) baseRequest : null;
            if (adRequest != null) {
                this.a.a(adRequest, this.d, this.e, (om2) null);
            }
            return j03.a;
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = nk2Var.a;
        n32.b(objB);
        ja4 ja4Var = (ja4) objB;
        if (ja4Var instanceof i01) {
            z94 z94Var = this.f;
            Throwable thB = ((i01) ja4Var).b();
            if (thB == null) {
                thB = new Exception(ja4Var.toString());
            }
            ((as3) z94Var).a("Failed to evict cached ad upon load/render failure", thB);
        }
        BaseRequest baseRequest2 = this.c;
        if (!(baseRequest2 instanceof AdRequest)) {
        }
        if (adRequest != null) {
        }
        return j03.a;
    }

    @Override // defpackage.bx3
    public final Object a(ec3 ec3Var, i2 i2Var, ResponseInfo responseInfo, r10 r10Var) {
        if (ec3Var.c && this.g.f()) {
            return j03.a;
        }
        BaseRequest baseRequest = this.c;
        AdRequest adRequest = baseRequest instanceof AdRequest ? (AdRequest) baseRequest : null;
        if (adRequest != null) {
            this.a.a(adRequest, this.d, this.e, (om2) null);
        }
        return j03.a;
    }

    @Override // defpackage.hp3
    public final Object a(ec3 ec3Var, r10 r10Var) {
        if (ec3Var.c) {
            this.h = ec3Var.d;
        }
        return j03.a;
    }
}
