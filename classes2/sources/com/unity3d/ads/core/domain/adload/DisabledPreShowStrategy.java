package com.unity3d.ads.core.domain.adload;

import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase;
import com.unity3d.ads.core.domain.adload.WebViewContainerResult;
import defpackage.bn0;
import defpackage.j03;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xz0;
import gatewayprotocol.v1.AdResponseOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class DisabledPreShowStrategy implements PreShowWebViewStrategy {
    private final AndroidGetWebViewContainerUseCase getWebViewContainer;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.adload.DisabledPreShowStrategy", f = "DisabledPreShowStrategy.kt", l = {18}, m = "acquireForShow")
    /* renamed from: com.unity3d.ads.core.domain.adload.DisabledPreShowStrategy$acquireForShow$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisabledPreShowStrategy.this.acquireForShow(null, null, this);
        }
    }

    public DisabledPreShowStrategy(AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase) {
        androidGetWebViewContainerUseCase.getClass();
        this.getWebViewContainer = androidGetWebViewContainerUseCase;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object acquireForShow(o20 o20Var, AdObject adObject, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objInvoke = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(objInvoke);
            AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase = this.getWebViewContainer;
            anonymousClass1.label = 1;
            objInvoke = androidGetWebViewContainerUseCase.invoke(o20Var, adObject, anonymousClass1);
            if (objInvoke == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objInvoke);
        }
        return new WebViewContainerResult.OnDemand((AndroidWebViewContainer) objInvoke);
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onAdExpired(AdObject adObject, r10 r10Var) {
        return j03.a;
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onLoadSuccess(AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, o20 o20Var, bn0 bn0Var, r10 r10Var) {
        return j03.a;
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onShowComplete(AdObject adObject, r10 r10Var) {
        return j03.a;
    }
}
