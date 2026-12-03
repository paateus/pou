package com.unity3d.services;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.InitializationConfiguration;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.GetAdObject;
import com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetGameId;
import com.unity3d.ads.core.domain.GetHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.InternalLoadListener;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.ShouldAllowInitialization;
import com.unity3d.ads.core.domain.TokenNumberProvider;
import com.unity3d.ads.core.domain.ValidateExtrasSize;
import com.unity3d.ads.core.domain.om.OmFinishSession;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.LogLevelKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.di.ServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ao;
import defpackage.b21;
import defpackage.bn0;
import defpackage.bo;
import defpackage.cc1;
import defpackage.d50;
import defpackage.dc1;
import defpackage.fn;
import defpackage.g12;
import defpackage.i81;
import defpackage.j03;
import defpackage.k21;
import defpackage.k81;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class UnityAdsSDK implements IServiceComponent {
    private b21 initializationJob;
    private final IServiceProvider serviceProvider;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.UnityAdsSDK$finishOMIDSession$1", f = "UnityAdsSDK.kt", l = {245}, m = "invokeSuspend")
    /* renamed from: com.unity3d.services.UnityAdsSDK$finishOMIDSession$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ g81 $getAdObject$delegate;
        final /* synthetic */ g81 $omFinishSession$delegate;
        final /* synthetic */ o20 $omidScope;
        final /* synthetic */ String $opportunityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, o20 o20Var, g81 g81Var, g81 g81Var2, r10 r10Var) {
            super(2, r10Var);
            this.$opportunityId = str;
            this.$omidScope = o20Var;
            this.$getAdObject$delegate = g81Var;
            this.$omFinishSession$delegate = g81Var2;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass1(this.$opportunityId, this.$omidScope, this.$getAdObject$delegate, this.$omFinishSession$delegate, r10Var);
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
                AdObject adObjectInvoke = UnityAdsSDK.finishOMIDSession$lambda$21(this.$getAdObject$delegate).invoke(this.$opportunityId);
                if (adObjectInvoke != null) {
                    OmFinishSession omFinishSessionFinishOMIDSession$lambda$22 = UnityAdsSDK.finishOMIDSession$lambda$22(this.$omFinishSession$delegate);
                    this.label = 1;
                    if (omFinishSessionFinishOMIDSession$lambda$22.invoke(adObjectInvoke, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            p20.d(this.$omidScope, null, 1, null);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.UnityAdsSDK$getToken$1", f = "UnityAdsSDK.kt", l = {166}, m = "invokeSuspend")
    /* renamed from: com.unity3d.services.UnityAdsSDK$getToken$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01671 extends lt2 implements bn0 {
        int label;

        public C01671(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return UnityAdsSDK.this.new C01671(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C01671) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    n32.b(obj);
                    return obj;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            UnityAdsSDK unityAdsSDK = UnityAdsSDK.this;
            this.label = 1;
            Object objFetchToken = unityAdsSDK.fetchToken("true", this);
            return objFetchToken == objF ? objF : objFetchToken;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.UnityAdsSDK$getToken$2", f = "UnityAdsSDK.kt", l = {182}, m = "invokeSuspend")
    /* renamed from: com.unity3d.services.UnityAdsSDK$getToken$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ g81 $getAsyncHeaderBiddingToken$delegate;
        final /* synthetic */ o20 $getTokenScope;
        final /* synthetic */ IUnityAdsTokenListener $listener;
        final /* synthetic */ TokenConfiguration $tokenConfiguration;
        final /* synthetic */ g81 $tokenNumberProvider$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TokenConfiguration tokenConfiguration, IUnityAdsTokenListener iUnityAdsTokenListener, o20 o20Var, g81 g81Var, g81 g81Var2, r10 r10Var) {
            super(2, r10Var);
            this.$tokenConfiguration = tokenConfiguration;
            this.$listener = iUnityAdsTokenListener;
            this.$getTokenScope = o20Var;
            this.$getAsyncHeaderBiddingToken$delegate = g81Var;
            this.$tokenNumberProvider$delegate = g81Var2;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass2(this.$tokenConfiguration, this.$listener, this.$getTokenScope, this.$getAsyncHeaderBiddingToken$delegate, this.$tokenNumberProvider$delegate, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                GetAsyncHeaderBiddingToken token$lambda$12 = UnityAdsSDK.getToken$lambda$12(this.$getAsyncHeaderBiddingToken$delegate);
                int iInvoke = UnityAdsSDK.getToken$lambda$11(this.$tokenNumberProvider$delegate).invoke();
                TokenConfiguration tokenConfiguration = this.$tokenConfiguration;
                IUnityAdsTokenListener iUnityAdsTokenListener = this.$listener;
                this.label = 1;
                if (token$lambda$12.invoke(iInvoke, tokenConfiguration, iUnityAdsTokenListener, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            p20.d(this.$getTokenScope, null, 1, null);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.UnityAdsSDK$load$1", f = "UnityAdsSDK.kt", l = {146}, m = "invokeSuspend")
    /* renamed from: com.unity3d.services.UnityAdsSDK$load$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01681 extends lt2 implements bn0 {
        final /* synthetic */ UnityBannerSize $bannerSize;
        final /* synthetic */ g81 $context$delegate;
        final /* synthetic */ InternalLoadListener $listener;
        final /* synthetic */ UnityAdsLoadOptions $loadOptions;
        final /* synthetic */ o20 $loadScope;
        final /* synthetic */ String $placementId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01681(String str, UnityAdsLoadOptions unityAdsLoadOptions, InternalLoadListener internalLoadListener, UnityBannerSize unityBannerSize, o20 o20Var, g81 g81Var, r10 r10Var) {
            super(2, r10Var);
            this.$placementId = str;
            this.$loadOptions = unityAdsLoadOptions;
            this.$listener = internalLoadListener;
            this.$bannerSize = unityBannerSize;
            this.$loadScope = o20Var;
            this.$context$delegate = g81Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return UnityAdsSDK.this.new C01681(this.$placementId, this.$loadOptions, this.$listener, this.$bannerSize, this.$loadScope, this.$context$delegate, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C01681) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            C01681 c01681;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                LegacyLoadUseCase legacyLoadUseCase = (LegacyLoadUseCase) UnityAdsSDK.this.getServiceProvider().getRegistry().getService("", g12.b(LegacyLoadUseCase.class));
                Context contextLoad$lambda$9 = UnityAdsSDK.load$lambda$9(this.$context$delegate);
                String str = this.$placementId;
                UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
                InternalLoadListener internalLoadListener = this.$listener;
                UnityBannerSize unityBannerSize = this.$bannerSize;
                this.label = 1;
                c01681 = this;
                if (legacyLoadUseCase.invoke(contextLoad$lambda$9, str, unityAdsLoadOptions, internalLoadListener, unityBannerSize, c01681) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                c01681 = this;
            }
            p20.d(c01681.$loadScope, null, 1, null);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.UnityAdsSDK$show$1", f = "UnityAdsSDK.kt", l = {156}, m = "invokeSuspend")
    /* renamed from: com.unity3d.services.UnityAdsSDK$show$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01691 extends lt2 implements bn0 {
        final /* synthetic */ Listeners $listener;
        final /* synthetic */ String $placementId;
        final /* synthetic */ LegacyShowUseCase $showBoldSDK;
        final /* synthetic */ UnityAdsShowOptions $showOptions;
        final /* synthetic */ o20 $showScope;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01691(LegacyShowUseCase legacyShowUseCase, String str, UnityAdsShowOptions unityAdsShowOptions, Listeners listeners, o20 o20Var, r10 r10Var) {
            super(2, r10Var);
            this.$showBoldSDK = legacyShowUseCase;
            this.$placementId = str;
            this.$showOptions = unityAdsShowOptions;
            this.$listener = listeners;
            this.$showScope = o20Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new C01691(this.$showBoldSDK, this.$placementId, this.$showOptions, this.$listener, this.$showScope, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C01691) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                LegacyShowUseCase legacyShowUseCase = this.$showBoldSDK;
                String str = this.$placementId;
                UnityAdsShowOptions unityAdsShowOptions = this.$showOptions;
                Listeners listeners = this.$listener;
                this.label = 1;
                if (legacyShowUseCase.invoke(str, unityAdsShowOptions, listeners, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            p20.d(this.$showScope, null, 1, null);
            return j03.a;
        }
    }

    public /* synthetic */ UnityAdsSDK(IServiceProvider iServiceProvider, int i, d50 d50Var) {
        this((i & 1) != 0 ? ServiceProvider.INSTANCE : iServiceProvider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchToken(String str, r10 r10Var) {
        String str2;
        String str3;
        String str4;
        k81 k81Var = k81.c;
        final String str5 = "";
        g81 g81VarB = i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.TokenNumberProvider, java.lang.Object] */
            @Override // defpackage.lm0
            public final TokenNumberProvider invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, g12.b(TokenNumberProvider.class));
            }
        });
        g81 g81VarB2 = i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.GetHeaderBiddingToken, java.lang.Object] */
            @Override // defpackage.lm0
            public final GetHeaderBiddingToken invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, g12.b(GetHeaderBiddingToken.class));
            }
        });
        g81 g81VarB3 = i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.GetInitializationState, java.lang.Object] */
            @Override // defpackage.lm0
            public final GetInitializationState invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, g12.b(GetInitializationState.class));
            }
        });
        g81 g81VarB4 = i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$4
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
            @Override // defpackage.lm0
            public final SendDiagnosticEvent invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, g12.b(SendDiagnosticEvent.class));
            }
        });
        g81 g81VarB5 = i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$5
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.log.Logger, java.lang.Object] */
            @Override // defpackage.lm0
            public final Logger invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, g12.b(Logger.class));
            }
        });
        long jB = yv2.a.b();
        SendDiagnosticEvent.DefaultImpls.invoke$default(fetchToken$lambda$16(g81VarB4), DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_STARTED, (Double) null, dc1.l(xx2.a("sync", str), xx2.a("state", GetInitializationState.DefaultImpls.invoke$default(fetchToken$lambda$15(g81VarB3), false, 1, null).toString())), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
        if (GetInitializationState.DefaultImpls.invoke$default(fetchToken$lambda$15(g81VarB3), false, 1, null) != InitializationState.INITIALIZED) {
            str2 = "not_initialized";
            str3 = null;
            str4 = null;
        } else {
            try {
                str4 = (String) ao.b(null, new UnityAdsSDK$fetchToken$token$1(g81VarB2, g81VarB, null), 1, null);
                str2 = null;
                str3 = null;
            } catch (Exception e) {
                String shortenedStackTrace$default = ExceptionExtensionsKt.getShortenedStackTrace$default(e, 0, 1, null);
                str2 = "uncaught_exception";
                str3 = shortenedStackTrace$default;
                str4 = null;
            }
        }
        SendDiagnosticEvent sendDiagnosticEventFetchToken$lambda$16 = fetchToken$lambda$16(g81VarB4);
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = str4 == null ? DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_FAILURE_TIME : DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_SUCCESS_TIME;
        Double dB = fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB)));
        Map mapC = cc1.c();
        mapC.put("sync", str);
        mapC.put("state", GetInitializationState.DefaultImpls.invoke$default(fetchToken$lambda$15(g81VarB3), false, 1, null).toString());
        if (str2 != null) {
        }
        if (str3 != null) {
            mapC.put("reason_debug", str3);
        }
        j03 j03Var = j03.a;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEventFetchToken$lambda$16, diagnosticEventType, dB, cc1.b(mapC), (Map) null, (AdObject) null, fn.c(fetchToken$lambda$13(g81VarB).invoke()), (ByteString) null, (MediationInfo) null, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, (Object) null);
        if (str4 == null) {
            Logger.DefaultImpls.error$default(fetchToken$lambda$17(g81VarB5), "Returned nil token due to: " + str2, null, 2, null);
        } else {
            fetchToken$lambda$17(g81VarB5).info("Generated a valid token.");
        }
        return str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TokenNumberProvider fetchToken$lambda$13(g81 g81Var) {
        return (TokenNumberProvider) g81Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetHeaderBiddingToken fetchToken$lambda$14(g81 g81Var) {
        return (GetHeaderBiddingToken) g81Var.getValue();
    }

    private static final GetInitializationState fetchToken$lambda$15(g81 g81Var) {
        return (GetInitializationState) g81Var.getValue();
    }

    private static final SendDiagnosticEvent fetchToken$lambda$16(g81 g81Var) {
        return (SendDiagnosticEvent) g81Var.getValue();
    }

    private static final Logger fetchToken$lambda$17(g81 g81Var) {
        return (Logger) g81Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAdObject finishOMIDSession$lambda$21(g81 g81Var) {
        return (GetAdObject) g81Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmFinishSession finishOMIDSession$lambda$22(g81 g81Var) {
        return (OmFinishSession) g81Var.getValue();
    }

    private static final GetGameId getToken$lambda$10(g81 g81Var) {
        return (GetGameId) g81Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TokenNumberProvider getToken$lambda$11(g81 g81Var) {
        return (TokenNumberProvider) g81Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAsyncHeaderBiddingToken getToken$lambda$12(g81 g81Var) {
        return (GetAsyncHeaderBiddingToken) g81Var.getValue();
    }

    public static /* synthetic */ b21 initialize$default(UnityAdsSDK unityAdsSDK, String str, String str2, InitializationConfiguration initializationConfiguration, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "api";
        }
        if ((i & 4) != 0) {
            initializationConfiguration = null;
        }
        return unityAdsSDK.initialize(str, str2, initializationConfiguration);
    }

    private static final ShouldAllowInitialization initialize$lambda$7$lambda$0(g81 g81Var) {
        return (ShouldAllowInitialization) g81Var.getValue();
    }

    private static final SessionRepository initialize$lambda$7$lambda$4$lambda$1(g81 g81Var) {
        return (SessionRepository) g81Var.getValue();
    }

    private static final ValidateExtrasSize initialize$lambda$7$lambda$4$lambda$2(g81 g81Var) {
        return (ValidateExtrasSize) g81Var.getValue();
    }

    private static final Logger initialize$lambda$7$lambda$4$lambda$3(g81 g81Var) {
        return (Logger) g81Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InitializeBoldSDK initialize$lambda$7$lambda$5(g81 g81Var) {
        return (InitializeBoldSDK) g81Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SendDiagnosticEvent initialize$lambda$7$lambda$6(g81 g81Var) {
        return (SendDiagnosticEvent) g81Var.getValue();
    }

    public static /* synthetic */ b21 load$default(UnityAdsSDK unityAdsSDK, String str, UnityAdsLoadOptions unityAdsLoadOptions, InternalLoadListener internalLoadListener, UnityBannerSize unityBannerSize, int i, Object obj) {
        if ((i & 8) != 0) {
            unityBannerSize = null;
        }
        return unityAdsSDK.load(str, unityAdsLoadOptions, internalLoadListener, unityBannerSize);
    }

    private static final GetGameId load$lambda$8(g81 g81Var) {
        return (GetGameId) g81Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context load$lambda$9(g81 g81Var) {
        return (Context) g81Var.getValue();
    }

    private static final SendDiagnosticEvent sendBannerDestroyed$lambda$23(g81 g81Var) {
        return (SendDiagnosticEvent) g81Var.getValue();
    }

    public final b21 finishOMIDSession(String str) {
        str.getClass();
        k81 k81Var = k81.c;
        final String str2 = "";
        g81 g81VarB = i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$finishOMIDSession$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.GetAdObject, java.lang.Object] */
            @Override // defpackage.lm0
            public final GetAdObject invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, g12.b(GetAdObject.class));
            }
        });
        g81 g81VarB2 = i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$finishOMIDSession$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.om.OmFinishSession, java.lang.Object] */
            @Override // defpackage.lm0
            public final OmFinishSession invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, g12.b(OmFinishSession.class));
            }
        });
        o20 o20Var = (o20) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_OMID_SCOPE, g12.b(o20.class));
        return bo.d(o20Var, null, null, new AnonymousClass1(str, o20Var, g81VarB, g81VarB2, null), 3, null);
    }

    @Override // com.unity3d.services.core.di.IServiceComponent
    public IServiceProvider getServiceProvider() {
        return this.serviceProvider;
    }

    public final b21 getToken(TokenConfiguration tokenConfiguration, IUnityAdsTokenListener iUnityAdsTokenListener) {
        k81 k81Var = k81.c;
        final String str = "";
        initialize$default(this, getToken$lambda$10(i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.GetGameId, java.lang.Object] */
            @Override // defpackage.lm0
            public final GetGameId invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, g12.b(GetGameId.class));
            }
        })).invoke(), "get_token", null, 4, null);
        g81 g81VarB = i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.TokenNumberProvider, java.lang.Object] */
            @Override // defpackage.lm0
            public final TokenNumberProvider invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, g12.b(TokenNumberProvider.class));
            }
        });
        g81 g81VarB2 = i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken, java.lang.Object] */
            @Override // defpackage.lm0
            public final GetAsyncHeaderBiddingToken invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, g12.b(GetAsyncHeaderBiddingToken.class));
            }
        });
        o20 o20Var = (o20) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_GET_TOKEN_SCOPE, g12.b(o20.class));
        return bo.d(o20Var, null, null, new AnonymousClass2(tokenConfiguration, iUnityAdsTokenListener, o20Var, g81VarB2, g81VarB, null), 3, null);
    }

    public final b21 initialize(String str, String str2, InitializationConfiguration initializationConfiguration) {
        str2.getClass();
        synchronized (this) {
            long jB = yv2.a.b();
            b21 b21Var = this.initializationJob;
            if (b21Var != null && b21Var.isActive()) {
                return b21Var;
            }
            final String str3 = "";
            k81 k81Var = k81.c;
            if (!initialize$lambda$7$lambda$0(i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.ShouldAllowInitialization, java.lang.Object] */
                @Override // defpackage.lm0
                public final ShouldAllowInitialization invoke() {
                    IServiceComponent iServiceComponent = this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str3, g12.b(ShouldAllowInitialization.class));
                }
            })).invoke(str)) {
                return k21.b(null, 1, null);
            }
            if (initializationConfiguration != null) {
                final String str4 = "";
                g81 g81VarB = i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$lambda$4$$inlined$inject$default$1
                    /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.data.repository.SessionRepository, java.lang.Object] */
                    @Override // defpackage.lm0
                    public final SessionRepository invoke() {
                        IServiceComponent iServiceComponent = this;
                        return iServiceComponent.getServiceProvider().getRegistry().getService(str4, g12.b(SessionRepository.class));
                    }
                });
                final String str5 = "";
                ValidateExtrasSize.invoke$default(initialize$lambda$7$lambda$4$lambda$2(i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$lambda$4$$inlined$inject$default$2
                    /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.ValidateExtrasSize, java.lang.Object] */
                    @Override // defpackage.lm0
                    public final ValidateExtrasSize invoke() {
                        IServiceComponent iServiceComponent = this;
                        return iServiceComponent.getServiceProvider().getRegistry().getService(str5, g12.b(ValidateExtrasSize.class));
                    }
                })), initializationConfiguration.getExtras(), "init", null, 4, null);
                initialize$lambda$7$lambda$4$lambda$1(g81VarB).setInitializationConfiguration(new InitializationConfigurationInternal(initializationConfiguration.getGameId(), initializationConfiguration.isTestModeEnabled(), initializationConfiguration.getLogLevel(), initializationConfiguration.getExtras(), initializationConfiguration.getMediationInfo()));
                final String str6 = "";
                initialize$lambda$7$lambda$4$lambda$3(i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$lambda$4$$inlined$inject$default$3
                    /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.log.Logger, java.lang.Object] */
                    @Override // defpackage.lm0
                    public final Logger invoke() {
                        IServiceComponent iServiceComponent = this;
                        return iServiceComponent.getServiceProvider().getRegistry().getService(str6, g12.b(Logger.class));
                    }
                })).setLogLevel(LogLevelKt.toLogLevelInternal(initializationConfiguration.getLogLevel()));
            }
            final String str7 = "";
            g81 g81VarB2 = i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$$inlined$inject$default$2
                /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.InitializeBoldSDK, java.lang.Object] */
                @Override // defpackage.lm0
                public final InitializeBoldSDK invoke() {
                    IServiceComponent iServiceComponent = this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str7, g12.b(InitializeBoldSDK.class));
                }
            });
            final String str8 = "";
            g81 g81VarB3 = i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$$inlined$inject$default$3
                /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
                @Override // defpackage.lm0
                public final SendDiagnosticEvent invoke() {
                    IServiceComponent iServiceComponent = this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str8, g12.b(SendDiagnosticEvent.class));
                }
            });
            o20 o20Var = (o20) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_INIT_SCOPE, g12.b(o20.class));
            b21 b21VarD = bo.d(o20Var, null, null, new UnityAdsSDK$initialize$1$newInitializationJob$1(str2, jB, o20Var, g81VarB3, g81VarB2, null), 3, null);
            this.initializationJob = b21VarD;
            return b21VarD;
        }
    }

    public final b21 load(String str, UnityAdsLoadOptions unityAdsLoadOptions, InternalLoadListener internalLoadListener, UnityBannerSize unityBannerSize) {
        unityAdsLoadOptions.getClass();
        k81 k81Var = k81.c;
        final String str2 = "";
        initialize$default(this, load$lambda$8(i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$load$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.GetGameId, java.lang.Object] */
            @Override // defpackage.lm0
            public final GetGameId invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, g12.b(GetGameId.class));
            }
        })).invoke(), "load", null, 4, null);
        o20 o20Var = (o20) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_LOAD_SCOPE, g12.b(o20.class));
        return bo.d(o20Var, null, null, new C01681(str, unityAdsLoadOptions, internalLoadListener, unityBannerSize, o20Var, i81.b(k81Var, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$load$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Context, java.lang.Object] */
            @Override // defpackage.lm0
            public final Context invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, g12.b(Context.class));
            }
        }), null), 3, null);
    }

    public final void sendBannerDestroyed() {
        final String str = "";
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendBannerDestroyed$lambda$23(i81.b(k81.c, new lm0() { // from class: com.unity3d.services.UnityAdsSDK$sendBannerDestroyed$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
            @Override // defpackage.lm0
            public final SendDiagnosticEvent invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, g12.b(SendDiagnosticEvent.class));
            }
        })), "native_banner_destroyed", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
    }

    public final b21 show(String str, UnityAdsShowOptions unityAdsShowOptions, Listeners listeners) {
        listeners.getClass();
        o20 o20Var = (o20) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_SHOW_SCOPE, g12.b(o20.class));
        return bo.d(o20Var, null, null, new C01691((LegacyShowUseCase) getServiceProvider().getRegistry().getService("", g12.b(LegacyShowUseCase.class)), str, unityAdsShowOptions, listeners, o20Var, null), 3, null);
    }

    public UnityAdsSDK(IServiceProvider iServiceProvider) {
        iServiceProvider.getClass();
        this.serviceProvider = iServiceProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UnityAdsSDK() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final b21 getToken(IUnityAdsTokenListener iUnityAdsTokenListener) {
        return getToken(null, iUnityAdsTokenListener);
    }

    public final String getToken() {
        return (String) ao.b(null, new C01671(null), 1, null);
    }
}
