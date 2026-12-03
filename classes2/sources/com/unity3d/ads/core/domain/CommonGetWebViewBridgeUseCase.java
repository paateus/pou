package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.CommonWebViewBridge;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.log.Logger;
import defpackage.c70;
import defpackage.d50;
import defpackage.h20;
import defpackage.o20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CommonGetWebViewBridgeUseCase implements GetWebViewBridgeUseCase {
    private final h20 dispatcher;
    private final Logger logger;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public CommonGetWebViewBridgeUseCase(h20 h20Var, SendDiagnosticEvent sendDiagnosticEvent, Logger logger) {
        h20Var.getClass();
        sendDiagnosticEvent.getClass();
        logger.getClass();
        this.dispatcher = h20Var;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
    }

    @Override // com.unity3d.ads.core.domain.GetWebViewBridgeUseCase
    public WebViewBridge invoke(WebViewContainer webViewContainer, o20 o20Var) {
        webViewContainer.getClass();
        o20Var.getClass();
        return new CommonWebViewBridge(this.dispatcher, webViewContainer, o20Var, this.sendDiagnosticEvent, this.logger);
    }

    public /* synthetic */ CommonGetWebViewBridgeUseCase(h20 h20Var, SendDiagnosticEvent sendDiagnosticEvent, Logger logger, int i, d50 d50Var) {
        this((i & 1) != 0 ? c70.a() : h20Var, sendDiagnosticEvent, logger);
    }
}
