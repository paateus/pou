package com.unity3d.ads.adplayer;

import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.model.ErrorReason;
import com.unity3d.ads.adplayer.model.WebViewClientError;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.GetCachedAsset;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ViewExtensionsKt;
import defpackage.ax;
import defpackage.bq2;
import defpackage.bw;
import defpackage.cc1;
import defpackage.cx;
import defpackage.d50;
import defpackage.dc1;
import defpackage.dq2;
import defpackage.es2;
import defpackage.l32;
import defpackage.mg1;
import defpackage.n32;
import defpackage.o50;
import defpackage.rh0;
import defpackage.tv;
import defpackage.vz0;
import defpackage.xx2;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidWebViewClient extends WebViewClientCompat {
    public static final String BLANK_PAGE = "about:blank";
    public static final Companion Companion = new Companion(null);
    private final mg1 _isRenderProcessGone;
    private final ax _onLoadFinished;
    private final GetCachedAsset getCachedAsset;
    private final bq2 isRenderProcessGone;
    private final mg1 loadErrors;
    private final o50 onLoadFinished;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final mg1 webviewType;

    public AndroidWebViewClient(GetCachedAsset getCachedAsset, SendDiagnosticEvent sendDiagnosticEvent) {
        getCachedAsset.getClass();
        sendDiagnosticEvent.getClass();
        this.getCachedAsset = getCachedAsset;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.loadErrors = dq2.a(tv.l());
        ax axVarC = cx.c(null, 1, null);
        this._onLoadFinished = axVarC;
        this.onLoadFinished = axVarC;
        mg1 mg1VarA = dq2.a(Boolean.FALSE);
        this._isRenderProcessGone = mg1VarA;
        this.isRenderProcessGone = rh0.b(mg1VarA);
        this.webviewType = dq2.a("");
    }

    public final o50 getOnLoadFinished() {
        return this.onLoadFinished;
    }

    public final bq2 isRenderProcessGone() {
        return this.isRenderProcessGone;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPageFinished(WebView webView, String str) {
        String str2;
        webView.getClass();
        str.getClass();
        if (vz0.a(str, BLANK_PAGE)) {
            mg1 mg1Var = this.loadErrors;
            while (true) {
                Object value = mg1Var.getValue();
                str2 = str;
                if (mg1Var.a(value, bw.j0((List) value, new WebViewClientError(str2, ErrorReason.REASON_WEB_BLANK, null, 4, null)))) {
                    break;
                } else {
                    str = str2;
                }
            }
        } else {
            str2 = str;
        }
        super/*android.webkit.WebViewClient*/.onPageFinished(webView, str2);
        this._onLoadFinished.L(this.loadErrors.getValue());
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Object value;
        webView.getClass();
        renderProcessGoneDetail.getClass();
        ViewExtensionsKt.removeViewFromParent(webView);
        webView.destroy();
        this._isRenderProcessGone.setValue(Boolean.TRUE);
        if (this._onLoadFinished.b()) {
            return true;
        }
        mg1 mg1Var = this.loadErrors;
        do {
            value = mg1Var.getValue();
        } while (!mg1Var.a(value, bw.j0((List) value, new WebViewClientError(String.valueOf(webView.getUrl()), ErrorReason.REASON_WEBVIEW_RENDER_PROCESS_GONE, null, 4, null))));
        this._onLoadFinished.L(this.loadErrors.getValue());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Map mapI;
        Object objB;
        webView.getClass();
        webResourceRequest.getClass();
        Uri url = webResourceRequest.getUrl();
        try {
            if (url == null) {
                return super/*android.webkit.WebViewClient*/.shouldInterceptRequest(webView, webResourceRequest);
            }
            try {
                l32.a aVar = l32.b;
                objB = l32.b(url.getQueryParameter("webviewType"));
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                objB = l32.b(n32.a(th));
            }
            if (l32.g(objB)) {
                objB = null;
            }
            String str = (String) objB;
            if (str != null && !es2.f0(str)) {
                this.webviewType.setValue(str);
            }
            if (vz0.a(url.getLastPathSegment(), "favicon.ico")) {
                return new WebResourceResponse("image/png", null, null);
            }
            GetCachedAsset getCachedAsset = this.getCachedAsset;
            Uri url2 = webResourceRequest.getUrl();
            url2.getClass();
            return getCachedAsset.invoke(url2, (String) this.webviewType.getValue());
        } catch (Throwable th2) {
            String message = th2.getMessage();
            if (message == null || (mapI = cc1.f(xx2.a("reason", message))) == null) {
                mapI = dc1.i();
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "webview_could_not_handle_intercepted_url", (Double) null, mapI, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            return super/*android.webkit.WebViewClient*/.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }
}
