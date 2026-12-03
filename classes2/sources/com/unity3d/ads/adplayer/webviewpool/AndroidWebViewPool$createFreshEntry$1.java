package com.unity3d.ads.adplayer.webviewpool;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", l = {Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE}, m = "createFreshEntry$suspendImpl")
/* loaded from: /content/classes2.dex */
public final class AndroidWebViewPool$createFreshEntry$1 extends s10 {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidWebViewPool this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidWebViewPool$createFreshEntry$1(AndroidWebViewPool androidWebViewPool, r10 r10Var) {
        super(r10Var);
        this.this$0 = androidWebViewPool;
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AndroidWebViewPool.createFreshEntry$suspendImpl(this.this$0, this);
    }
}
