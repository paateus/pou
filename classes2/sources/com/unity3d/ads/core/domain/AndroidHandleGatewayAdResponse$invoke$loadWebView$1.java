package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.adload.PreloadedWebView;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.j03;
import defpackage.lt2;
import defpackage.mh0;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.xz0;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$loadWebView$1", f = "AndroidHandleGatewayAdResponse.kt", l = {Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_EMPTY_VALUE}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class AndroidHandleGatewayAdResponse$invoke$loadWebView$1 extends lt2 implements bn0 {
    final /* synthetic */ DiagnosticEventRequestOuterClass.DiagnosticAdType $adType;
    final /* synthetic */ AdObject $eagerAdObject;
    final /* synthetic */ String $eagerBase64ImpressionConfig;
    final /* synthetic */ AdResponseOuterClass.AdResponse $response;
    final /* synthetic */ String $webViewUrl;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AndroidHandleGatewayAdResponse this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidHandleGatewayAdResponse$invoke$loadWebView$1(AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse, AdObject adObject, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, AdResponseOuterClass.AdResponse adResponse, String str, String str2, r10 r10Var) {
        super(2, r10Var);
        this.this$0 = androidHandleGatewayAdResponse;
        this.$eagerAdObject = adObject;
        this.$adType = diagnosticAdType;
        this.$response = adResponse;
        this.$eagerBase64ImpressionConfig = str;
        this.$webViewUrl = str2;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        AndroidHandleGatewayAdResponse$invoke$loadWebView$1 androidHandleGatewayAdResponse$invoke$loadWebView$1 = new AndroidHandleGatewayAdResponse$invoke$loadWebView$1(this.this$0, this.$eagerAdObject, this.$adType, this.$response, this.$eagerBase64ImpressionConfig, this.$webViewUrl, r10Var);
        androidHandleGatewayAdResponse$invoke$loadWebView$1.L$0 = obj;
        return androidHandleGatewayAdResponse$invoke$loadWebView$1;
    }

    @Override // defpackage.bn0
    public final Object invoke(WebViewContainer webViewContainer, r10 r10Var) {
        return ((AndroidHandleGatewayAdResponse$invoke$loadWebView$1) create(webViewContainer, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        WebViewBridge webViewBridge;
        AdPlayer adPlayer;
        Object objI;
        AdPlayer adPlayer2;
        Object objF = xz0.f();
        int i = this.label;
        if (i == 0) {
            n32.b(obj);
            WebViewContainer webViewContainer = (WebViewContainer) this.L$0;
            WebViewBridge webViewBridgeInvoke = this.this$0.getWebViewBridge.invoke(webViewContainer, this.this$0.adPlayerScope);
            AdPlayer adPlayerInvoke = this.this$0.getAdPlayer.invoke(webViewBridgeInvoke, webViewContainer, this.$eagerAdObject, this.$adType);
            AdObject adObjectCopy$default = AdObject.copy$default(this.$eagerAdObject, this.$eagerAdObject.getAdScope(), null, null, null, false, null, adPlayerInvoke, null, null, false, null, null, null, null, null, null, this.$eagerAdObject.getWebViewLessLoadingRequiredData(), 65470, null);
            HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.this$0.getHandleInvocationsFromAdViewer;
            ByteString adData = this.$response.getAdData();
            adData.getClass();
            String base64$default = ProtobufExtensionsKt.toBase64$default(adData, false, 1, null);
            String str = this.$eagerBase64ImpressionConfig;
            str.getClass();
            ByteString adDataRefreshToken = this.$response.getAdDataRefreshToken();
            adDataRefreshToken.getClass();
            webViewBridgeInvoke.setExposedFunctions(handleInvocationsFromAdViewer.invoke(base64$default, ProtobufExtensionsKt.toBase64$default(adDataRefreshToken, false, 1, null), str, adObjectCopy$default));
            AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = this.this$0;
            AdObject adObject = this.$eagerAdObject;
            String str2 = this.$webViewUrl;
            this.L$0 = webViewBridgeInvoke;
            this.L$1 = adPlayerInvoke;
            this.label = 1;
            if (androidHandleGatewayAdResponse.loadUrl(adObject, str2, webViewContainer, this) != objF) {
                webViewBridge = webViewBridgeInvoke;
                adPlayer = adPlayerInvoke;
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            adPlayer2 = (AdPlayer) this.L$1;
            WebViewBridge webViewBridge2 = (WebViewBridge) this.L$0;
            n32.b(obj);
            webViewBridge = webViewBridge2;
            objI = obj;
            return new PreloadedWebView(adPlayer2, webViewBridge, (LoadEvent) objI);
        }
        adPlayer = (AdPlayer) this.L$1;
        webViewBridge = (WebViewBridge) this.L$0;
        n32.b(obj);
        mh0 onLoadEvent = adPlayer.getOnLoadEvent();
        this.L$0 = webViewBridge;
        this.L$1 = adPlayer;
        this.label = 2;
        objI = rh0.I(onLoadEvent, this);
        if (objI != objF) {
            adPlayer2 = adPlayer;
            return new PreloadedWebView(adPlayer2, webViewBridge, (LoadEvent) objI);
        }
        return objF;
    }
}
