package com.google.android.libraries.ads.mobile.sdk.nativead;

import ads_mobile_sdk.ck1;
import ads_mobile_sdk.l12;
import ads_mobile_sdk.nc0;
import ads_mobile_sdk.pm1;
import ads_mobile_sdk.q02;
import ads_mobile_sdk.qx2;
import ads_mobile_sdk.rx2;
import ads_mobile_sdk.vz1;
import ads_mobile_sdk.wz1;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdLoadResult;
import defpackage.fx3;
import defpackage.iq3;
import defpackage.p04;
import defpackage.sd4;
import defpackage.y74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a extends lt2 implements bn0 {
    public int t;
    public /* synthetic */ Object u;

    public a(r10 r10Var) {
        super(2, r10Var);
    }

    public final r10 create(Object obj, r10 r10Var) {
        a aVar = new a(r10Var);
        aVar.u = obj;
        return aVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        a aVar = new a((r10) obj2);
        aVar.u = (y74) obj;
        return aVar.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) throws ok1 {
        Object objF = xz0.f();
        int i = this.t;
        if (i == 0) {
            n32.b(obj);
            y74 y74Var = (y74) this.u;
            if (y74Var instanceof qx2) {
                return new NativeAdLoadResult.Failure(((qx2) y74Var).a);
            }
            if (!(y74Var instanceof rx2)) {
                iq3.a();
                return null;
            }
            sd4 sd4Var = (sd4) ((rx2) y74Var).a;
            if (sd4Var instanceof wz1) {
                InternalNativeAd internalNativeAd = ((wz1) sd4Var).a;
                internalNativeAd.getClass();
                q02 q02Var = internalNativeAd.k().b;
                int i2 = q02Var == null ? -1 : fx3.a[q02Var.ordinal()];
                return i2 != 1 ? i2 != 2 ? new NativeAdLoadResult.Failure(new LoadAdError(LoadAdError.ErrorCode.b, "Invalid native ad response.", null)) : new NativeAdLoadResult.CustomNativeAdSuccess(new nc0(internalNativeAd)) : new NativeAdLoadResult.NativeAdSuccess(new l12(internalNativeAd));
            }
            if (!(sd4Var instanceof vz1)) {
                iq3.a();
                return null;
            }
            p04 p04Var = pm1.b;
            ck1 ck1Var = ((vz1) sd4Var).a;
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
        return (NativeAdLoadResult) obj;
    }
}
