package com.google.android.libraries.ads.mobile.sdk.nativead;

import ads_mobile_sdk.ck1;
import ads_mobile_sdk.pm1;
import ads_mobile_sdk.vz1;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdLoadResult;
import defpackage.p04;
import defpackage.sd4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f extends lt2 implements bn0 {
    public int t;
    public final /* synthetic */ sd4 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(sd4 sd4Var, r10 r10Var) {
        super(2, r10Var);
        this.u = sd4Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new f(this.u, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new f(this.u, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.t;
        if (i == 0) {
            n32.b(obj);
            p04 p04Var = pm1.b;
            ck1 ck1Var = ((vz1) this.u).a;
            this.t = 1;
            obj = p04Var.a(ck1Var, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return new NativeAdLoadResult.BannerAdSuccess(((NativeAdLoadResult.BannerAdSuccess) obj).a());
    }
}
