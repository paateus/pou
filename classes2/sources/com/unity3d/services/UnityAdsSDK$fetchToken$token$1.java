package com.unity3d.services;

import com.unity3d.ads.core.domain.GetHeaderBiddingToken;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.services.UnityAdsSDK$fetchToken$token$1", f = "UnityAdsSDK.kt", l = {Sdk.SDKError.Reason.PLACEMENT_AD_TYPE_MISMATCH_VALUE}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class UnityAdsSDK$fetchToken$token$1 extends lt2 implements bn0 {
    final /* synthetic */ g81 $getHeaderBiddingToken$delegate;
    final /* synthetic */ g81 $tokenNumberProvider$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityAdsSDK$fetchToken$token$1(g81 g81Var, g81 g81Var2, r10 r10Var) {
        super(2, r10Var);
        this.$getHeaderBiddingToken$delegate = g81Var;
        this.$tokenNumberProvider$delegate = g81Var2;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new UnityAdsSDK$fetchToken$token$1(this.$getHeaderBiddingToken$delegate, this.$tokenNumberProvider$delegate, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((UnityAdsSDK$fetchToken$token$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = xz0.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        GetHeaderBiddingToken getHeaderBiddingTokenFetchToken$lambda$14 = UnityAdsSDK.fetchToken$lambda$14(this.$getHeaderBiddingToken$delegate);
        int iInvoke = UnityAdsSDK.fetchToken$lambda$13(this.$tokenNumberProvider$delegate).invoke();
        this.label = 1;
        Object objInvoke$default = GetHeaderBiddingToken.DefaultImpls.invoke$default(getHeaderBiddingTokenFetchToken$lambda$14, iInvoke, null, this, 2, null);
        return objInvoke$default == objF ? objF : objInvoke$default;
    }
}
