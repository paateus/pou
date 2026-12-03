package com.unity3d.ads.core.utils;

import com.unity3d.ads.core.data.model.exception.ExposureException;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import defpackage.l32;
import defpackage.n32;
import defpackage.r10;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ContinuationFromCallback extends WebViewCallback {
    private final r10 continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinuationFromCallback(r10 r10Var) {
        super("", 0);
        r10Var.getClass();
        this.continuation = r10Var;
    }

    @Override // com.unity3d.services.core.webview.bridge.WebViewCallback
    public void error(Enum<?> r4, Object... objArr) {
        objArr.getClass();
        r10 r10Var = this.continuation;
        l32.a aVar = l32.b;
        r10Var.resumeWith(l32.b(n32.a(new ExposureException("Invocation failed with: " + r4, objArr))));
    }

    @Override // com.unity3d.services.core.webview.bridge.WebViewCallback
    public void invoke(Object... objArr) {
        objArr.getClass();
        this.continuation.resumeWith(l32.b(objArr));
    }
}
