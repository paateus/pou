package com.vungle.ads;

import com.iab.omid.library.vungle.d;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.d50;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class WebViewRenderProcessUnresponsive extends VungleError {
    public WebViewRenderProcessUnresponsive(String str) {
        super(Sdk.SDKError.Reason.WEBVIEW_ERROR, d.a("WebRenderProcessUnresponsive: ", str), null);
    }

    public /* synthetic */ WebViewRenderProcessUnresponsive(String str, int i, d50 d50Var) {
        this((i & 1) != 0 ? null : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebViewRenderProcessUnresponsive() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
