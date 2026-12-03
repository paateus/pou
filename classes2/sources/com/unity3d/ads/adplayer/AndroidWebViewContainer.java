package com.unity3d.ads.adplayer;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.model.ErrorReason;
import com.unity3d.ads.adplayer.model.WebViewBridgeInterface;
import com.unity3d.ads.adplayer.model.WebViewClientError;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.SendWebViewClientErrorDiagnostics;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.a20;
import defpackage.b21;
import defpackage.bn0;
import defpackage.bo;
import defpackage.bq2;
import defpackage.d50;
import defpackage.dq2;
import defpackage.h20;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.m20;
import defpackage.mg1;
import defpackage.mh0;
import defpackage.n32;
import defpackage.nh0;
import defpackage.o20;
import defpackage.o50;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.rk1;
import defpackage.s10;
import defpackage.sv;
import defpackage.tg1;
import defpackage.tr2;
import defpackage.wr2;
import defpackage.xz0;
import defpackage.zn;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidWebViewContainer implements WebViewContainer {
    private static final String JS_CLOSING_PARENTHESES = ")";
    private static final String JS_INSTRUCTION = "javascript:window.nativebridge.";
    private static final String JS_OPENING_PARENTHESES = "(";
    private static final String JS_SEMICOLON = ";";
    private final mg1 _lastInputEvent;
    private final AdObject adObject;
    private final Context context;
    private final bq2 isRenderProcessGone;
    private final bq2 lastInputEvent;
    private final boolean ownsWebViewLifecycle;
    private final o20 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics;
    private final WebView webView;
    private final AndroidWebViewClient webViewClient;
    public static final Companion Companion = new Companion(null);
    private static final StringBuilder SHARED_STRING_BUILDER = new StringBuilder(CodedOutputStream.DEFAULT_BUFFER_SIZE);
    private static final ng1 SHARED_STRING_MUTEX = tg1.b(false, 1, null);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer", f = "AndroidWebViewContainer.kt", l = {163}, m = "addJavascriptInterface")
    /* renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$addJavascriptInterface$1, reason: invalid class name */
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
            return AndroidWebViewContainer.this.addJavascriptInterface(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$addJavascriptInterface$2", f = "AndroidWebViewContainer.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$addJavascriptInterface$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00462 extends lt2 implements bn0 {
        final /* synthetic */ String $name;
        final /* synthetic */ WebViewBridge $webViewBridgeInterface;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00462(String str, WebViewBridge webViewBridge, r10 r10Var) {
            super(2, r10Var);
            this.$name = str;
            this.$webViewBridgeInterface = webViewBridge;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWebViewContainer.this.new C00462(this.$name, this.$webViewBridgeInterface, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00462) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            final WebViewBridge webViewBridge = this.$webViewBridgeInterface;
            AndroidWebViewContainer.this.getWebView().addJavascriptInterface(new WebViewBridgeInterface() { // from class: com.unity3d.ads.adplayer.AndroidWebViewContainer$addJavascriptInterface$2$wrapper$1
                @Override // com.unity3d.ads.adplayer.model.WebViewBridgeInterface
                @JavascriptInterface
                public void handleCallback(String str, String str2, String str3) {
                    str.getClass();
                    str2.getClass();
                    str3.getClass();
                    webViewBridge.handleCallback(str, str2, str3);
                }

                @Override // com.unity3d.ads.adplayer.model.WebViewBridgeInterface
                @JavascriptInterface
                public void handleInvocation(String str) {
                    str.getClass();
                    webViewBridge.handleInvocation(str);
                }
            }, this.$name);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer", f = "AndroidWebViewContainer.kt", l = {181}, m = "destroy")
    /* renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$destroy$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00471 extends s10 {
        int label;
        /* synthetic */ Object result;

        public C00471(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewContainer.this.destroy(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$destroy$2", f = "AndroidWebViewContainer.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$destroy$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00482 extends lt2 implements bn0 {
        int label;

        public C00482(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWebViewContainer.this.new C00482(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00482) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            ViewParent parent = AndroidWebViewContainer.this.getWebView().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(AndroidWebViewContainer.this.getWebView());
            }
            if (AndroidWebViewContainer.this.ownsWebViewLifecycle) {
                AndroidWebViewContainer.this.getWebView().destroy();
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer", f = "AndroidWebViewContainer.kt", l = {Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 155}, m = "evaluateJavascript")
    /* renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$evaluateJavascript$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00491 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00491(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewContainer.this.evaluateJavascript(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$evaluateJavascript$2", f = "AndroidWebViewContainer.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$evaluateJavascript$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00502 extends lt2 implements bn0 {
        final /* synthetic */ String $selectedString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00502(String str, r10 r10Var) {
            super(2, r10Var);
            this.$selectedString = str;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWebViewContainer.this.new C00502(this.$selectedString, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00502) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            AndroidWebViewContainer.this.getWebView().evaluateJavascript(this.$selectedString, null);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer", f = "AndroidWebViewContainer.kt", l = {Sdk.SDKError.Reason.API_FAILED_STATUS_CODE_VALUE, 108, Sdk.SDKError.Reason.INVALID_CTA_URL_VALUE}, m = "loadUrl")
    /* renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$loadUrl$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00511 extends s10 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00511(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewContainer.this.loadUrl(null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$loadUrl$2", f = "AndroidWebViewContainer.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$loadUrl$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00522 extends lt2 implements bn0 {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00522(String str, r10 r10Var) {
            super(2, r10Var);
            this.$url = str;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWebViewContainer.this.new C00522(this.$url, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00522) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            AndroidWebViewContainer.this.getWebView().loadUrl(this.$url);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer", f = "AndroidWebViewContainer.kt", l = {86}, m = "onRenderProcessGone")
    /* renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$onRenderProcessGone$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00531 extends s10 {
        int label;
        /* synthetic */ Object result;

        public C00531(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewContainer.this.onRenderProcessGone(this);
        }
    }

    public AndroidWebViewContainer(WebView webView, AndroidWebViewClient androidWebViewClient, SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics, h20 h20Var, h20 h20Var2, o20 o20Var, Context context, AdObject adObject, SendDiagnosticEvent sendDiagnosticEvent, boolean z) {
        webView.getClass();
        androidWebViewClient.getClass();
        sendWebViewClientErrorDiagnostics.getClass();
        h20Var.getClass();
        h20Var2.getClass();
        o20Var.getClass();
        context.getClass();
        adObject.getClass();
        sendDiagnosticEvent.getClass();
        this.webView = webView;
        this.webViewClient = androidWebViewClient;
        this.sendWebViewClientErrorDiagnostics = sendWebViewClientErrorDiagnostics;
        this.context = context;
        this.adObject = adObject;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.ownsWebViewLifecycle = z;
        o20 o20VarH = p20.h(p20.h(o20Var, h20Var), new m20("AndroidWebViewContainer"));
        this.scope = o20VarH;
        mg1 mg1VarA = dq2.a(null);
        this._lastInputEvent = mg1VarA;
        this.lastInputEvent = rh0.b(mg1VarA);
        this.isRenderProcessGone = androidWebViewClient.isRenderProcessGone();
        final bq2 bq2VarIsRenderProcessGone = androidWebViewClient.isRenderProcessGone();
        rh0.x(rh0.C(new mh0() { // from class: com.unity3d.ads.adplayer.AndroidWebViewContainer$special$$inlined$filter$1

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$special$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$special$$inlined$filter$1$2", f = "AndroidWebViewContainer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$special$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends s10 {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(r10 r10Var) {
                        super(r10Var);
                    }

                    @Override // defpackage.ok
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(nh0 nh0Var) {
                    this.$this_unsafeFlow = nh0Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.nh0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, r10 r10Var) throws Throwable {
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
                    Object obj2 = anonymousClass1.result;
                    Object objF = xz0.f();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        n32.b(obj2);
                        nh0 nh0Var = this.$this_unsafeFlow;
                        if (((Boolean) obj).booleanValue()) {
                            anonymousClass1.label = 1;
                            if (nh0Var.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        n32.b(obj2);
                    }
                    return j03.a;
                }
            }

            @Override // defpackage.mh0
            public Object collect(nh0 nh0Var, r10 r10Var) {
                Object objCollect = bq2VarIsRenderProcessGone.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        }, new AnonymousClass2(null)), p20.h(o20VarH, h20Var2));
        getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: id
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AndroidWebViewContainer.a(this.a, view, motionEvent);
            }
        });
        applySafeAreaInsets();
    }

    public static boolean a(AndroidWebViewContainer androidWebViewContainer, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 1 && actionMasked != 5 && actionMasked != 6) {
            return false;
        }
        androidWebViewContainer._lastInputEvent.setValue(motionEvent);
        return false;
    }

    private final void applySafeAreaInsets() {
        j33.Z(getWebView(), new gm1() { // from class: hd
            public final e83 a(View view, e83 e83Var) {
                return AndroidWebViewContainer.b(this.a, view, e83Var);
            }
        });
    }

    private static final int applySafeAreaInsets$lambda$6$toPx(int i, float f) {
        return (int) (i / f);
    }

    public static e83 b(AndroidWebViewContainer androidWebViewContainer, View view, e83 e83Var) {
        Object objB;
        view.getClass();
        e83Var.getClass();
        hz0 hz0VarF = e83Var.f(l.e());
        hz0VarF.getClass();
        hz0 hz0VarF2 = e83Var.f(l.a());
        hz0VarF2.getClass();
        try {
            l32.a aVar = l32.b;
            objB = l32.b(Float.valueOf(androidWebViewContainer.context.getResources().getDisplayMetrics().density));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Float fValueOf = Float.valueOf(1.0f);
        if (l32.g(objB)) {
            objB = fValueOf;
        }
        float fFloatValue = ((Number) objB).floatValue();
        int iApplySafeAreaInsets$lambda$6$toPx = applySafeAreaInsets$lambda$6$toPx(Math.max(hz0VarF.a, hz0VarF2.a), fFloatValue);
        int iApplySafeAreaInsets$lambda$6$toPx2 = applySafeAreaInsets$lambda$6$toPx(Math.max(hz0VarF.b, hz0VarF2.b), fFloatValue);
        bo.d(androidWebViewContainer.scope, null, null, new AndroidWebViewContainer$applySafeAreaInsets$1$1(androidWebViewContainer, tr2.j("\n                (function() {\n                    const root = document.documentElement;\n                    root.style.setProperty('--safe-area-inset-left', '" + iApplySafeAreaInsets$lambda$6$toPx + "px');\n                    root.style.setProperty('--safe-area-inset-right', '" + applySafeAreaInsets$lambda$6$toPx(Math.max(hz0VarF.c, hz0VarF2.c), fFloatValue) + "px');\n                    root.style.setProperty('--safe-area-inset-top', '" + iApplySafeAreaInsets$lambda$6$toPx2 + "px');\n                    root.style.setProperty('--safe-area-inset-bottom', '" + applySafeAreaInsets$lambda$6$toPx(Math.max(hz0VarF.d, hz0VarF2.d), fFloatValue) + "px');\n                })();\n            "), null), 3, null);
        return e83Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onRenderProcessGone(r10 r10Var) throws Throwable {
        C00531 c00531;
        if (r10Var instanceof C00531) {
            c00531 = (C00531) r10Var;
            int i = c00531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00531.label = i - Integer.MIN_VALUE;
            } else {
                c00531 = new C00531(r10Var);
            }
        }
        Object obj = c00531.result;
        Object objF = xz0.f();
        int i2 = c00531.label;
        if (i2 == 0) {
            n32.b(obj);
            c00531.label = 1;
            if (destroy(c00531) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_TERMINATED, (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
        this.sendWebViewClientErrorDiagnostics.invoke(sv.e(new WebViewClientError("Render process gone", ErrorReason.REASON_WEBVIEW_RENDER_PROCESS_GONE, null, 4, null)), this.adObject);
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.adplayer.WebViewContainer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object addJavascriptInterface(WebViewBridge webViewBridge, String str, r10 r10Var) throws Throwable {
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
        Object obj = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                n32.b(obj);
                a20 coroutineContext = this.scope.getCoroutineContext();
                C00462 c00462 = new C00462(str, webViewBridge, null);
                anonymousClass1.label = 1;
                if (zn.g(coroutineContext, c00462, anonymousClass1) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
        } catch (CancellationException unused) {
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.adplayer.WebViewContainer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object destroy(r10 r10Var) throws Throwable {
        C00471 c00471;
        if (r10Var instanceof C00471) {
            c00471 = (C00471) r10Var;
            int i = c00471.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00471.label = i - Integer.MIN_VALUE;
            } else {
                c00471 = new C00471(r10Var);
            }
        }
        Object obj = c00471.result;
        Object objF = xz0.f();
        int i2 = c00471.label;
        if (i2 == 0) {
            n32.b(obj);
            a20 a20VarPlus = this.scope.getCoroutineContext().plus(rk1.b);
            C00482 c00482 = new C00482(null);
            c00471.label = 1;
            if (zn.g(a20VarPlus, c00482, c00471) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        p20.d(this.scope, null, 1, null);
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r2.c((java.lang.Object) null, r3) == r4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e3, code lost:
    
        if (r0.h0(r3) != r4) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e5, code lost:
    
        return r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.unity3d.ads.adplayer.WebViewContainer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object evaluateJavascript(HandlerType handlerType, JSONArray jSONArray, r10 r10Var) throws Throwable {
        C00491 c00491;
        String string;
        ng1 ng1Var;
        HandlerType handlerType2;
        String string2;
        if (r10Var instanceof C00491) {
            c00491 = (C00491) r10Var;
            int i = c00491.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00491.label = i - Integer.MIN_VALUE;
            } else {
                c00491 = new C00491(r10Var);
            }
        }
        Object obj = c00491.result;
        Object objF = xz0.f();
        int i2 = c00491.label;
        try {
            if (i2 == 0) {
                n32.b(obj);
                string = jSONArray.toString();
                string.getClass();
                int length = handlerType.getJsPath().length() + 32 + string.length() + 2;
                if (length > SHARED_STRING_BUILDER.capacity()) {
                    StringBuilder sb = new StringBuilder(length);
                    sb.append(JS_INSTRUCTION);
                    sb.append(handlerType.getJsPath());
                    sb.append(JS_OPENING_PARENTHESES);
                    sb.append(string);
                    sb.append(");");
                    string2 = sb.toString();
                    b21 b21VarD = bo.d(this.scope, null, null, new C00502(string2, null), 3, null);
                    c00491.L$0 = null;
                    c00491.L$1 = null;
                    c00491.L$2 = null;
                    c00491.label = 2;
                } else {
                    ng1Var = SHARED_STRING_MUTEX;
                    handlerType2 = handlerType;
                    c00491.L$0 = handlerType2;
                    c00491.L$1 = string;
                    c00491.L$2 = ng1Var;
                    c00491.label = 1;
                }
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var = (ng1) c00491.L$2;
                string = (String) c00491.L$1;
                HandlerType handlerType3 = (HandlerType) c00491.L$0;
                n32.b(obj);
                handlerType2 = handlerType3;
            }
            StringBuilder sb2 = SHARED_STRING_BUILDER;
            wr2.m(sb2);
            sb2.append(JS_INSTRUCTION);
            sb2.append(handlerType2.getJsPath());
            sb2.append(JS_OPENING_PARENTHESES);
            sb2.append(string);
            sb2.append(JS_CLOSING_PARENTHESES);
            sb2.append(JS_SEMICOLON);
            string2 = sb2.toString();
            b21 b21VarD2 = bo.d(this.scope, null, null, new C00502(string2, null), 3, null);
            c00491.L$0 = null;
            c00491.L$1 = null;
            c00491.L$2 = null;
            c00491.label = 2;
        } finally {
            ng1Var.b((Object) null);
        }
    }

    @Override // com.unity3d.ads.adplayer.WebViewContainer
    public bq2 getLastInputEvent() {
        return this.lastInputEvent;
    }

    public final o20 getScope() {
        return this.scope;
    }

    @Override // com.unity3d.ads.adplayer.WebViewContainer
    public WebView getWebView() {
        return this.webView;
    }

    public final mg1 get_lastInputEvent() {
        return this._lastInputEvent;
    }

    @Override // com.unity3d.ads.adplayer.WebViewContainer
    public bq2 isRenderProcessGone() {
        return this.isRenderProcessGone;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
    
        if (destroy(r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.adplayer.WebViewContainer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object loadUrl(String str, r10 r10Var) throws Throwable {
        C00511 c00511;
        List<WebViewClientError> list;
        if (r10Var instanceof C00511) {
            c00511 = (C00511) r10Var;
            int i = c00511.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00511.label = i - Integer.MIN_VALUE;
            } else {
                c00511 = new C00511(r10Var);
            }
        }
        Object objG = c00511.result;
        Object objF = xz0.f();
        int i2 = c00511.label;
        if (i2 == 0) {
            n32.b(objG);
            a20 coroutineContext = this.scope.getCoroutineContext();
            C00522 c00522 = new C00522(str, null);
            c00511.label = 1;
            if (zn.g(coroutineContext, c00522, c00511) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            n32.b(objG);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list = (List) c00511.L$0;
                n32.b(objG);
                this.sendWebViewClientErrorDiagnostics.invoke(list, this.adObject);
                throw new LoadWebViewError(list);
            }
            n32.b(objG);
            list = (List) objG;
            if (!list.isEmpty()) {
                return j03.a;
            }
            c00511.L$0 = list;
            c00511.label = 3;
        }
        o50 onLoadFinished = this.webViewClient.getOnLoadFinished();
        c00511.label = 2;
        objG = onLoadFinished.G(c00511);
        if (objG != objF) {
            list = (List) objG;
            if (!list.isEmpty()) {
            }
        }
        return objF;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final StringBuilder getSHARED_STRING_BUILDER() {
            return AndroidWebViewContainer.SHARED_STRING_BUILDER;
        }

        public final ng1 getSHARED_STRING_MUTEX() {
            return AndroidWebViewContainer.SHARED_STRING_MUTEX;
        }

        private Companion() {
        }

        public static /* synthetic */ void getSHARED_STRING_BUILDER$annotations() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$2", f = "AndroidWebViewContainer.kt", l = {66}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.AndroidWebViewContainer$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWebViewContainer.this.new AnonymousClass2(r10Var);
        }

        public final Object invoke(boolean z, r10 r10Var) {
            return ((AnonymousClass2) create(Boolean.valueOf(z), r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                AndroidWebViewContainer androidWebViewContainer = AndroidWebViewContainer.this;
                this.label = 1;
                if (androidWebViewContainer.onRenderProcessGone(this) == objF) {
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

        @Override // defpackage.bn0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (r10) obj2);
        }
    }

    public /* synthetic */ AndroidWebViewContainer(WebView webView, AndroidWebViewClient androidWebViewClient, SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics, h20 h20Var, h20 h20Var2, o20 o20Var, Context context, AdObject adObject, SendDiagnosticEvent sendDiagnosticEvent, boolean z, int i, d50 d50Var) {
        this(webView, androidWebViewClient, sendWebViewClientErrorDiagnostics, h20Var, h20Var2, o20Var, context, adObject, sendDiagnosticEvent, (i & 512) != 0 ? true : z);
    }
}
