package com.unity3d.ads.adplayer.probe;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import defpackage.ax;
import defpackage.bn0;
import defpackage.bo;
import defpackage.cc1;
import defpackage.cx;
import defpackage.fn;
import defpackage.fw2;
import defpackage.h20;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import defpackage.zn;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidWebViewProbe implements WebViewProbe {
    private final Context context;
    private final h20 ioDispatcher;
    private final h20 mainDispatcher;
    private final o20 sdkScope;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$invoke$1", f = "AndroidWebViewProbe.kt", l = {37}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        int label;

        public AnonymousClass1(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWebViewProbe.this.new AnonymousClass1(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                AndroidWebViewProbe androidWebViewProbe = AndroidWebViewProbe.this;
                this.label = 1;
                if (androidWebViewProbe.runProbe(this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.probe.AndroidWebViewProbe", f = "AndroidWebViewProbe.kt", l = {88, 90, 98}, m = "runProbe")
    /* renamed from: com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00651 extends s10 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00651(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewProbe.this.runProbe(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$3", f = "AndroidWebViewProbe.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$3, reason: invalid class name */
    public static final class AnonymousClass3 extends lt2 implements bn0 {
        final /* synthetic */ double $elapsedMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(double d, r10 r10Var) {
            super(2, r10Var);
            this.$elapsedMs = d;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWebViewProbe.this.new AnonymousClass3(this.$elapsedMs, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass3) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidWebViewProbe.this.sendDiagnosticEvent, "native_webview_probe_time", fn.b(this.$elapsedMs), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$4", f = "AndroidWebViewProbe.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$4, reason: invalid class name */
    public static final class AnonymousClass4 extends lt2 implements bn0 {
        final /* synthetic */ String $reason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(String str, r10 r10Var) {
            super(2, r10Var);
            this.$reason = str;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWebViewProbe.this.new AnonymousClass4(this.$reason, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass4) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidWebViewProbe.this.sendDiagnosticEvent, "native_webview_probe_failure", (Double) null, cc1.f(xx2.a("reason", this.$reason)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            return j03.a;
        }
    }

    public AndroidWebViewProbe(Context context, SendDiagnosticEvent sendDiagnosticEvent, o20 o20Var, h20 h20Var, h20 h20Var2) {
        context.getClass();
        sendDiagnosticEvent.getClass();
        o20Var.getClass();
        h20Var.getClass();
        h20Var2.getClass();
        this.context = context;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.sdkScope = o20Var;
        this.mainDispatcher = h20Var;
        this.ioDispatcher = h20Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d8, code lost:
    
        if (defpackage.zn.g(r15, r10, r0) != r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc A[Catch: all -> 0x004e, Exception -> 0x0063, TryCatch #4 {Exception -> 0x0063, blocks: (B:28:0x005f, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7), top: B:78:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f8 A[Catch: all -> 0x004e, TryCatch #6 {all -> 0x004e, blocks: (B:21:0x0049, B:55:0x00f0, B:57:0x00f8, B:60:0x0100, B:28:0x005f, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7), top: B:77:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object runProbe(r10 r10Var) throws Throwable {
        C00651 c00651;
        long jB;
        AtomicReference atomicReference;
        WebView webView;
        AtomicReference atomicReference2;
        String message;
        h20 h20Var;
        AnonymousClass4 anonymousClass4;
        WebView webView2;
        WebView webView3;
        if (r10Var instanceof C00651) {
            c00651 = (C00651) r10Var;
            int i = c00651.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00651.label = i - Integer.MIN_VALUE;
            } else {
                c00651 = new C00651(r10Var);
            }
        }
        Object objE = c00651.result;
        Object objF = xz0.f();
        ?? r2 = c00651.label;
        WebView webView4 = null;
        try {
            try {
                if (r2 == 0) {
                    n32.b(objE);
                    final ax axVarC = cx.c(null, 1, null);
                    final AtomicReference atomicReference3 = new AtomicReference(null);
                    jB = yv2.a.b();
                    try {
                        webView = new WebView(this.context);
                        webView.getSettings().setJavaScriptEnabled(true);
                        webView.addJavascriptInterface(new Object() { // from class: com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$2$1
                            @JavascriptInterface
                            public final void onSuccess() {
                                axVarC.L(j03.a);
                            }
                        }, "WVProbe");
                        webView.setWebViewClient(new WebViewClient() { // from class: com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$2$2
                            @Override // android.webkit.WebViewClient
                            public void onReceivedError(WebView webView5, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                                webView5.getClass();
                                webResourceRequest.getClass();
                                webResourceError.getClass();
                                if (webResourceRequest.isForMainFrame()) {
                                    String string = webResourceError.getDescription().toString();
                                    atomicReference3.set(string);
                                    axVarC.A(new RuntimeException(string));
                                }
                            }

                            @Override // android.webkit.WebViewClient
                            public void onReceivedError(WebView webView5, int i2, String str, String str2) {
                                webView5.getClass();
                                str.getClass();
                                str2.getClass();
                                atomicReference3.set(str);
                                axVarC.A(new RuntimeException(str));
                            }
                        });
                    } catch (Exception e) {
                        e = e;
                        atomicReference = atomicReference3;
                        r2 = 0;
                    }
                    try {
                        webView.loadData("<html><script>if(1+1===2){WVProbe.onSuccess();}</script></html>", "text/html", "UTF-8");
                        AndroidWebViewProbe$runProbe$completed$1 androidWebViewProbe$runProbe$completed$1 = new AndroidWebViewProbe$runProbe$completed$1(axVarC, null);
                        c00651.L$0 = atomicReference3;
                        c00651.L$1 = webView;
                        c00651.J$0 = jB;
                        c00651.label = 1;
                        objE = fw2.e(5000L, androidWebViewProbe$runProbe$completed$1, c00651);
                        if (objE != objF) {
                            atomicReference2 = atomicReference3;
                            r2 = webView;
                            if (((j03) objE) == null) {
                            }
                            h20 h20Var2 = this.ioDispatcher;
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(dElapsedMillis, null);
                            c00651.L$0 = atomicReference2;
                            c00651.L$1 = r2;
                            c00651.label = 2;
                            webView3 = r2;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        atomicReference = atomicReference3;
                        r2 = webView;
                        message = (String) atomicReference.get();
                        if (message == null) {
                        }
                        h20Var = this.ioDispatcher;
                        anonymousClass4 = this.new AnonymousClass4(message, null);
                        c00651.L$0 = r2;
                        c00651.L$1 = null;
                        c00651.label = 3;
                        if (zn.g(h20Var, anonymousClass4, c00651) != objF) {
                        }
                        return objF;
                    } catch (Throwable th) {
                        th = th;
                        webView4 = webView;
                        if (webView4 != null) {
                            webView4.removeJavascriptInterface("WVProbe");
                        }
                        if (webView4 != null) {
                            webView4.destroy();
                        }
                        throw th;
                    }
                    return objF;
                }
                if (r2 == 1) {
                    jB = c00651.J$0;
                    r2 = (WebView) c00651.L$1;
                    atomicReference2 = (AtomicReference) c00651.L$0;
                    try {
                        n32.b(objE);
                        r2 = r2;
                        double dElapsedMillis = ((j03) objE) == null ? TimeExtensionsKt.elapsedMillis(yv2.a.a(jB)) : -1.0d;
                        h20 h20Var22 = this.ioDispatcher;
                        AnonymousClass3 anonymousClass32 = new AnonymousClass3(dElapsedMillis, null);
                        c00651.L$0 = atomicReference2;
                        c00651.L$1 = r2;
                        c00651.label = 2;
                        webView3 = r2;
                    } catch (Exception e3) {
                        e = e3;
                        atomicReference = atomicReference2;
                        message = (String) atomicReference.get();
                        if (message == null && (message = e.getMessage()) == null) {
                            message = "unknown";
                        }
                        h20Var = this.ioDispatcher;
                        anonymousClass4 = this.new AnonymousClass4(message, null);
                        c00651.L$0 = r2;
                        c00651.L$1 = null;
                        c00651.label = 3;
                        if (zn.g(h20Var, anonymousClass4, c00651) != objF) {
                            webView2 = r2;
                            if (webView2 != null) {
                            }
                            if (webView2 != null) {
                            }
                            return j03.a;
                        }
                        return objF;
                    }
                } else if (r2 == 2) {
                    r2 = (WebView) c00651.L$1;
                    atomicReference = (AtomicReference) c00651.L$0;
                    try {
                        n32.b(objE);
                        webView3 = r2;
                        if (webView3 != null) {
                            webView3.removeJavascriptInterface("WVProbe");
                        }
                        if (webView3 != null) {
                            webView3.destroy();
                        }
                    } catch (Exception e4) {
                        e = e4;
                        message = (String) atomicReference.get();
                        if (message == null) {
                            message = "unknown";
                        }
                        h20Var = this.ioDispatcher;
                        anonymousClass4 = this.new AnonymousClass4(message, null);
                        c00651.L$0 = r2;
                        c00651.L$1 = null;
                        c00651.label = 3;
                        if (zn.g(h20Var, anonymousClass4, c00651) != objF) {
                        }
                        return objF;
                    }
                } else {
                    if (r2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    webView2 = (WebView) c00651.L$0;
                    n32.b(objE);
                    if (webView2 != null) {
                        webView2.removeJavascriptInterface("WVProbe");
                    }
                    if (webView2 != null) {
                        webView2.destroy();
                    }
                }
                return j03.a;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            webView4 = r2;
        }
    }

    @Override // com.unity3d.ads.adplayer.probe.WebViewProbe
    public void invoke() {
        bo.d(this.sdkScope, this.mainDispatcher, null, new AnonymousClass1(null), 2, null);
    }
}
