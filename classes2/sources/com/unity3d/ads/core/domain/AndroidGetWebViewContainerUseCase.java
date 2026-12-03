package com.unity3d.ads.core.domain;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import defpackage.bn0;
import defpackage.h20;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;
import defpackage.zn;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidGetWebViewContainerUseCase implements GetWebViewContainerUseCase {
    private final Context context;
    private final h20 defaultDispatcher;
    private final GetCachedAsset getCachedAsset;
    private final h20 mainDispatcher;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase$invoke$2", f = "AndroidGetWebViewContainerUseCase.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ o20 $adPlayerScope;
        final /* synthetic */ AndroidWebViewClient $newWebViewClient;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AndroidWebViewClient androidWebViewClient, o20 o20Var, AdObject adObject, r10 r10Var) {
            super(2, r10Var);
            this.$newWebViewClient = androidWebViewClient;
            this.$adPlayerScope = o20Var;
            this.$adObject = adObject;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidGetWebViewContainerUseCase.this.new AnonymousClass2(this.$newWebViewClient, this.$adPlayerScope, this.$adObject, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            WebView webView = new WebView(AndroidGetWebViewContainerUseCase.this.context);
            WebViewClientCompat webViewClientCompat = this.$newWebViewClient;
            WebSettings settings = webView.getSettings();
            settings.setAllowFileAccess(false);
            settings.setBlockNetworkImage(false);
            settings.setBlockNetworkLoads(false);
            settings.setBuiltInZoomControls(false);
            settings.setCacheMode(-1);
            settings.setDatabaseEnabled(false);
            settings.setDisplayZoomControls(false);
            settings.setDomStorageEnabled(false);
            settings.setGeolocationEnabled(false);
            settings.setJavaScriptCanOpenWindowsAutomatically(false);
            settings.setJavaScriptEnabled(true);
            settings.setLoadWithOverviewMode(false);
            settings.setLoadsImagesAutomatically(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setMixedContentMode(1);
            settings.setNeedInitialFocus(true);
            settings.setSupportMultipleWindows(false);
            settings.setSupportZoom(false);
            settings.setUseWideViewPort(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            webView.setWebViewClient(webViewClientCompat);
            webView.setHorizontalScrollBarEnabled(false);
            webView.setVerticalScrollBarEnabled(false);
            webView.setInitialScale(0);
            webView.setBackgroundColor(0);
            webView.setBackgroundResource(0);
            return new AndroidWebViewContainer(webView, this.$newWebViewClient, AndroidGetWebViewContainerUseCase.this.sendWebViewClientErrorDiagnostics, AndroidGetWebViewContainerUseCase.this.mainDispatcher, AndroidGetWebViewContainerUseCase.this.defaultDispatcher, this.$adPlayerScope, AndroidGetWebViewContainerUseCase.this.context, this.$adObject, AndroidGetWebViewContainerUseCase.this.sendDiagnosticEvent, false, 512, null);
        }
    }

    public AndroidGetWebViewContainerUseCase(Context context, GetCachedAsset getCachedAsset, SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics, h20 h20Var, h20 h20Var2, SendDiagnosticEvent sendDiagnosticEvent) {
        context.getClass();
        getCachedAsset.getClass();
        sendWebViewClientErrorDiagnostics.getClass();
        h20Var.getClass();
        h20Var2.getClass();
        sendDiagnosticEvent.getClass();
        this.context = context;
        this.getCachedAsset = getCachedAsset;
        this.sendWebViewClientErrorDiagnostics = sendWebViewClientErrorDiagnostics;
        this.mainDispatcher = h20Var;
        this.defaultDispatcher = h20Var2;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    @Override // com.unity3d.ads.core.domain.GetWebViewContainerUseCase
    public Object invoke(o20 o20Var, AdObject adObject, r10 r10Var) {
        return zn.g(this.mainDispatcher, new AnonymousClass2(new AndroidWebViewClient(this.getCachedAsset, this.sendDiagnosticEvent), o20Var, adObject, null), r10Var);
    }
}
