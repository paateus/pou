package com.unity3d.ads.adplayer;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.JSONArrayExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ax;
import defpackage.bn0;
import defpackage.bo;
import defpackage.cn0;
import defpackage.cx;
import defpackage.dc1;
import defpackage.dq2;
import defpackage.fk2;
import defpackage.h20;
import defpackage.hk2;
import defpackage.j03;
import defpackage.kg1;
import defpackage.l32;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.m20;
import defpackage.mg1;
import defpackage.mh0;
import defpackage.n32;
import defpackage.nh0;
import defpackage.nn0;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.rk1;
import defpackage.s10;
import defpackage.sv;
import defpackage.vj2;
import defpackage.vz0;
import defpackage.wj2;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.zn;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CommonWebViewBridge implements WebViewBridge {
    private final kg1 _onInvocation;
    private final mg1 callbacks;
    private Map<String, ? extends lm0> exposedFunctions;
    private final Logger logger;
    private final fk2 onInvocation;
    private final o20 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final WebViewContainer webViewContainer;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$1", f = "CommonWebViewBridge.kt", l = {53}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        int label;

        public AnonymousClass1(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return CommonWebViewBridge.this.new AnonymousClass1(r10Var);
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
                WebViewContainer webViewContainer = CommonWebViewBridge.this.webViewContainer;
                CommonWebViewBridge commonWebViewBridge = CommonWebViewBridge.this;
                this.label = 1;
                if (webViewContainer.addJavascriptInterface(commonWebViewBridge, "webviewbridge", this) == objF) {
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
    @r40(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocation$7", f = "CommonWebViewBridge.kt", l = {Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, Sdk.SDKError.Reason.STORE_REGION_CODE_ERROR_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocation$7, reason: invalid class name */
    public static final class AnonymousClass7 extends lt2 implements bn0 {
        final /* synthetic */ String $callback;
        final /* synthetic */ String $location;
        final /* synthetic */ JSONArray $parameters;
        Object L$0;
        int label;
        final /* synthetic */ CommonWebViewBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(String str, JSONArray jSONArray, CommonWebViewBridge commonWebViewBridge, String str2, r10 r10Var) {
            super(2, r10Var);
            this.$location = str;
            this.$parameters = jSONArray;
            this.this$0 = commonWebViewBridge;
            this.$callback = str2;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass7(this.$location, this.$parameters, this.this$0, this.$callback, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass7) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
        
            if (r6.handleInvocationResult(r1, r3, r5) == r0) goto L15;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Invocation invocation;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                invocation = new Invocation(this.$location, JSONArrayExtensionsKt.toTypedArray(this.$parameters));
                kg1 kg1Var = this.this$0._onInvocation;
                this.L$0 = invocation;
                this.label = 1;
                if (kg1Var.emit(invocation, this) != objF) {
                }
                return objF;
            }
            if (i != 1) {
                if (i == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            invocation = (Invocation) this.L$0;
            n32.b(obj);
            CommonWebViewBridge commonWebViewBridge = this.this$0;
            String str = this.$callback;
            this.L$0 = null;
            this.label = 2;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.CommonWebViewBridge", f = "CommonWebViewBridge.kt", l = {150, 158, 160, 164, 166, 181, 186}, m = "handleInvocationResult")
    /* renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00541 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00541(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonWebViewBridge.this.handleInvocationResult(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends nn0 implements bn0 {
        public AnonymousClass2(Object obj) {
            super(2, obj, CommonWebViewBridge.class, "sendEvent", "sendEvent(Lcom/unity3d/ads/adplayer/model/WebViewEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.bn0
        public final Object invoke(WebViewEvent webViewEvent, r10 r10Var) {
            return ((CommonWebViewBridge) this.receiver).sendEvent(webViewEvent, r10Var);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$3", f = "CommonWebViewBridge.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$3, reason: invalid class name */
    public static final class AnonymousClass3 extends lt2 implements cn0 {
        final /* synthetic */ Invocation $invocation;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Invocation invocation, r10 r10Var) {
            super(3, r10Var);
            this.$invocation = invocation;
        }

        @Override // defpackage.cn0
        public final Object invoke(nh0 nh0Var, Throwable th, r10 r10Var) {
            AnonymousClass3 anonymousClass3 = CommonWebViewBridge.this.new AnonymousClass3(this.$invocation, r10Var);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            Throwable th = (Throwable) this.L$0;
            CommonWebViewBridge.this.logger.error("Error delivering flow event", th);
            SendDiagnosticEvent sendDiagnosticEvent = CommonWebViewBridge.this.sendDiagnosticEvent;
            String message = th.getMessage();
            if (message == null) {
                message = th.getClass().getSimpleName();
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_webview_invocation_error", (Double) null, dc1.l(xx2.a("reason_debug", message), xx2.a("webview_invocation", this.$invocation.getLocation())), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.CommonWebViewBridge", f = "CommonWebViewBridge.kt", l = {83, 85}, m = "request")
    /* renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$request$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00551 extends s10 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00551(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonWebViewBridge.this.request(null, null, null, this);
        }
    }

    public CommonWebViewBridge(h20 h20Var, WebViewContainer webViewContainer, o20 o20Var, SendDiagnosticEvent sendDiagnosticEvent, Logger logger) {
        h20Var.getClass();
        webViewContainer.getClass();
        o20Var.getClass();
        sendDiagnosticEvent.getClass();
        logger.getClass();
        this.webViewContainer = webViewContainer;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        o20 o20VarH = p20.h(p20.h(o20Var, h20Var), new m20("CommonWebViewBridge"));
        this.scope = o20VarH;
        this.callbacks = dq2.a(vj2.e());
        kg1 kg1VarB = hk2.b(0, 64, null, 5, null);
        this._onInvocation = kg1VarB;
        this.onInvocation = rh0.a(kg1VarB);
        this.exposedFunctions = dc1.i();
        bo.d(o20VarH, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object execute(HandlerType handlerType, JSONArray jSONArray, r10 r10Var) {
        Object objEvaluateJavascript = this.webViewContainer.evaluateJavascript(handlerType, jSONArray, r10Var);
        return objEvaluateJavascript == xz0.f() ? objEvaluateJavascript : j03.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01a9, code lost:
    
        if (respond(r13, "ERROR", new java.lang.Object[]{r0}, r1) != r2) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f4 A[Catch: all -> 0x0049, PHI: r12 r13 r14
      0x00f4: PHI (r12v10 com.unity3d.ads.adplayer.Invocation) = 
      (r12v0 com.unity3d.ads.adplayer.Invocation)
      (r12v0 com.unity3d.ads.adplayer.Invocation)
      (r12v14 com.unity3d.ads.adplayer.Invocation)
     binds: [B:51:0x00f0, B:48:0x00dd, B:28:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x00f4: PHI (r13v14 java.lang.String) = (r13v0 java.lang.String), (r13v0 java.lang.String), (r13v16 java.lang.String) binds: [B:51:0x00f0, B:48:0x00dd, B:28:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x00f4: PHI (r14v19 java.lang.Object) = (r14v13 java.lang.Object), (r14v15 java.lang.Object), (r14v1 java.lang.Object) binds: [B:51:0x00f0, B:48:0x00dd, B:28:0x006b] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0049, blocks: (B:18:0x0044, B:28:0x006b, B:53:0x00f4, B:55:0x00f8, B:58:0x0109, B:60:0x010d, B:68:0x0155, B:31:0x0079, B:39:0x00a2, B:34:0x0080, B:36:0x0090, B:41:0x00a5, B:43:0x00b5, B:45:0x00bd, B:47:0x00cb, B:50:0x00e1, B:71:0x0167, B:72:0x0185), top: B:90:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8 A[Catch: all -> 0x0049, TryCatch #1 {all -> 0x0049, blocks: (B:18:0x0044, B:28:0x006b, B:53:0x00f4, B:55:0x00f8, B:58:0x0109, B:60:0x010d, B:68:0x0155, B:31:0x0079, B:39:0x00a2, B:34:0x0080, B:36:0x0090, B:41:0x00a5, B:43:0x00b5, B:45:0x00bd, B:47:0x00cb, B:50:0x00e1, B:71:0x0167, B:72:0x0185), top: B:90:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0109 A[Catch: all -> 0x0049, TryCatch #1 {all -> 0x0049, blocks: (B:18:0x0044, B:28:0x006b, B:53:0x00f4, B:55:0x00f8, B:58:0x0109, B:60:0x010d, B:68:0x0155, B:31:0x0079, B:39:0x00a2, B:34:0x0080, B:36:0x0090, B:41:0x00a5, B:43:0x00b5, B:45:0x00bd, B:47:0x00cb, B:50:0x00e1, B:71:0x0167, B:72:0x0185), top: B:90:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0135 A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #2 {all -> 0x005d, blocks: (B:23:0x0058, B:64:0x012b, B:66:0x0135), top: B:92:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleInvocationResult(Invocation invocation, String str, r10 r10Var) throws Throwable {
        C00541 c00541;
        Throwable th;
        Object objB;
        ExposedFunction exposedFunction;
        Invocation invocation2;
        Object obj;
        Object objD;
        if (r10Var instanceof C00541) {
            c00541 = (C00541) r10Var;
            int i = c00541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00541.label = i - Integer.MIN_VALUE;
            } else {
                c00541 = new C00541(r10Var);
            }
        }
        Object objInvoke = c00541.result;
        Object objF = xz0.f();
        try {
            try {
            } catch (Throwable th2) {
                l32.a aVar = l32.b;
                objB = l32.b(n32.a(th2));
            }
        } catch (Throwable th3) {
            th = th3;
        }
        switch (c00541.label) {
            case 0:
                n32.b(objInvoke);
                ExposedFunctionLocation exposedFunctionLocation = ExposedFunctionLocation.INSTANCE;
                if (exposedFunctionLocation.getEVENT_LOCATIONS().contains(invocation.getLocation())) {
                    c00541.L$0 = invocation;
                    c00541.L$1 = str;
                    c00541.label = 1;
                    if (respond(str, "OK", new Object[0], c00541) == objF) {
                    }
                    return j03.a;
                }
                lm0 lm0Var = getExposedFunctions().get(invocation.getLocation());
                if (lm0Var == null || (exposedFunction = (ExposedFunction) lm0Var.invoke()) == null) {
                    throw new IllegalStateException(("Invocation(" + invocation.getLocation() + ") is not handled").toString());
                }
                if (exposedFunctionLocation.getNON_CANCELLABLE_LOCATIONS().contains(invocation.getLocation())) {
                    rk1 rk1Var = rk1.b;
                    CommonWebViewBridge$handleInvocationResult$result$1 commonWebViewBridge$handleInvocationResult$result$1 = new CommonWebViewBridge$handleInvocationResult$result$1(exposedFunction, invocation, null);
                    c00541.L$0 = invocation;
                    c00541.L$1 = str;
                    c00541.label = 2;
                    objInvoke = zn.g(rk1Var, commonWebViewBridge$handleInvocationResult$result$1, c00541);
                    if (objInvoke != objF) {
                        if (!(objInvoke instanceof WebViewEvent)) {
                            c00541.L$0 = invocation;
                            c00541.L$1 = str;
                            c00541.label = 4;
                            if (sendEvent((WebViewEvent) objInvoke, c00541) == objF) {
                            }
                        } else if (objInvoke instanceof lo1) {
                            Object[] objArr = {((lo1) objInvoke).c()};
                            c00541.L$0 = invocation;
                            c00541.L$1 = str;
                            c00541.L$2 = objInvoke;
                            c00541.label = 5;
                            if (respond(str, "OK", objArr, c00541) != objF) {
                                invocation2 = invocation;
                                obj = objInvoke;
                                objD = ((lo1) obj).d();
                                if (objD instanceof mh0) {
                                    final mh0 mh0Var = (mh0) objD;
                                    rh0.x(rh0.f(rh0.C(new mh0() { // from class: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$$inlined$filterIsInstance$1

                                        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                                        /* renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$$inlined$filterIsInstance$1$2, reason: invalid class name */
                                        public static final class AnonymousClass2<T> implements nh0 {
                                            final /* synthetic */ nh0 $this_unsafeFlow;

                                            @r40(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$$inlined$filterIsInstance$1$2", f = "CommonWebViewBridge.kt", l = {50}, m = "emit")
                                            /* renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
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
                                                    if (obj instanceof WebViewEvent) {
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
                                        public Object collect(nh0 nh0Var, r10 r10Var2) {
                                            Object objCollect = mh0Var.collect(new AnonymousClass2(nh0Var), r10Var2);
                                            return objCollect == xz0.f() ? objCollect : j03.a;
                                        }
                                    }, new AnonymousClass2(this)), new AnonymousClass3(invocation2, null)), this.scope);
                                }
                            }
                        } else {
                            c00541.L$0 = invocation;
                            c00541.L$1 = str;
                            c00541.label = 6;
                            if (respond(str, "OK", new Object[]{objInvoke}, c00541) == objF) {
                            }
                        }
                    }
                } else {
                    Object[] parameters = invocation.getParameters();
                    c00541.L$0 = invocation;
                    c00541.L$1 = str;
                    c00541.label = 3;
                    objInvoke = exposedFunction.invoke(parameters, c00541);
                    if (objInvoke == objF) {
                    }
                }
                return j03.a;
                return objF;
            case 1:
                n32.b(objInvoke);
                return j03.a;
            case 2:
            case 3:
                str = (String) c00541.L$1;
                invocation = (Invocation) c00541.L$0;
                n32.b(objInvoke);
                if (!(objInvoke instanceof WebViewEvent)) {
                }
                break;
            case 4:
            case 6:
                n32.b(objInvoke);
                return j03.a;
            case 5:
                obj = c00541.L$2;
                str = (String) c00541.L$1;
                invocation2 = (Invocation) c00541.L$0;
                try {
                    n32.b(objInvoke);
                    objD = ((lo1) obj).d();
                    if (objD instanceof mh0) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    invocation = invocation2;
                    String message = th.getMessage();
                    if (message == null) {
                        message = th.getClass().getSimpleName();
                    }
                    l32.a aVar2 = l32.b;
                    c00541.L$0 = invocation;
                    c00541.L$1 = null;
                    c00541.L$2 = null;
                    c00541.label = 7;
                    break;
                }
                return j03.a;
            case 7:
                invocation = (Invocation) c00541.L$0;
                n32.b(objInvoke);
                objB = l32.b(j03.a);
                Throwable thE = l32.e(objB);
                if (thE != null) {
                    SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
                    String message2 = thE.getMessage();
                    if (message2 == null) {
                        message2 = thE.getClass().getSimpleName();
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_webview_invocation_error", (Double) null, dc1.l(xx2.a("reason_debug", message2), xx2.a("webview_invocation", invocation.getLocation())), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
                }
                return j03.a;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object respond(String str, String str2, Object[] objArr, r10 r10Var) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONArray.put(str2);
        jSONArray.put(new JSONArray(objArr));
        Object objExecute = execute(HandlerType.CALLBACK, new JSONArray((Collection) sv.e(jSONArray)), r10Var);
        return objExecute == xz0.f() ? objExecute : j03.a;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public Map<String, lm0> getExposedFunctions() {
        return this.exposedFunctions;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public fk2 getOnInvocation() {
        return this.onInvocation;
    }

    public final o20 getScope() {
        return this.scope;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    @Override // com.unity3d.ads.adplayer.WebViewBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleCallback(String str, String str2, String str3) {
        Object next;
        Object value;
        str.getClass();
        str2.getClass();
        str3.getClass();
        Object[] typedArray = JSONArrayExtensionsKt.toTypedArray(new JSONArray(str3));
        Iterator it = ((Iterable) this.callbacks.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (vz0.a((String) ((lo1) next).a(), str)) {
                    break;
                }
            }
        }
        lo1 lo1Var = (lo1) next;
        if (lo1Var == null) {
            return;
        }
        ax axVar = (ax) lo1Var.b();
        int iHashCode = str2.hashCode();
        if (iHashCode != -1867169789) {
            if (iHashCode != 2524) {
                if (iHashCode == 66247144 ? str2.equals("ERROR") : iHashCode == 96784904 && str2.equals("error")) {
                    Object obj = typedArray[0];
                    obj.getClass();
                    axVar.A(new Exception((String) obj));
                }
            } else if (str2.equals("OK")) {
                axVar.L(typedArray);
            }
        } else if (str2.equals("success")) {
        }
        mg1 mg1Var = this.callbacks;
        do {
            value = mg1Var.getValue();
        } while (!mg1Var.a(value, wj2.i((Set) value, lo1Var)));
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public void handleInvocation(String str) {
        str.getClass();
        try {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArray.get(i);
                    JSONArray jSONArray2 = obj instanceof JSONArray ? (JSONArray) obj : null;
                    if (jSONArray2 == null) {
                        throw new IllegalArgumentException(("Invalid invocation passed to CommonWebViewBridge: " + str).toString());
                    }
                    if (jSONArray2.length() != 4) {
                        throw new IllegalArgumentException(("Invocation must have 4 elements: " + jSONArray2).toString());
                    }
                    Object obj2 = jSONArray2.get(0);
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        throw new IllegalArgumentException(("Invalid class name passed to CommonWebViewBridge: " + str).toString());
                    }
                    Object obj3 = jSONArray2.get(1);
                    String str3 = obj3 instanceof String ? (String) obj3 : null;
                    if (str3 == null) {
                        throw new IllegalArgumentException(("Invalid method name passed to CommonWebViewBridge: " + str).toString());
                    }
                    Object obj4 = jSONArray2.get(2);
                    JSONArray jSONArray3 = obj4 instanceof JSONArray ? (JSONArray) obj4 : null;
                    if (jSONArray3 == null) {
                        throw new IllegalArgumentException(("Invalid parameters passed to CommonWebViewBridge: " + str).toString());
                    }
                    Object obj5 = jSONArray2.get(3);
                    String str4 = obj5 instanceof String ? (String) obj5 : null;
                    if (str4 == null) {
                        throw new IllegalArgumentException(("Invalid callback id passed to CommonWebViewBridge: " + str).toString());
                    }
                    String str5 = str2 + '.' + str3;
                    this.logger.debug("Unity Ads WebView calling for: " + str5 + '(' + jSONArray3 + ')');
                    bo.d(this.scope, null, null, new AnonymousClass7(str5, jSONArray3, this, str4, null), 3, null);
                }
            } catch (JSONException e) {
                throw new IllegalArgumentException("Invalid JSON array passed to CommonWebViewBridge: " + str, e);
            }
        } catch (Throwable th) {
            this.logger.error("Error handling invocation from webview (" + str + ')', th);
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            String message = th.getMessage();
            if (message == null) {
                message = th.getClass().getSimpleName();
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_webview_invocation_error", (Double) null, dc1.l(xx2.a("reason_debug", message), xx2.a("webview_invocation", str)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            throw new IllegalArgumentException("Invalid message passed to CommonWebViewBridge: " + str, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.adplayer.WebViewBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object request(String str, String str2, Object[] objArr, r10 r10Var) throws Throwable {
        C00551 c00551;
        Object value;
        ax axVar;
        if (r10Var instanceof C00551) {
            c00551 = (C00551) r10Var;
            int i = c00551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00551.label = i - Integer.MIN_VALUE;
            } else {
                c00551 = new C00551(r10Var);
            }
        }
        Object obj = c00551.result;
        Object objF = xz0.f();
        int i2 = c00551.label;
        if (i2 == 0) {
            n32.b(obj);
            ax axVarC = cx.c(null, 1, null);
            Object objValueOf = String.valueOf(axVarC.hashCode());
            mg1 mg1Var = this.callbacks;
            do {
                value = mg1Var.getValue();
            } while (!mg1Var.a(value, wj2.k((Set) value, xx2.a(objValueOf, axVarC))));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(str);
            jSONArray.put(str2);
            jSONArray.put(objValueOf);
            for (Object obj2 : objArr) {
                jSONArray.put(obj2);
            }
            HandlerType handlerType = HandlerType.INVOCATION;
            c00551.L$0 = axVarC;
            c00551.label = 1;
            if (execute(handlerType, jSONArray, c00551) != objF) {
                axVar = axVarC;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        axVar = (ax) c00551.L$0;
        n32.b(obj);
        c00551.L$0 = null;
        c00551.label = 2;
        Object objG = axVar.G(c00551);
        return objG == objF ? objF : objG;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public Object sendEvent(WebViewEvent webViewEvent, r10 r10Var) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(webViewEvent.getCategory());
        jSONArray.put(webViewEvent.getName());
        for (Object obj : webViewEvent.getParameters()) {
            jSONArray.put(obj);
        }
        Object objExecute = execute(HandlerType.EVENT, jSONArray, r10Var);
        return objExecute == xz0.f() ? objExecute : j03.a;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public void setExposedFunctions(Map<String, ? extends lm0> map) {
        map.getClass();
        this.exposedFunctions = map;
    }
}
