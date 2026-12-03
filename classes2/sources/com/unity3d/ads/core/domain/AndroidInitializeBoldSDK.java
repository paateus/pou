package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.adplayer.probe.WebViewProbe;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.manager.OptimisticInitializationManager;
import com.unity3d.ads.core.data.manager.SDKPropertiesManager;
import com.unity3d.ads.core.data.manager.StorageManager;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.events.EventObservers;
import com.unity3d.ads.core.domain.om.InitializeOMSDK;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.bo;
import defpackage.cc1;
import defpackage.d50;
import defpackage.dc1;
import defpackage.fn;
import defpackage.fw2;
import defpackage.h20;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.n71;
import defpackage.nm0;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.s80;
import defpackage.u80;
import defpackage.wv2;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import defpackage.zn;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidInitializeBoldSDK implements InitializeBoldSDK {
    public static final Companion Companion = new Companion(null);
    public static final String MSG_GATEWAY_DENIED = "Gateway communication failure";
    public static final String MSG_NETWORK = "Network";
    public static final String MSG_TIMEOUT = "Timeout";
    public static final String MSG_UNKNOWN = "Initialization failure";
    private final CleanAssets cleanAssets;
    private final h20 defaultDispatcher;
    private final DeliverModuleConfigs deliverModuleConfigs;
    private final o20 deviceInfoScope;
    private final DiagnosticEventRepository diagnosticEventRepository;
    private final EventObservers eventObservers;
    private final GatewayClient gatewayClient;
    private final GetGameId getGameId;
    private final GetInitializationRequest getInitializeRequest;
    private final GetIsModulesInitEnabled getIsModulesInitEnabled;
    private final GetRequestPolicy getRequestPolicy;
    private final AndroidHandleFocusCounters handleFocusCounters;
    private final HandleGatewayInitializationResponse handleGatewayInitializationResponse;
    private final InitializeOMSDK initializeOM;
    private final Logger logger;
    private final OptimisticInitializationManager optimisticInitializationManager;
    private final SDKPropertiesManager sdkPropertiesManager;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final ShouldUseFastInit shouldUseFastInit;
    private final StaticDeviceInfoDataSource staticDeviceInfoDataSource;
    private final StorageManager storageManager;
    private final TriggerInitializeListener triggerInitializeListener;
    private final WarmNonInitSignals warmNonInitSignals;
    private final AtomicBoolean warmStarted;
    private final WebViewProbe webViewProbe;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK", f = "AndroidInitializeBoldSDK.kt", l = {191, 192, 193, 194}, m = "initializationSuccess")
    /* renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidInitializeBoldSDK.this.initializationSuccess(null, null, null, false, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$2", f = "AndroidInitializeBoldSDK.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements nm0 {
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(1, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(r10 r10Var) {
            return AndroidInitializeBoldSDK.this.new AnonymousClass2(r10Var);
        }

        @Override // defpackage.nm0
        public final Object invoke(r10 r10Var) {
            return ((AnonymousClass2) create(r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            AndroidInitializeBoldSDK.this.storageManager.hasInitialized();
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$3", f = "AndroidInitializeBoldSDK.kt", l = {193}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$3, reason: invalid class name */
    public static final class AnonymousClass3 extends lt2 implements nm0 {
        int label;

        public AnonymousClass3(r10 r10Var) {
            super(1, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(r10 r10Var) {
            return AndroidInitializeBoldSDK.this.new AnonymousClass3(r10Var);
        }

        @Override // defpackage.nm0
        public final Object invoke(r10 r10Var) {
            return ((AnonymousClass3) create(r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                SessionRepository sessionRepository = AndroidInitializeBoldSDK.this.sessionRepository;
                this.label = 1;
                if (sessionRepository.persistNativeConfiguration(this) == objF) {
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
    @r40(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$4", f = "AndroidInitializeBoldSDK.kt", l = {194}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$4, reason: invalid class name */
    public static final class AnonymousClass4 extends lt2 implements nm0 {
        int label;

        public AnonymousClass4(r10 r10Var) {
            super(1, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(r10 r10Var) {
            return AndroidInitializeBoldSDK.this.new AnonymousClass4(r10Var);
        }

        @Override // defpackage.nm0
        public final Object invoke(r10 r10Var) {
            return ((AnonymousClass4) create(r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                CleanAssets cleanAssets = AndroidInitializeBoldSDK.this.cleanAssets;
                this.label = 1;
                if (cleanAssets.invoke(this) == objF) {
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
    @r40(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2", f = "AndroidInitializeBoldSDK.kt", l = {82, 85, Sdk.SDKError.Reason.INVALID_ASSET_URL_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2, reason: invalid class name and case insensitive filesystem */
    public static final class C01012 extends lt2 implements bn0 {
        final /* synthetic */ wv2 $publicApiEntry;
        final /* synthetic */ String $source;
        int I$0;
        long J$0;
        Object L$0;
        int label;
        final /* synthetic */ AndroidInitializeBoldSDK this$0;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @r40(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2$1", f = "AndroidInitializeBoldSDK.kt", l = {86, 93, 99, 100}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends lt2 implements bn0 {
            final /* synthetic */ boolean $isRetry;
            final /* synthetic */ String $source;
            long J$0;
            int label;
            final /* synthetic */ AndroidInitializeBoldSDK this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidInitializeBoldSDK androidInitializeBoldSDK, String str, boolean z, r10 r10Var) {
                super(2, r10Var);
                this.this$0 = androidInitializeBoldSDK;
                this.$source = str;
                this.$isRetry = z;
            }

            @Override // defpackage.ok
            public final r10 create(Object obj, r10 r10Var) {
                return new AnonymousClass1(this.this$0, this.$source, this.$isRetry, r10Var);
            }

            @Override // defpackage.bn0
            public final Object invoke(o20 o20Var, r10 r10Var) {
                return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:28:0x00d6, code lost:
            
                if (r1.invoke((gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse) r0, r22) != r8) goto L30;
             */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00c8 A[PHI: r0
              0x00c8: PHI (r0v18 java.lang.Object) = (r0v17 java.lang.Object), (r0v23 java.lang.Object) binds: [B:25:0x00c5, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // defpackage.ok
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objInvoke;
                long j;
                Object objRequest$default;
                Object objF = xz0.f();
                int i = this.label;
                if (i == 0) {
                    n32.b(obj);
                    AndroidInitializeBoldSDK androidInitializeBoldSDK = this.this$0;
                    String str = this.$source;
                    boolean z = this.$isRetry;
                    this.label = 1;
                    if (androidInitializeBoldSDK.initializationStart(str, z, this) != objF) {
                    }
                    return objF;
                }
                if (i == 1) {
                    n32.b(obj);
                } else {
                    if (i == 2) {
                        j = this.J$0;
                        n32.b(obj);
                        objInvoke = obj;
                        SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, "native_init_payload_build_time", fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                        RequestPolicy requestPolicyInvoke = this.this$0.getRequestPolicy.invoke();
                        GatewayClient gatewayClient = this.this$0.gatewayClient;
                        OperationType operationType = OperationType.INITIALIZATION;
                        this.label = 3;
                        objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient, null, (UniversalRequestOuterClass.UniversalRequest) objInvoke, requestPolicyInvoke, operationType, this, 1, null);
                        if (objRequest$default != objF) {
                            HandleGatewayInitializationResponse handleGatewayInitializationResponse = this.this$0.handleGatewayInitializationResponse;
                            this.label = 4;
                        }
                        return objF;
                    }
                    if (i != 3) {
                        if (i == 4) {
                            n32.b(obj);
                            return j03.a;
                        }
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj);
                    objRequest$default = obj;
                    HandleGatewayInitializationResponse handleGatewayInitializationResponse2 = this.this$0.handleGatewayInitializationResponse;
                    this.label = 4;
                }
                this.this$0.checkCanInitialize();
                this.this$0.warmStaticDeviceInfo();
                if (this.this$0.shouldUseFastInit.invoke()) {
                    this.this$0.warmNonInitSignals.invoke();
                }
                long jB = yv2.a.b();
                GetInitializationRequest getInitializationRequest = this.this$0.getInitializeRequest;
                this.J$0 = jB;
                this.label = 2;
                objInvoke = getInitializationRequest.invoke(this);
                if (objInvoke != objF) {
                    j = jB;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, "native_init_payload_build_time", fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                    RequestPolicy requestPolicyInvoke2 = this.this$0.getRequestPolicy.invoke();
                    GatewayClient gatewayClient2 = this.this$0.gatewayClient;
                    OperationType operationType2 = OperationType.INITIALIZATION;
                    this.label = 3;
                    objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient2, null, (UniversalRequestOuterClass.UniversalRequest) objInvoke, requestPolicyInvoke2, operationType2, this, 1, null);
                    if (objRequest$default != objF) {
                    }
                }
                return objF;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01012(wv2 wv2Var, AndroidInitializeBoldSDK androidInitializeBoldSDK, String str, r10 r10Var) {
            super(2, r10Var);
            this.$publicApiEntry = wv2Var;
            this.this$0 = androidInitializeBoldSDK;
            this.$source = str;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new C01012(this.$publicApiEntry, this.this$0, this.$source, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C01012) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00ab, code lost:
        
            if (r0.initializationSuccess(r10, r7, r3, r4, r16) != r6) goto L37;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00cd  */
        /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v7, types: [wv2] */
        /* JADX WARN: Type inference failed for: r1v3, types: [wv2] */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            long jB;
            int i;
            Object obj2;
            int i2;
            ?? r10;
            Object obj3;
            Object objF = xz0.f();
            int i3 = this.label;
            boolean z = true;
            try {
                if (i3 == 0) {
                    n32.b(obj);
                    jB = yv2.a.b();
                    Object objA = this.$publicApiEntry;
                    if (objA == null) {
                        objA = yv2.a.a(jB);
                    }
                    i = !this.this$0.sessionRepository.isFirstInitAttempt() ? 1 : 0;
                    OptimisticInitializationManager optimisticInitializationManager = this.this$0.optimisticInitializationManager;
                    this.L$0 = objA;
                    this.J$0 = jB;
                    this.I$0 = i;
                    this.label = 1;
                    if (optimisticInitializationManager.tryOptimisticCompletion(this) != objF) {
                        obj2 = objA;
                    }
                    return objF;
                }
                if (i3 == 1) {
                    int i4 = this.I$0;
                    jB = this.J$0;
                    Object obj4 = this.L$0;
                    n32.b(obj);
                    obj2 = obj4;
                    i = i4;
                } else {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            n32.b(obj);
                            return j03.a;
                        }
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = this.I$0;
                    jB = this.J$0;
                    r10 = this.L$0;
                    try {
                        n32.b(obj);
                        obj3 = r10;
                        AndroidInitializeBoldSDK androidInitializeBoldSDK = this.this$0;
                        yv2.a aVarA = yv2.a.a(jB);
                        int i5 = i2;
                        String str = this.$source;
                        boolean z2 = i5 != 0;
                        this.L$0 = null;
                        this.label = 3;
                    } catch (Exception e) {
                        e = e;
                        InitializationException from = InitializationException.Companion.parseFrom(e);
                        if (e instanceof GatewayException) {
                            this.this$0.sessionRepository.setShouldInitialize(false);
                        }
                        this.this$0.initializationFailure(r10, from, this.$source, i2 != 0);
                        return j03.a;
                    }
                }
                s80.a aVar = s80.b;
                long jT = u80.t(UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, w80.d);
                AndroidInitializeBoldSDK androidInitializeBoldSDK2 = this.this$0;
                String str2 = this.$source;
                if (i == 0) {
                    z = false;
                }
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(androidInitializeBoldSDK2, str2, z, null);
                this.L$0 = obj2;
                this.J$0 = jB;
                this.I$0 = i;
                this.label = 2;
                if (fw2.d(jT, anonymousClass1, this) != objF) {
                    i2 = i;
                    obj3 = obj2;
                    AndroidInitializeBoldSDK androidInitializeBoldSDK3 = this.this$0;
                    yv2.a aVarA2 = yv2.a.a(jB);
                    int i52 = i2;
                    String str3 = this.$source;
                    if (i52 != 0) {
                    }
                    this.L$0 = null;
                    this.label = 3;
                }
                return objF;
            } catch (Exception e2) {
                e = e2;
                i2 = i;
                r10 = obj2;
                InitializationException from2 = InitializationException.Companion.parseFrom(e);
                if (e instanceof GatewayException) {
                }
                this.this$0.initializationFailure(r10, from2, this.$source, i2 != 0);
                return j03.a;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK", f = "AndroidInitializeBoldSDK.kt", l = {Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE}, m = "tailStep")
    /* renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$tailStep$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01021 extends s10 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01021(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidInitializeBoldSDK.this.tailStep(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$warmStaticDeviceInfo$1", f = "AndroidInitializeBoldSDK.kt", l = {Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$warmStaticDeviceInfo$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01031 extends lt2 implements bn0 {
        long J$0;
        int label;

        public C01031(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidInitializeBoldSDK.this.new C01031(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C01031) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            long j;
            Object objB;
            boolean zG;
            Object objF = xz0.f();
            int i = this.label;
            try {
                if (i == 0) {
                    n32.b(obj);
                    long jB = yv2.a.b();
                    AndroidInitializeBoldSDK androidInitializeBoldSDK = AndroidInitializeBoldSDK.this;
                    try {
                        l32.a aVar = l32.b;
                        StaticDeviceInfoDataSource staticDeviceInfoDataSource = androidInitializeBoldSDK.staticDeviceInfoDataSource;
                        List<String> additionalStorePackagesList = androidInitializeBoldSDK.sessionRepository.getNativeConfiguration().getAdditionalStorePackagesList();
                        additionalStorePackagesList.getClass();
                        this.J$0 = jB;
                        this.label = 1;
                        obj = staticDeviceInfoDataSource.fetch(additionalStorePackagesList, this);
                        if (obj == objF) {
                            return objF;
                        }
                        j = jB;
                    } catch (Throwable th2) {
                        th = th2;
                        j = jB;
                        l32.a aVar2 = l32.b;
                        objB = l32.b(n32.a(th));
                        zG = l32.g(objB);
                        AndroidInitializeBoldSDK androidInitializeBoldSDK2 = AndroidInitializeBoldSDK.this;
                        if (zG) {
                        }
                    }
                } else {
                    if (i != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = this.J$0;
                    try {
                        n32.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        l32.a aVar22 = l32.b;
                        objB = l32.b(n32.a(th));
                        zG = l32.g(objB);
                        AndroidInitializeBoldSDK androidInitializeBoldSDK22 = AndroidInitializeBoldSDK.this;
                        if (zG) {
                        }
                    }
                }
                objB = l32.b(obj);
                zG = l32.g(objB);
                AndroidInitializeBoldSDK androidInitializeBoldSDK222 = AndroidInitializeBoldSDK.this;
                if (zG) {
                    androidInitializeBoldSDK222.warmStarted.set(false);
                    return j03.a;
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(androidInitializeBoldSDK222.sendDiagnosticEvent, "native_static_device_info_build_time", fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                return j03.a;
            } catch (CancellationException e) {
                throw e;
            }
        }
    }

    public AndroidInitializeBoldSDK(h20 h20Var, InitializeOMSDK initializeOMSDK, GetInitializationRequest getInitializationRequest, GetRequestPolicy getRequestPolicy, CleanAssets cleanAssets, HandleGatewayInitializationResponse handleGatewayInitializationResponse, DeliverModuleConfigs deliverModuleConfigs, GatewayClient gatewayClient, SessionRepository sessionRepository, EventObservers eventObservers, TriggerInitializeListener triggerInitializeListener, SendDiagnosticEvent sendDiagnosticEvent, DiagnosticEventRepository diagnosticEventRepository, StorageManager storageManager, SDKPropertiesManager sDKPropertiesManager, GetGameId getGameId, Logger logger, AndroidHandleFocusCounters androidHandleFocusCounters, OptimisticInitializationManager optimisticInitializationManager, GetIsModulesInitEnabled getIsModulesInitEnabled, WebViewProbe webViewProbe, StaticDeviceInfoDataSource staticDeviceInfoDataSource, o20 o20Var, WarmNonInitSignals warmNonInitSignals, ShouldUseFastInit shouldUseFastInit) {
        h20Var.getClass();
        initializeOMSDK.getClass();
        getInitializationRequest.getClass();
        getRequestPolicy.getClass();
        cleanAssets.getClass();
        handleGatewayInitializationResponse.getClass();
        deliverModuleConfigs.getClass();
        gatewayClient.getClass();
        sessionRepository.getClass();
        eventObservers.getClass();
        triggerInitializeListener.getClass();
        sendDiagnosticEvent.getClass();
        diagnosticEventRepository.getClass();
        storageManager.getClass();
        sDKPropertiesManager.getClass();
        getGameId.getClass();
        logger.getClass();
        androidHandleFocusCounters.getClass();
        optimisticInitializationManager.getClass();
        getIsModulesInitEnabled.getClass();
        webViewProbe.getClass();
        staticDeviceInfoDataSource.getClass();
        o20Var.getClass();
        warmNonInitSignals.getClass();
        shouldUseFastInit.getClass();
        this.defaultDispatcher = h20Var;
        this.initializeOM = initializeOMSDK;
        this.getInitializeRequest = getInitializationRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.cleanAssets = cleanAssets;
        this.handleGatewayInitializationResponse = handleGatewayInitializationResponse;
        this.deliverModuleConfigs = deliverModuleConfigs;
        this.gatewayClient = gatewayClient;
        this.sessionRepository = sessionRepository;
        this.eventObservers = eventObservers;
        this.triggerInitializeListener = triggerInitializeListener;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.storageManager = storageManager;
        this.sdkPropertiesManager = sDKPropertiesManager;
        this.getGameId = getGameId;
        this.logger = logger;
        this.handleFocusCounters = androidHandleFocusCounters;
        this.optimisticInitializationManager = optimisticInitializationManager;
        this.getIsModulesInitEnabled = getIsModulesInitEnabled;
        this.webViewProbe = webViewProbe;
        this.staticDeviceInfoDataSource = staticDeviceInfoDataSource;
        this.deviceInfoScope = o20Var;
        this.warmNonInitSignals = warmNonInitSignals;
        this.shouldUseFastInit = shouldUseFastInit;
        this.warmStarted = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkCanInitialize() throws InitializationException {
        if (this.sessionRepository.getShouldInitialize()) {
            if (this.getGameId.invoke() == null) {
                throw new InitializationException("gameId is null.", null, "invalid_game_id", "null", null, null, 50, null);
            }
        } else {
            InitializationException initializationError = this.sessionRepository.getInitializationError();
            if (initializationError == null) {
                throw new InitializationException(MSG_GATEWAY_DENIED, null, "gateway", "!sessionRepository.shouldInitialize", null, null, 50, null);
            }
        }
    }

    private final String getInitLog() {
        StringBuilder sb = new StringBuilder("Initializing SDK 4.21.0 42100 with game id ");
        sb.append(this.getGameId.invoke());
        sb.append(" in ");
        sb.append(this.sessionRepository.isTestModeEnabled() ? "test" : "production");
        sb.append(" mode, session ");
        sb.append(ProtobufExtensionsKt.toUUID(this.sessionRepository.getSessionId()));
        return sb.toString();
    }

    private final Map<String, String> getTags(InitializationException initializationException, String str, boolean z) {
        Map mapC = cc1.c();
        mapC.put("operation", OperationType.INITIALIZATION.toString());
        if (initializationException != null) {
        }
        mapC.put("source", str);
        mapC.put("is_retry", String.valueOf(z));
        mapC.put("new_api", String.valueOf(this.sessionRepository.getInitializationConfiguration() != null));
        mapC.put("modules_init_enabled", String.valueOf(this.getIsModulesInitEnabled.invoke()));
        if (initializationException != null && initializationException.getReasonDebug() != null) {
            mapC.put("reason_debug", initializationException.getReasonDebug());
        }
        return cc1.b(mapC);
    }

    public static /* synthetic */ Map getTags$default(AndroidInitializeBoldSDK androidInitializeBoldSDK, InitializationException initializationException, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            initializationException = null;
        }
        return androidInitializeBoldSDK.getTags(initializationException, str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializationFailure(wv2 wv2Var, InitializationException initializationException, String str, boolean z) {
        this.logger.error("Initialization failed: " + initializationException.getMessage(), initializationException);
        this.sessionRepository.setInitializationState(InitializationState.FAILED);
        this.sessionRepository.setInitializationError(initializationException);
        this.optimisticInitializationManager.onInitializationFinished(false);
        double dElapsedMillis = TimeExtensionsKt.elapsedMillis(wv2Var);
        this.triggerInitializeListener.error(initializationException);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_FAILURE_TIME, Double.valueOf(dElapsedMillis), getTags(initializationException, str, z), (Map) null, (AdObject) null, (Integer) null, initializationException.getErrorToken(), (MediationInfo) null, 184, (Object) null);
        this.deliverModuleConfigs.notifyFailure(initializationException.getMessage());
        setupDiagnosticEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object initializationStart(String str, boolean z, r10 r10Var) throws Throwable {
        this.logger.info(getInitLog());
        logNewPrivacyWasNotUsedIfNeeded();
        this.sdkPropertiesManager.setInitializationTime();
        this.sdkPropertiesManager.setInitializationTimeSinceEpoch();
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_STARTED, (Double) null, dc1.q(getTags$default(this, null, str, z, 1, null), cc1.f(xx2.a("kotlin_version", n71.f.toString()))), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
        this.sessionRepository.setInitializationState(InitializationState.INITIALIZING);
        Object objInvoke = this.eventObservers.invoke(r10Var);
        return objInvoke == xz0.f() ? objInvoke : j03.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x013b, code lost:
    
        if (tailStep("clean_assets", r6, r0) != r7) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0112 A[Catch: all -> 0x0157, PHI: r3 r4 r5
      0x0112: PHI (r3v16 wv2) = (r3v5 wv2), (r3v17 wv2) binds: [B:27:0x0079, B:42:0x010f] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r4v16 java.lang.String) = (r4v29 java.lang.String), (r4v30 java.lang.String) binds: [B:27:0x0079, B:42:0x010f] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r5v21 boolean) = (r5v8 boolean), (r5v22 boolean) binds: [B:27:0x0079, B:42:0x010f] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0157, blocks: (B:50:0x013e, B:52:0x0151, B:47:0x0128, B:44:0x0112, B:41:0x00fc, B:38:0x00f1), top: B:70:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0128 A[Catch: all -> 0x0157, PHI: r3 r4 r5
      0x0128: PHI (r3v15 wv2) = (r3v7 wv2), (r3v16 wv2) binds: [B:24:0x0065, B:45:0x0125] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r4v15 java.lang.String) = (r4v31 java.lang.String), (r4v32 java.lang.String) binds: [B:24:0x0065, B:45:0x0125] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r5v20 boolean) = (r5v11 boolean), (r5v21 boolean) binds: [B:24:0x0065, B:45:0x0125] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0157, blocks: (B:50:0x013e, B:52:0x0151, B:47:0x0128, B:44:0x0112, B:41:0x00fc, B:38:0x00f1), top: B:70:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.unity3d.ads.core.domain.AndroidInitializeBoldSDK] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object initializationSuccess(wv2 wv2Var, wv2 wv2Var2, String str, boolean z, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        boolean z2;
        wv2 wv2Var3;
        String str2;
        String str3;
        String str4;
        AnonymousClass3 anonymousClass3;
        String str5;
        AnonymousClass2 anonymousClass2;
        InitializeOMSDK initializeOMSDK;
        ?? r5;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            str2 = -2147483648;
            r5 = i & Integer.MIN_VALUE;
            if (r5 != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object obj = anonymousClass12.result;
        Object objF = xz0.f();
        ?? r3 = anonymousClass12.label;
        if (r3 == 0) {
            n32.b(obj);
            this.logger.info("Initialized successfully");
            double dElapsedMillis = TimeExtensionsKt.elapsedMillis(wv2Var);
            this.sessionRepository.setInitializationLatency((int) TimeExtensionsKt.elapsedMillis(wv2Var2));
            this.optimisticInitializationManager.onInitializationFinished(true);
            this.sessionRepository.setInitializationState(InitializationState.INITIALIZED);
            this.triggerInitializeListener.success();
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_SUCCESS_TIME, fn.b(dElapsedMillis), getTags$default(this, null, str, z, 1, null), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
            try {
                this.handleFocusCounters.invoke();
                initializeOMSDK = this.initializeOM;
                wv2Var3 = wv2Var;
                try {
                    anonymousClass12.L$0 = wv2Var3;
                    str2 = str;
                } catch (Throwable th) {
                    th = th;
                    str2 = str;
                    z2 = z;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_init_total_time", fn.b(TimeExtensionsKt.elapsedMillis(wv2Var3)), getTags$default(this, null, str2, z2, 1, null), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                wv2Var3 = wv2Var;
            }
            try {
                anonymousClass12.L$1 = str2;
                z2 = z;
                try {
                    anonymousClass12.Z$0 = z2;
                    anonymousClass12.label = 1;
                    str5 = str2;
                    if (initializeOMSDK.invoke(anonymousClass12) != objF) {
                        anonymousClass2 = new AnonymousClass2(null);
                        anonymousClass12.L$0 = wv2Var3;
                        anonymousClass12.L$1 = str5;
                        anonymousClass12.Z$0 = z2;
                        anonymousClass12.label = 2;
                        str4 = str5;
                        if (tailStep("storage_initialized", anonymousClass2, anonymousClass12) == objF) {
                        }
                    }
                    return objF;
                } catch (Throwable th3) {
                    th = th3;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_init_total_time", fn.b(TimeExtensionsKt.elapsedMillis(wv2Var3)), getTags$default(this, null, str2, z2, 1, null), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                z2 = z;
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_init_total_time", fn.b(TimeExtensionsKt.elapsedMillis(wv2Var3)), getTags$default(this, null, str2, z2, 1, null), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                throw th;
            }
        }
        try {
            if (r3 == 1) {
                boolean z3 = anonymousClass12.Z$0;
                String str6 = (String) anonymousClass12.L$1;
                wv2 wv2Var4 = (wv2) anonymousClass12.L$0;
                n32.b(obj);
                z2 = z3;
                wv2Var3 = wv2Var4;
                str5 = str6;
                anonymousClass2 = new AnonymousClass2(null);
                anonymousClass12.L$0 = wv2Var3;
                anonymousClass12.L$1 = str5;
                anonymousClass12.Z$0 = z2;
                anonymousClass12.label = 2;
                str4 = str5;
                if (tailStep("storage_initialized", anonymousClass2, anonymousClass12) == objF) {
                    anonymousClass3 = new AnonymousClass3(null);
                    anonymousClass12.L$0 = wv2Var3;
                    anonymousClass12.L$1 = str4;
                    anonymousClass12.Z$0 = z2;
                    anonymousClass12.label = 3;
                    str3 = str4;
                    if (tailStep("persist_config", anonymousClass3, anonymousClass12) == objF) {
                    }
                }
                return objF;
            }
            if (r3 == 2) {
                boolean z4 = anonymousClass12.Z$0;
                String str7 = (String) anonymousClass12.L$1;
                wv2 wv2Var5 = (wv2) anonymousClass12.L$0;
                n32.b(obj);
                z2 = z4;
                wv2Var3 = wv2Var5;
                str4 = str7;
                anonymousClass3 = new AnonymousClass3(null);
                anonymousClass12.L$0 = wv2Var3;
                anonymousClass12.L$1 = str4;
                anonymousClass12.Z$0 = z2;
                anonymousClass12.label = 3;
                str3 = str4;
                if (tailStep("persist_config", anonymousClass3, anonymousClass12) == objF) {
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(null);
                    anonymousClass12.L$0 = wv2Var3;
                    anonymousClass12.L$1 = str3;
                    anonymousClass12.Z$0 = z2;
                    anonymousClass12.label = 4;
                    str2 = str3;
                }
                return objF;
            }
            if (r3 != 3) {
                if (r3 != 4) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z5 = anonymousClass12.Z$0;
                String str8 = (String) anonymousClass12.L$1;
                wv2 wv2Var6 = (wv2) anonymousClass12.L$0;
                n32.b(obj);
                z2 = z5;
                wv2Var3 = wv2Var6;
                str2 = str8;
                setupDiagnosticEvents();
                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getEnableWebViewProbe()) {
                    this.webViewProbe.invoke();
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_init_total_time", fn.b(TimeExtensionsKt.elapsedMillis(wv2Var3)), getTags$default(this, null, str2, z2, 1, null), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                return j03.a;
            }
            boolean z6 = anonymousClass12.Z$0;
            String str9 = (String) anonymousClass12.L$1;
            wv2 wv2Var7 = (wv2) anonymousClass12.L$0;
            n32.b(obj);
            z2 = z6;
            wv2Var3 = wv2Var7;
            str3 = str9;
            AnonymousClass4 anonymousClass42 = new AnonymousClass4(null);
            anonymousClass12.L$0 = wv2Var3;
            anonymousClass12.L$1 = str3;
            anonymousClass12.Z$0 = z2;
            anonymousClass12.label = 4;
            str2 = str3;
        } catch (Throwable th5) {
            th = th5;
            z2 = r3;
            wv2Var3 = r5;
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_init_total_time", fn.b(TimeExtensionsKt.elapsedMillis(wv2Var3)), getTags$default(this, null, str2, z2, 1, null), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
            throw th;
        }
    }

    private final void logNewPrivacyWasNotUsedIfNeeded() {
        if (this.sessionRepository.getInitializationConfiguration() != null && UnityAds.getUserConsent() == null && UnityAds.getUserOptOut() == null && UnityAds.getNonBehavioral() == null) {
            this.logger.info("The new UnityAds SDK initialization was used without the new privacy APIs. Use the new privacy APIs to update privacy consent handling.");
        }
    }

    private final void setupDiagnosticEvents() {
        NativeConfigurationOuterClass.DiagnosticEventsConfiguration diagnosticEvents = this.sessionRepository.getNativeConfiguration().getDiagnosticEvents();
        DiagnosticEventRepository diagnosticEventRepository = this.diagnosticEventRepository;
        diagnosticEvents.getClass();
        diagnosticEventRepository.configure(diagnosticEvents);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object tailStep(String str, nm0 nm0Var, r10 r10Var) throws Throwable {
        C01021 c01021;
        Object objB;
        if (r10Var instanceof C01021) {
            c01021 = (C01021) r10Var;
            int i = c01021.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01021.label = i - Integer.MIN_VALUE;
            } else {
                c01021 = new C01021(r10Var);
            }
        }
        Object obj = c01021.result;
        Object objF = xz0.f();
        int i2 = c01021.label;
        try {
            if (i2 == 0) {
                n32.b(obj);
                l32.a aVar = l32.b;
                c01021.L$0 = str;
                c01021.label = 1;
                if (nm0Var.invoke(c01021) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = (String) c01021.L$0;
                n32.b(obj);
            }
            objB = l32.b(j03.a);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            this.logger.error("Initialization tail step " + str + " failed", thE);
        }
        return j03.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void warmStaticDeviceInfo() {
        if (this.warmStarted.compareAndSet(false, true)) {
            bo.d(this.deviceInfoScope, null, null, new C01031(null), 3, null);
        }
    }

    @Override // com.unity3d.ads.core.domain.InitializeBoldSDK
    public Object invoke(String str, wv2 wv2Var, r10 r10Var) {
        Object objG = zn.g(this.defaultDispatcher, new C01012(wv2Var, this, str, null), r10Var);
        return objG == xz0.f() ? objG : j03.a;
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
