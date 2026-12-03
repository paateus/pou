package com.unity3d.ads.core.domain.adload;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.adload.WebViewContainerResult;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ax;
import defpackage.bn0;
import defpackage.cx;
import defpackage.dc1;
import defpackage.fn;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rk1;
import defpackage.s10;
import defpackage.vz0;
import defpackage.wv2;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import defpackage.zn;
import gatewayprotocol.v1.AdResponseOuterClass;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EagerPreloadOnLoadStrategy implements PreShowWebViewStrategy {
    private final ConcurrentHashMap<ByteString, ax> deferreds;
    private final AndroidGetWebViewContainerUseCase getWebViewContainer;
    private final Logger logger;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy", f = "EagerPreloadOnLoadStrategy.kt", l = {107, Sdk.SDKError.Reason.TEMPLATE_UNZIP_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "acquireForShow")
    /* renamed from: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$acquireForShow$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EagerPreloadOnLoadStrategy.this.acquireForShow(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy", f = "EagerPreloadOnLoadStrategy.kt", l = {59, 73, 79, 89}, m = "onLoadSuccess")
    /* renamed from: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onLoadSuccess$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01121 extends s10 {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C01121(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EagerPreloadOnLoadStrategy.this.onLoadSuccess(null, null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onLoadSuccess$4", f = "EagerPreloadOnLoadStrategy.kt", l = {89}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onLoadSuccess$4, reason: invalid class name */
    public static final class AnonymousClass4 extends lt2 implements bn0 {
        final /* synthetic */ AndroidWebViewContainer $container;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(AndroidWebViewContainer androidWebViewContainer, r10 r10Var) {
            super(2, r10Var);
            this.$container = androidWebViewContainer;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass4(this.$container, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass4) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                AndroidWebViewContainer androidWebViewContainer = this.$container;
                this.label = 1;
                if (androidWebViewContainer.destroy(this) == objF) {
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
    @r40(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy", f = "EagerPreloadOnLoadStrategy.kt", l = {Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE}, m = "onShowComplete")
    /* renamed from: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onShowComplete$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01131 extends s10 {
        int label;
        /* synthetic */ Object result;

        public C01131(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EagerPreloadOnLoadStrategy.this.onShowComplete(null, this);
        }
    }

    public EagerPreloadOnLoadStrategy(AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase, SendDiagnosticEvent sendDiagnosticEvent, Logger logger) {
        androidGetWebViewContainerUseCase.getClass();
        sendDiagnosticEvent.getClass();
        logger.getClass();
        this.getWebViewContainer = androidGetWebViewContainerUseCase;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        this.deferreds = new ConcurrentHashMap<>();
    }

    private final void reportPreloadFailure(AdObject adObject, wv2 wv2Var, String str, String str2, Throwable th) {
        this.logger.error("Eager WebView preload failed (" + str + "): " + str2, th);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_eager_preshow_preload_failure_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), dc1.l(xx2.a("reason", str), xx2.a("reason_debug", str2)), (Map) null, adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 232, (Object) null);
    }

    public static /* synthetic */ void reportPreloadFailure$default(EagerPreloadOnLoadStrategy eagerPreloadOnLoadStrategy, AdObject adObject, wv2 wv2Var, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 16) != 0) {
            th = null;
        }
        eagerPreloadOnLoadStrategy.reportPreloadFailure(adObject, wv2Var, str, str2, th);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009a, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object acquireForShow(o20 o20Var, AdObject adObject, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ax axVar;
        o20 o20Var2;
        WebViewContainerResult.FullyPreloaded fullyPreloaded;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objInvoke = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(objInvoke);
            ax axVarRemove = this.deferreds.remove(adObject.getOpportunityId());
            if (axVarRemove == null) {
                AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase = this.getWebViewContainer;
                anonymousClass1.label = 1;
                objInvoke = androidGetWebViewContainerUseCase.invoke(o20Var, adObject, anonymousClass1);
            } else {
                try {
                    anonymousClass1.L$0 = o20Var;
                    anonymousClass1.L$1 = adObject;
                    anonymousClass1.L$2 = axVarRemove;
                    anonymousClass1.label = 2;
                    Object objG = axVarRemove.G(anonymousClass1);
                    if (objG != objF) {
                        o20Var2 = o20Var;
                        axVar = axVarRemove;
                        objInvoke = objG;
                        fullyPreloaded = (WebViewContainerResult.FullyPreloaded) objInvoke;
                        axVar.L(null);
                        if (fullyPreloaded == null) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    axVar = axVarRemove;
                    axVar.L(null);
                    throw th;
                }
            }
            return objF;
        }
        if (i2 == 1) {
            n32.b(objInvoke);
            return new WebViewContainerResult.OnDemand((AndroidWebViewContainer) objInvoke);
        }
        if (i2 != 2) {
            if (i2 == 3) {
                n32.b(objInvoke);
                return new WebViewContainerResult.OnDemand((AndroidWebViewContainer) objInvoke);
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        axVar = (ax) anonymousClass1.L$2;
        adObject = (AdObject) anonymousClass1.L$1;
        o20Var2 = (o20) anonymousClass1.L$0;
        try {
            n32.b(objInvoke);
            fullyPreloaded = (WebViewContainerResult.FullyPreloaded) objInvoke;
            axVar.L(null);
            if (fullyPreloaded == null) {
                return fullyPreloaded;
            }
            AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase2 = this.getWebViewContainer;
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.label = 3;
            objInvoke = androidGetWebViewContainerUseCase2.invoke(o20Var2, adObject, anonymousClass1);
        } catch (Throwable th2) {
            th = th2;
            axVar.L(null);
            throw th;
        }
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onAdExpired(AdObject adObject, r10 r10Var) throws Throwable {
        Object objOnShowComplete = onShowComplete(adObject, r10Var);
        return objOnShowComplete == xz0.f() ? objOnShowComplete : j03.a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(1:(1:(3:14|86|87)(2:15|16))(3:17|72|(4:74|(1:76)|77|78)(2:79|80)))(7:18|98|19|61|66|(2:68|(3:71|72|(0)(0)))(2:81|(1:83)(4:88|(1:90)(2:91|(1:93)(2:96|97))|94|95))|85))(4:23|104|24|25))(8:29|108|30|31|106|32|(1:35)|85)|102|36|37|45|(2:47|(4:49|(1:51)|52|53)(2:54|55))(5:56|100|57|(4:60|61|66|(0)(0))|85)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01b2, code lost:
    
        if (defpackage.zn.g(r0, r1, r3) == r4) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0183  */
    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object onLoadSuccess(AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, o20 o20Var, bn0 bn0Var, r10 r10Var) throws Throwable {
        C01121 c01121;
        ax axVarC;
        long jB;
        bn0 bn0Var2;
        AdObject adObject2;
        ax axVar;
        Object objB;
        Throwable thE;
        AndroidWebViewContainer androidWebViewContainer;
        AdObject adObject3;
        long j;
        Object objB2;
        Throwable thE2;
        Throwable th;
        long j2;
        AdObject adObject4;
        AdObject adObject5 = adObject;
        if (r10Var instanceof C01121) {
            c01121 = (C01121) r10Var;
            int i = c01121.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01121.label = i - Integer.MIN_VALUE;
            } else {
                c01121 = new C01121(r10Var);
            }
        }
        Object objInvoke = c01121.result;
        Object objF = xz0.f();
        int i2 = c01121.label;
        if (i2 == 0) {
            n32.b(objInvoke);
            axVarC = cx.c(null, 1, null);
            this.deferreds.put(adObject5.getOpportunityId(), axVarC);
            jB = yv2.a.b();
            try {
                l32.a aVar = l32.b;
                AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase = this.getWebViewContainer;
                c01121.L$0 = adObject5;
                bn0Var2 = bn0Var;
                try {
                    c01121.L$1 = bn0Var2;
                    c01121.L$2 = axVarC;
                    c01121.J$0 = jB;
                    c01121.label = 1;
                    objInvoke = androidGetWebViewContainerUseCase.invoke(o20Var, adObject5, c01121);
                    if (objInvoke != objF) {
                        adObject2 = adObject5;
                        axVar = axVarC;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    l32.a aVar2 = l32.b;
                    objB = l32.b(n32.a(th));
                    adObject2 = adObject5;
                    thE = l32.e(objB);
                    if (thE == null) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bn0Var2 = bn0Var;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        n32.b(objInvoke);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = c01121.J$0;
                th = (Throwable) c01121.L$1;
                adObject4 = (AdObject) c01121.L$0;
                n32.b(objInvoke);
                if (!(th instanceof CancellationException)) {
                    throw th;
                }
                yv2.a aVarA = yv2.a.a(j2);
                String message = th.getMessage();
                if (message == null) {
                    message = th.toString();
                }
                reportPreloadFailure(adObject4, aVarA, "load_webview", message, th);
                return j03.a;
            }
            j = c01121.J$0;
            androidWebViewContainer = (AndroidWebViewContainer) c01121.L$2;
            axVarC = (ax) c01121.L$1;
            adObject3 = (AdObject) c01121.L$0;
            try {
                n32.b(objInvoke);
                objB2 = l32.b((PreloadedWebView) objInvoke);
            } catch (Throwable th4) {
                th = th4;
                l32.a aVar3 = l32.b;
                objB2 = l32.b(n32.a(th));
                thE2 = l32.e(objB2);
                if (thE2 == null) {
                }
                return objF;
            }
            thE2 = l32.e(objB2);
            if (thE2 == null) {
                axVarC.L(null);
                rk1 rk1Var = rk1.b;
                EagerPreloadOnLoadStrategy$onLoadSuccess$3$1 eagerPreloadOnLoadStrategy$onLoadSuccess$3$1 = new EagerPreloadOnLoadStrategy$onLoadSuccess$3$1(androidWebViewContainer, null);
                c01121.L$0 = adObject3;
                c01121.L$1 = thE2;
                c01121.L$2 = null;
                c01121.J$0 = j;
                c01121.label = 3;
                if (zn.g(rk1Var, eagerPreloadOnLoadStrategy$onLoadSuccess$3$1, c01121) != objF) {
                    th = thE2;
                    j2 = j;
                    adObject4 = adObject3;
                    if (!(th instanceof CancellationException)) {
                    }
                }
            } else {
                n32.b(objB2);
                PreloadedWebView preloadedWebView = (PreloadedWebView) objB2;
                AdPlayer adPlayerComponent1 = preloadedWebView.component1();
                WebViewBridge webViewBridgeComponent2 = preloadedWebView.component2();
                LoadEvent loadEventComponent3 = preloadedWebView.component3();
                if (axVarC.L(new WebViewContainerResult.FullyPreloaded(androidWebViewContainer, adPlayerComponent1, webViewBridgeComponent2, loadEventComponent3))) {
                    if (loadEventComponent3 instanceof LoadEvent.Error) {
                        StringBuilder sb = new StringBuilder();
                        LoadEvent.Error error = (LoadEvent.Error) loadEventComponent3;
                        sb.append(error.getMessage());
                        sb.append(" (code=");
                        sb.append(error.getErrorCode());
                        sb.append(')');
                        AdObject adObject6 = adObject3;
                        reportPreloadFailure$default(this, adObject6, yv2.a.a(j), "load_event_error", sb.toString(), null, 16, null);
                    } else {
                        AdObject adObject7 = adObject3;
                        if (!vz0.a(loadEventComponent3, LoadEvent.Completed.INSTANCE)) {
                            iq3.a();
                            return null;
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_eager_preshow_preload_success_time", fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j))), (Map) null, (Map) null, adObject7, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
                    }
                    return j03.a;
                }
                rk1 rk1Var2 = rk1.b;
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(androidWebViewContainer, null);
                c01121.L$0 = null;
                c01121.L$1 = null;
                c01121.L$2 = null;
                c01121.label = 4;
            }
            return objF;
        }
        jB = c01121.J$0;
        axVar = (ax) c01121.L$2;
        bn0 bn0Var3 = (bn0) c01121.L$1;
        adObject2 = (AdObject) c01121.L$0;
        try {
            n32.b(objInvoke);
            bn0Var2 = bn0Var3;
        } catch (Throwable th5) {
            th = th5;
            bn0Var2 = bn0Var3;
            axVarC = axVar;
            adObject5 = adObject2;
            l32.a aVar22 = l32.b;
            objB = l32.b(n32.a(th));
            adObject2 = adObject5;
            thE = l32.e(objB);
            if (thE == null) {
            }
        }
        objB = l32.b((AndroidWebViewContainer) objInvoke);
        axVarC = axVar;
        thE = l32.e(objB);
        if (thE == null) {
            this.deferreds.remove(adObject2.getOpportunityId());
            axVarC.L(null);
            if (thE instanceof CancellationException) {
                throw thE;
            }
            yv2.a aVarA2 = yv2.a.a(jB);
            String message2 = thE.getMessage();
            if (message2 == null) {
                message2 = thE.toString();
            }
            reportPreloadFailure(adObject2, aVarA2, "create_container", message2, thE);
            return j03.a;
        }
        n32.b(objB);
        androidWebViewContainer = (AndroidWebViewContainer) objB;
        try {
            c01121.L$0 = adObject2;
            c01121.L$1 = axVarC;
            c01121.L$2 = androidWebViewContainer;
            c01121.J$0 = jB;
            c01121.label = 2;
            objInvoke = bn0Var2.invoke(androidWebViewContainer, c01121);
        } catch (Throwable th6) {
            th = th6;
            long j3 = jB;
            adObject3 = adObject2;
            j = j3;
            l32.a aVar32 = l32.b;
            objB2 = l32.b(n32.a(th));
            thE2 = l32.e(objB2);
            if (thE2 == null) {
            }
            return objF;
        }
        if (objInvoke != objF) {
            long j4 = jB;
            adObject3 = adObject2;
            j = j4;
            objB2 = l32.b((PreloadedWebView) objInvoke);
            thE2 = l32.e(objB2);
            if (thE2 == null) {
            }
        }
        return objF;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        if (r6.destroy(r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object onShowComplete(AdObject adObject, r10 r10Var) throws Throwable {
        C01131 c01131;
        if (r10Var instanceof C01131) {
            c01131 = (C01131) r10Var;
            int i = c01131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01131.label = i - Integer.MIN_VALUE;
            } else {
                c01131 = new C01131(r10Var);
            }
        }
        Object objG = c01131.result;
        Object objF = xz0.f();
        int i2 = c01131.label;
        if (i2 == 0) {
            n32.b(objG);
            ax axVarRemove = this.deferreds.remove(adObject.getOpportunityId());
            if (axVarRemove == null) {
                return j03.a;
            }
            if (!axVarRemove.L(null)) {
                c01131.label = 1;
                objG = axVarRemove.G(c01131);
                if (objG != objF) {
                }
                return objF;
            }
            return j03.a;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objG);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(objG);
        WebViewContainerResult.FullyPreloaded fullyPreloaded = (WebViewContainerResult.FullyPreloaded) objG;
        if (fullyPreloaded != null && (r6 = fullyPreloaded.getContainer()) != null) {
            c01131.label = 2;
        }
        return j03.a;
    }
}
