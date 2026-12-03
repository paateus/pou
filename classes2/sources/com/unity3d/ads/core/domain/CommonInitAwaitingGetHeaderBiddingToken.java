package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import defpackage.cc1;
import defpackage.dc1;
import defpackage.j03;
import defpackage.lm0;
import defpackage.n32;
import defpackage.oj;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CommonInitAwaitingGetHeaderBiddingToken implements GetAsyncHeaderBiddingToken {
    private boolean didAwaitInit;
    private final GetHeaderBiddingToken getHeaderBiddingToken;
    private final GetInitializationState getInitializationState;
    private IUnityAdsTokenListener listener;
    private final Logger logger;
    private final SafeCallbackInvoke safeCallbackInvoke;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private InitializationState startState;
    private final long startTime;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken", f = "CommonInitAwaitingGetHeaderBiddingToken.kt", l = {62}, m = "fetchToken")
    /* renamed from: com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$fetchToken$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonInitAwaitingGetHeaderBiddingToken.this.fetchToken(0, null, this);
        }
    }

    public CommonInitAwaitingGetHeaderBiddingToken(GetHeaderBiddingToken getHeaderBiddingToken, SendDiagnosticEvent sendDiagnosticEvent, GetInitializationState getInitializationState, SessionRepository sessionRepository, SafeCallbackInvoke safeCallbackInvoke, Logger logger) {
        getHeaderBiddingToken.getClass();
        sendDiagnosticEvent.getClass();
        getInitializationState.getClass();
        sessionRepository.getClass();
        safeCallbackInvoke.getClass();
        logger.getClass();
        this.getHeaderBiddingToken = getHeaderBiddingToken;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getInitializationState = getInitializationState;
        this.sessionRepository = sessionRepository;
        this.safeCallbackInvoke = safeCallbackInvoke;
        this.logger = logger;
        this.startTime = yv2.a.b();
    }

    public static j03 a(CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken, String str) {
        IUnityAdsTokenListener iUnityAdsTokenListener = commonInitAwaitingGetHeaderBiddingToken.listener;
        if (iUnityAdsTokenListener != null) {
            iUnityAdsTokenListener.onUnityAdsTokenReady(str);
        }
        return j03.a;
    }

    public static j03 b(CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken) {
        IUnityAdsTokenListener iUnityAdsTokenListener = commonInitAwaitingGetHeaderBiddingToken.listener;
        if (iUnityAdsTokenListener != null) {
            iUnityAdsTokenListener.onUnityAdsTokenReady(null);
        }
        return j03.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchToken(int i, TokenConfiguration tokenConfiguration, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        String shortenedStackTrace$default;
        String str;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objInvoke = anonymousClass1.result;
        Object objF = xz0.f();
        int i3 = anonymousClass1.label;
        String str2 = null;
        try {
            if (i3 == 0) {
                n32.b(objInvoke);
                GetHeaderBiddingToken getHeaderBiddingToken = this.getHeaderBiddingToken;
                anonymousClass1.L$0 = tokenConfiguration;
                anonymousClass1.I$0 = i;
                anonymousClass1.label = 1;
                objInvoke = getHeaderBiddingToken.invoke(i, tokenConfiguration, anonymousClass1);
                if (objInvoke == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = anonymousClass1.I$0;
                tokenConfiguration = (TokenConfiguration) anonymousClass1.L$0;
                n32.b(objInvoke);
            }
            str = null;
            str2 = (String) objInvoke;
            shortenedStackTrace$default = null;
        } catch (Exception e) {
            shortenedStackTrace$default = ExceptionExtensionsKt.getShortenedStackTrace$default(e, 0, 1, null);
            str = "uncaught_exception";
        }
        if (!this.sessionRepository.getShouldInitialize()) {
            tokenFailure(i, "gateway", "!sessionRepository.shouldInitialize", tokenConfiguration);
            return j03.a;
        }
        if (str2 == null) {
            tokenFailure(i, str, shortenedStackTrace$default, tokenConfiguration);
        } else {
            tokenSuccess(i, str2, tokenConfiguration);
        }
        return j03.a;
    }

    private final void tokenFailure(int i, String str, String str2, TokenConfiguration tokenConfiguration) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_FAILURE_TIME;
        Double dValueOf = Double.valueOf(TimeExtensionsKt.elapsedMillis(yv2.a.a(this.startTime)));
        Map mapC = cc1.c();
        mapC.put("sync", "false");
        mapC.put("state", String.valueOf(this.startState));
        mapC.put("complete_state", GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null).toString());
        mapC.put("awaited_init", String.valueOf(this.didAwaitInit));
        mapC.put("new_api", String.valueOf(tokenConfiguration != null ? tokenConfiguration.isNewApi() : false));
        if (str != null) {
        }
        if (str2 != null) {
            mapC.put("reason_debug", str2);
        }
        j03 j03Var = j03.a;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, dValueOf, cc1.b(mapC), (Map) null, (AdObject) null, Integer.valueOf(i), (ByteString) null, tokenConfiguration != null ? tokenConfiguration.getMediationInfo() : null, 88, (Object) null);
        Logger.DefaultImpls.error$default(this.logger, "Returned nil token due to: " + str, null, 2, null);
        this.safeCallbackInvoke.invoke(new lm0() { // from class: tw
            @Override // defpackage.lm0
            public final Object invoke() {
                return CommonInitAwaitingGetHeaderBiddingToken.b(this.a);
            }
        });
    }

    public static /* synthetic */ void tokenFailure$default(CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken, int i, String str, String str2, TokenConfiguration tokenConfiguration, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        commonInitAwaitingGetHeaderBiddingToken.tokenFailure(i, str, str2, tokenConfiguration);
    }

    private final void tokenStart(int i, TokenConfiguration tokenConfiguration) {
        this.logger.info("Token generation started");
        this.startState = GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null);
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_STARTED;
        Map mapC = cc1.c();
        mapC.put("sync", "false");
        mapC.put("state", String.valueOf(this.startState));
        mapC.put("new_api", String.valueOf(tokenConfiguration != null ? tokenConfiguration.isNewApi() : false));
        j03 j03Var = j03.a;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, (Double) null, cc1.b(mapC), (Map) null, (AdObject) null, Integer.valueOf(i), (ByteString) null, tokenConfiguration != null ? tokenConfiguration.getMediationInfo() : null, 90, (Object) null);
    }

    private final void tokenSuccess(int i, final String str, TokenConfiguration tokenConfiguration) {
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(yv2.a.a(this.startTime))), dc1.l(xx2.a("sync", "false"), xx2.a("state", String.valueOf(this.startState)), xx2.a("complete_state", GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null).toString()), xx2.a("awaited_init", String.valueOf(this.didAwaitInit)), xx2.a("new_api", String.valueOf(tokenConfiguration != null ? tokenConfiguration.isNewApi() : false))), (Map) null, (AdObject) null, Integer.valueOf(i), (ByteString) null, tokenConfiguration != null ? tokenConfiguration.getMediationInfo() : null, 88, (Object) null);
        this.logger.info("Generated a valid token.");
        this.safeCallbackInvoke.invoke(new lm0() { // from class: uw
            @Override // defpackage.lm0
            public final Object invoke() {
                return CommonInitAwaitingGetHeaderBiddingToken.a(this.a, str);
            }
        });
    }

    public final GetHeaderBiddingToken getGetHeaderBiddingToken() {
        return this.getHeaderBiddingToken;
    }

    public final GetInitializationState getGetInitializationState() {
        return this.getInitializationState;
    }

    public final IUnityAdsTokenListener getListener() {
        return this.listener;
    }

    public final Logger getLogger() {
        return this.logger;
    }

    public final SafeCallbackInvoke getSafeCallbackInvoke() {
        return this.safeCallbackInvoke;
    }

    public final SendDiagnosticEvent getSendDiagnosticEvent() {
        return this.sendDiagnosticEvent;
    }

    public final SessionRepository getSessionRepository() {
        return this.sessionRepository;
    }

    /* renamed from: getStartTime-z9LOYto, reason: not valid java name */
    public final long m60getStartTimez9LOYto() {
        return this.startTime;
    }

    @Override // com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken
    public Object invoke(int i, TokenConfiguration tokenConfiguration, IUnityAdsTokenListener iUnityAdsTokenListener, r10 r10Var) throws Throwable {
        this.listener = iUnityAdsTokenListener;
        tokenStart(i, tokenConfiguration);
        if (iUnityAdsTokenListener == null) {
            tokenFailure(i, "listener_null", "IUnityAdsTokenListener is null", tokenConfiguration);
            return j03.a;
        }
        if (!this.sessionRepository.getShouldInitialize()) {
            tokenFailure(i, "gateway", "!sessionRepository.shouldInitialize", tokenConfiguration);
            return j03.a;
        }
        this.didAwaitInit = oj.F(new InitializationState[]{InitializationState.NOT_INITIALIZED, InitializationState.INITIALIZING}, this.startState);
        Object objFetchToken = fetchToken(i, tokenConfiguration, r10Var);
        return objFetchToken == xz0.f() ? objFetchToken : j03.a;
    }

    public final void setListener(IUnityAdsTokenListener iUnityAdsTokenListener) {
        this.listener = iUnityAdsTokenListener;
    }
}
