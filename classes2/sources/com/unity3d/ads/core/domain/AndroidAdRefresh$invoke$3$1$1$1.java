package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.data.model.AdRefreshState;
import defpackage.b21;
import defpackage.bn0;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o50;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3$1$1$1", f = "AndroidAdRefresh.kt", l = {}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class AndroidAdRefresh$invoke$3$1$1$1 extends lt2 implements bn0 {
    final /* synthetic */ AdObject $adObject;
    final /* synthetic */ o50 $refreshTask;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidAdRefresh$invoke$3$1$1$1(o50 o50Var, AdObject adObject, r10 r10Var) {
        super(2, r10Var);
        this.$refreshTask = o50Var;
        this.$adObject = adObject;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new AndroidAdRefresh$invoke$3$1$1$1(this.$refreshTask, this.$adObject, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(AdObjectState adObjectState, r10 r10Var) {
        return ((AndroidAdRefresh$invoke$3$1$1$1) create(adObjectState, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        xz0.f();
        if (this.label != 0) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        b21.a.a(this.$refreshTask, null, 1, null);
        AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData = this.$adObject.getWebViewLessLoadingRequiredData();
        if (webViewLessLoadingRequiredData != null) {
            webViewLessLoadingRequiredData.setAdRefreshState(AdRefreshState.REUSE_DURING_RELOAD);
        }
        return j03.a;
    }
}
