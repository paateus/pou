package com.unity3d.ads.core.domain;

import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.core.data.manager.TransactionEventManager;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.adquality.InitializeAdQuality;
import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;
import com.unity3d.ads.core.domain.events.AdRevenueObserver;
import com.unity3d.ads.core.domain.events.LifecycleEventObserver;
import com.unity3d.ads.core.domain.events.MaxAdRevenueObserver;
import com.unity3d.ads.core.extensions.ErrorExtensionsKt;
import defpackage.bn0;
import defpackage.bo;
import defpackage.es2;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import gatewayprotocol.v1.NativeConfigurationKt;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidHandleGatewayInitializationResponse implements HandleGatewayInitializationResponse {
    private final AdRevenueObserver adRevenueObserver;
    private final CoherenceLibraryManager coherenceLibraryManager;
    private final o20 coherenceScope;
    private final NativeConfigurationOuterClass.NativeConfiguration defaultNativeConfiguration;
    private final DeliverModuleConfigs deliverModuleConfigs;
    private final GetSafeguardedInitializationPolicy getSafeguardedInitializationPolicy;
    private final HandleDebugSettings handleDebugSettings;
    private final InitializeAdQuality initializeAdQuality;
    private final LifecycleEventObserver lifecycleEventObserver;
    private final MaxAdRevenueObserver maxAdRevenueObserver;
    private final o20 sdkScope;
    private final SessionRepository sessionRepository;
    private final TransactionEventManager transactionEventManager;
    private final TriggerInitializationCompletedRequest triggerInitializationCompletedRequest;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse$invoke$4", f = "AndroidHandleGatewayInitializationResponse.kt", l = {96}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse$invoke$4, reason: invalid class name */
    public static final class AnonymousClass4 extends lt2 implements bn0 {
        int label;

        public AnonymousClass4(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidHandleGatewayInitializationResponse.this.new AnonymousClass4(r10Var);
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
                TriggerInitializationCompletedRequest triggerInitializationCompletedRequest = AndroidHandleGatewayInitializationResponse.this.triggerInitializationCompletedRequest;
                this.label = 1;
                if (triggerInitializationCompletedRequest.invoke(this) == objF) {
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
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse$invoke$5", f = "AndroidHandleGatewayInitializationResponse.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse$invoke$5, reason: invalid class name */
    public static final class AnonymousClass5 extends lt2 implements bn0 {
        final /* synthetic */ InitializationResponseOuterClass.InitializationResponse $initResponse;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(InitializationResponseOuterClass.InitializationResponse initializationResponse, r10 r10Var) {
            super(2, r10Var);
            this.$initResponse = initializationResponse;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidHandleGatewayInitializationResponse.this.new AnonymousClass5(this.$initResponse, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass5) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            CoherenceLibraryManager coherenceLibraryManager = AndroidHandleGatewayInitializationResponse.this.coherenceLibraryManager;
            byte[] byteArray = this.$initResponse.getNativeConfiguration().getDataLibraryWasmModule().toByteArray();
            byteArray.getClass();
            coherenceLibraryManager.initialize(byteArray);
            return j03.a;
        }
    }

    public AndroidHandleGatewayInitializationResponse(TransactionEventManager transactionEventManager, AdRevenueObserver adRevenueObserver, MaxAdRevenueObserver maxAdRevenueObserver, LifecycleEventObserver lifecycleEventObserver, TriggerInitializationCompletedRequest triggerInitializationCompletedRequest, SessionRepository sessionRepository, o20 o20Var, HandleDebugSettings handleDebugSettings, GetSafeguardedInitializationPolicy getSafeguardedInitializationPolicy, NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration, InitializeAdQuality initializeAdQuality, DeliverModuleConfigs deliverModuleConfigs, CoherenceLibraryManager coherenceLibraryManager, o20 o20Var2) {
        transactionEventManager.getClass();
        adRevenueObserver.getClass();
        maxAdRevenueObserver.getClass();
        lifecycleEventObserver.getClass();
        triggerInitializationCompletedRequest.getClass();
        sessionRepository.getClass();
        o20Var.getClass();
        handleDebugSettings.getClass();
        getSafeguardedInitializationPolicy.getClass();
        nativeConfiguration.getClass();
        initializeAdQuality.getClass();
        deliverModuleConfigs.getClass();
        coherenceLibraryManager.getClass();
        o20Var2.getClass();
        this.transactionEventManager = transactionEventManager;
        this.adRevenueObserver = adRevenueObserver;
        this.maxAdRevenueObserver = maxAdRevenueObserver;
        this.lifecycleEventObserver = lifecycleEventObserver;
        this.triggerInitializationCompletedRequest = triggerInitializationCompletedRequest;
        this.sessionRepository = sessionRepository;
        this.sdkScope = o20Var;
        this.handleDebugSettings = handleDebugSettings;
        this.getSafeguardedInitializationPolicy = getSafeguardedInitializationPolicy;
        this.defaultNativeConfiguration = nativeConfiguration;
        this.initializeAdQuality = initializeAdQuality;
        this.deliverModuleConfigs = deliverModuleConfigs;
        this.coherenceLibraryManager = coherenceLibraryManager;
        this.coherenceScope = o20Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0228  */
    @Override // com.unity3d.ads.core.domain.HandleGatewayInitializationResponse
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(UniversalResponseOuterClass.UniversalResponse universalResponse, r10 r10Var) throws GatewayException, InitializationException {
        String universalRequestUrl;
        if (universalResponse.hasPayload() && universalResponse.getPayload().hasInitializationResponse() && universalResponse.getPayload().getInitializationResponse().hasError()) {
            ErrorOuterClass.PublicErrorCode errorCode = universalResponse.getPayload().getInitializationResponse().getError().getErrorCode();
            errorCode.getClass();
            String initErrorMsg = UnityAdsErrorKt.getInitErrorMsg(errorCode, this.sessionRepository.getGameId());
            if (initErrorMsg == null) {
                initErrorMsg = universalResponse.getPayload().getInitializationResponse().getError().getErrorText();
            }
            String str = initErrorMsg;
            str.getClass();
            IllegalStateException illegalStateException = new IllegalStateException(universalResponse.getPayload().getInitializationResponse().getError().getErrorText());
            String errorText = universalResponse.getPayload().getInitializationResponse().getError().getErrorText();
            ErrorOuterClass.PublicErrorCode errorCode2 = universalResponse.getPayload().getInitializationResponse().getError().getErrorCode();
            ErrorOuterClass.Error error = universalResponse.getPayload().getInitializationResponse().getError();
            error.getClass();
            throw new GatewayException(str, illegalStateException, "gateway_initialization", errorText, errorCode2, ErrorExtensionsKt.getErrorTokenOrNull(error));
        }
        if (universalResponse.hasError()) {
            ErrorOuterClass.PublicErrorCode errorCode3 = universalResponse.getError().getErrorCode();
            errorCode3.getClass();
            String initErrorMsg2 = UnityAdsErrorKt.getInitErrorMsg(errorCode3, this.sessionRepository.getGameId());
            if (initErrorMsg2 == null) {
                initErrorMsg2 = universalResponse.getError().getErrorText();
            }
            String str2 = initErrorMsg2;
            str2.getClass();
            IllegalStateException illegalStateException2 = new IllegalStateException(universalResponse.getError().getErrorText());
            String errorText2 = universalResponse.getError().getErrorText();
            ErrorOuterClass.PublicErrorCode errorCode4 = universalResponse.getError().getErrorCode();
            ErrorOuterClass.Error error2 = universalResponse.getError();
            error2.getClass();
            throw new InitializationException(str2, illegalStateException2, "gateway_initialization", errorText2, errorCode4, ErrorExtensionsKt.getErrorTokenOrNull(error2));
        }
        if (!universalResponse.hasPayload() || !universalResponse.getPayload().hasInitializationResponse()) {
            throw new InitializationException(UnityAdsErrorKt.MSG_INIT_FAIL_PARSING_ERROR, null, "gateway", "No payload", ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_INIT_PROTO, null, 34, null);
        }
        InitializationResponseOuterClass.InitializationResponse initializationResponse = universalResponse.getPayload().getInitializationResponse();
        SessionRepository sessionRepository = this.sessionRepository;
        NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration = initializationResponse.getNativeConfiguration();
        nativeConfiguration.getClass();
        NativeConfigurationKt.Dsl.Companion companion = NativeConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.NativeConfiguration.Builder builder = nativeConfiguration.toBuilder();
        builder.getClass();
        NativeConfigurationKt.Dsl dsl_create = companion._create(builder);
        dsl_create.setInitPolicy(this.getSafeguardedInitializationPolicy.invoke(dsl_create.getInitPolicy()));
        dsl_create.setMaxExtrasSizeKb(dsl_create.getMaxExtrasSizeKb() == 0 ? this.defaultNativeConfiguration.getMaxExtrasSizeKb() : dsl_create.getMaxExtrasSizeKb());
        sessionRepository.setNativeConfiguration(dsl_create._build());
        if (initializationResponse.hasUniversalRequestUrl() && (universalRequestUrl = initializationResponse.getUniversalRequestUrl()) != null && universalRequestUrl.length() != 0) {
            SessionRepository sessionRepository2 = this.sessionRepository;
            String universalRequestUrl2 = initializationResponse.getUniversalRequestUrl();
            universalRequestUrl2.getClass();
            sessionRepository2.setGatewayUrl(universalRequestUrl2);
        }
        List<InitializationResponseOuterClass.RequestUrlOverride> requestUrlOverridesList = initializationResponse.getRequestUrlOverridesList();
        if (requestUrlOverridesList != null) {
            this.sessionRepository.setRequestUrlOverrides(requestUrlOverridesList);
        }
        if (initializationResponse.getTriggerInitializationCompletedRequest()) {
            bo.d(this.sdkScope, null, null, new AnonymousClass4(null), 3, null);
        }
        if (initializationResponse.getNativeConfiguration().getEnableIapEvent()) {
            this.transactionEventManager.invoke();
        }
        if (initializationResponse.getNativeConfiguration().getFeatureFlags().getCollectIlrData()) {
            this.adRevenueObserver.invoke();
        }
        this.maxAdRevenueObserver.invoke();
        if (initializationResponse.getNativeConfiguration().getFeatureFlags().getCollectLifecycleEvents()) {
            this.lifecycleEventObserver.invoke();
        }
        if (initializationResponse.getNativeConfiguration().getFeatureFlags().getEnableCoherenceLibrary()) {
            bo.d(this.coherenceScope, null, null, new AnonymousClass5(initializationResponse, null), 3, null);
        }
        if (initializationResponse.getNativeConfiguration().hasDebugSettings()) {
            HandleDebugSettings handleDebugSettings = this.handleDebugSettings;
            NativeConfigurationOuterClass.DebugSettings debugSettings = initializationResponse.getNativeConfiguration().getDebugSettings();
            debugSettings.getClass();
            handleDebugSettings.invoke(debugSettings);
        }
        String levelPlayAppKey = initializationResponse.getNativeConfiguration().getLevelPlayAppKey();
        if (initializationResponse.getNativeConfiguration().hasLevelPlayAppKey()) {
            levelPlayAppKey.getClass();
            if (!es2.f0(levelPlayAppKey)) {
                this.initializeAdQuality.invoke(levelPlayAppKey, this.sessionRepository.getSessionToken());
            } else if (initializationResponse.getNativeConfiguration().getFeatureFlags().getShouldInitAdqWithGameId()) {
                this.initializeAdQuality.invokeWithGameId(this.sessionRepository.getSessionToken());
            }
        }
        this.deliverModuleConfigs.invoke(initializationResponse);
        return j03.a;
    }
}
