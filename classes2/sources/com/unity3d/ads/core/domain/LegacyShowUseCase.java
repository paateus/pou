package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.EmbeddableAdPlayer;
import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.FlowExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.ShowStatusExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.a12;
import defpackage.bn0;
import defpackage.cc1;
import defpackage.cn0;
import defpackage.d50;
import defpackage.dc1;
import defpackage.dq2;
import defpackage.fn;
import defpackage.fn0;
import defpackage.j03;
import defpackage.l32;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.mg1;
import defpackage.mh0;
import defpackage.n32;
import defpackage.nh0;
import defpackage.o20;
import defpackage.ok1;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.s10;
import defpackage.vz0;
import defpackage.wv2;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.OperativeEventErrorDataKt;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class LegacyShowUseCase {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_OBJECT_ID = "objectId";
    public static final String MESSAGE_AD_OBJECT_EXPIRED = "The ad has expired";
    public static final String MESSAGE_AD_PLAYER_UNAVAILABLE = "Ad player is unavailable.";
    public static final String MESSAGE_ALREADY_SHOWING = "Can't show a new ad unit when ad unit is already open";
    public static final String MESSAGE_NO_AD_OBJECT = "No ad object found for opportunity id: ";
    public static final String MESSAGE_OPPORTUNITY_ID = "No valid opportunity id provided";
    public static final String MESSAGE_OPT_TIMEOUT = "timeout";
    public static final String MESSAGE_PLACEMENT_NOT_LOADED = "Placement %s must be Loaded before calling Show";
    public static final String MESSAGE_TIMEOUT = "[UnityAds] Timeout while trying to show ";
    public static final String MSG_OPPORTUNITY_AND_PLACEMENT_NOT_MATCHING = "[UnityAds] Object ID and Placement ID provided does not match previously loaded ad";
    public static final int NATIVE_START_SIGNAL_COUNT = 2;
    private static volatile boolean isFullscreenAdShowing;
    private AdObject adObject;
    private final AdRepository adRepository;
    private final GetInitializationState getInitializationState;
    private final GetOperativeEventApi getOperativeEventApi;
    private final Logger logger;
    private String placement;
    private final SafeCallbackInvoke safeCallbackInvoke;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final Show show;
    private final mg1 startedCount;
    private final mg1 timeoutCancellationRequested;
    private UnityAdsShowOptions unityAdsShowOptions;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.LegacyShowUseCase", f = "LegacyShowUseCase.kt", l = {Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_CONFIG_RESPONSE_VALUE, 143, 148, 154, 161, 166, 182, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LegacyShowUseCase.this.invoke(null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$2", f = "LegacyShowUseCase.kt", l = {Sdk.SDKError.Reason.AD_CONSUMED_VALUE, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ NativeConfigurationOuterClass.NativeStartMode $nativeStartMode;
        final /* synthetic */ String $placement;
        final /* synthetic */ fn0 $reportShowError;
        final /* synthetic */ boolean $useTimeout;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ LegacyShowUseCase this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NativeConfigurationOuterClass.NativeStartMode nativeStartMode, LegacyShowUseCase legacyShowUseCase, AdObject adObject, boolean z, fn0 fn0Var, String str, r10 r10Var) {
            super(2, r10Var);
            this.$nativeStartMode = nativeStartMode;
            this.this$0 = legacyShowUseCase;
            this.$adObject = adObject;
            this.$useTimeout = z;
            this.$reportShowError = fn0Var;
            this.$placement = str;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$nativeStartMode, this.this$0, this.$adObject, this.$useTimeout, this.$reportShowError, this.$placement, r10Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.bn0
        public final Object invoke(lm0 lm0Var, r10 r10Var) {
            return ((AnonymousClass2) create(lm0Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00bb  */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            lm0 lm0Var;
            fn0 fn0Var;
            UnityAds.UnityAdsShowError unityAdsShowError;
            String str;
            lm0 lm0Var2;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                lm0Var = (lm0) this.L$0;
                NativeConfigurationOuterClass.NativeStartMode nativeStartMode = this.$nativeStartMode;
                if (((Number) this.this$0.startedCount.getValue()).intValue() >= ((nativeStartMode == NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_ON_SHOW || nativeStartMode == NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_ON_DISPLAY) ? 2 : 1) || ((Boolean) this.this$0.timeoutCancellationRequested.getValue()).booleanValue()) {
                    return j03.a;
                }
                LegacyShowUseCase legacyShowUseCase = this.this$0;
                OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType = OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_TIMEOUT;
                AdObject adObject = this.$adObject;
                this.L$0 = lm0Var;
                this.label = 1;
                if (legacyShowUseCase.sendOperativeError(operativeEventErrorType, "timeout", adObject, this) != objF) {
                }
                return objF;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    lm0Var2 = (lm0) this.L$0;
                    n32.b(obj);
                    lm0Var2.invoke();
                    return j03.a;
                }
                lm0Var = (lm0) this.L$0;
                n32.b(obj);
                fn0Var = this.$reportShowError;
                unityAdsShowError = UnityAds.UnityAdsShowError.TIMEOUT;
                str = LegacyShowUseCase.MESSAGE_TIMEOUT + this.$placement;
                this.L$0 = lm0Var;
                this.label = 3;
                if (fn0Var.invoke("timeout", unityAdsShowError, str, null, null, this) != objF) {
                    lm0Var2 = lm0Var;
                    lm0Var2.invoke();
                    return j03.a;
                }
                return objF;
            }
            lm0Var = (lm0) this.L$0;
            n32.b(obj);
            if (this.$useTimeout) {
                Show show = this.this$0.show;
                AdObject adObject2 = this.$adObject;
                this.L$0 = lm0Var;
                this.label = 2;
                if (show.terminate(adObject2, this) != objF) {
                    fn0Var = this.$reportShowError;
                    unityAdsShowError = UnityAds.UnityAdsShowError.TIMEOUT;
                    str = LegacyShowUseCase.MESSAGE_TIMEOUT + this.$placement;
                    this.L$0 = lm0Var;
                    this.label = 3;
                    if (fn0Var.invoke("timeout", unityAdsShowError, str, null, null, this) != objF) {
                    }
                }
                return objF;
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$3", f = "LegacyShowUseCase.kt", l = {Sdk.SDKError.Reason.AD_RESPONSE_EMPTY_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$3, reason: invalid class name */
    public static final class AnonymousClass3 extends lt2 implements cn0 {
        final /* synthetic */ boolean $isBanner;
        final /* synthetic */ fn0 $reportShowError;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(fn0 fn0Var, boolean z, r10 r10Var) {
            super(3, r10Var);
            this.$reportShowError = fn0Var;
            this.$isBanner = z;
        }

        @Override // defpackage.cn0
        public final Object invoke(nh0 nh0Var, Throwable th, r10 r10Var) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$reportShowError, this.$isBanner, r10Var);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            AnonymousClass3 anonymousClass3;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                Throwable th = (Throwable) this.L$0;
                fn0 fn0Var = this.$reportShowError;
                UnityAds.UnityAdsShowError unityAdsShowError = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                String shortenedStackTrace$default = ExceptionExtensionsKt.getShortenedStackTrace$default(th, 0, 1, null);
                this.label = 1;
                anonymousClass3 = this;
                if (fn0Var.invoke("uncaught_exception", unityAdsShowError, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, shortenedStackTrace$default, anonymousClass3) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                anonymousClass3 = this;
            }
            if (!anonymousClass3.$isBanner) {
                LegacyShowUseCase.isFullscreenAdShowing = false;
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$4, reason: invalid class name */
    public static final class AnonymousClass4<T> implements nh0 {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ a12 $displayReadyEventSent;
        final /* synthetic */ boolean $isBanner;
        final /* synthetic */ Listeners $listeners;
        final /* synthetic */ NativeConfigurationOuterClass.NativeStartMode $nativeStartMode;
        final /* synthetic */ String $placement;
        final /* synthetic */ fn0 $reportShowError;
        final /* synthetic */ long $startTime;
        final /* synthetic */ UnityAdsShowOptions $unityAdsShowOptions;
        final /* synthetic */ LegacyShowUseCase this$0;

        public AnonymousClass4(a12 a12Var, boolean z, NativeConfigurationOuterClass.NativeStartMode nativeStartMode, LegacyShowUseCase legacyShowUseCase, AdObject adObject, long j, String str, Listeners listeners, UnityAdsShowOptions unityAdsShowOptions, fn0 fn0Var) {
            this.$displayReadyEventSent = a12Var;
            this.$isBanner = z;
            this.$nativeStartMode = nativeStartMode;
            this.this$0 = legacyShowUseCase;
            this.$adObject = adObject;
            this.$startTime = j;
            this.$placement = str;
            this.$listeners = listeners;
            this.$unityAdsShowOptions = unityAdsShowOptions;
            this.$reportShowError = fn0Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:81:0x01fa, code lost:
        
            if (r4.invoke("uncaught_exception", r6, com.unity3d.services.UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, r9, r10) != r3) goto L83;
         */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00cc A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:18:0x0043, B:23:0x004f, B:69:0x018c, B:26:0x0056, B:46:0x0098, B:48:0x00c6, B:50:0x00cc, B:29:0x005d, B:31:0x0061, B:33:0x0067, B:35:0x006b, B:37:0x0071, B:42:0x007a, B:51:0x00dd, B:53:0x00e1, B:54:0x00f2, B:56:0x00f6, B:57:0x0123, B:59:0x0127, B:60:0x0138, B:62:0x013c, B:65:0x0150, B:66:0x0176, B:72:0x01bb, B:74:0x01bf, B:75:0x01cb, B:77:0x01cf, B:78:0x01df, B:79:0x01e4), top: B:85:0x002e }] */
        /* JADX WARN: Removed duplicated region for block: B:71:0x01ba  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
        @Override // defpackage.nh0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(ShowEvent showEvent, r10 r10Var) throws Throwable {
            LegacyShowUseCase$invoke$4$emit$1 legacyShowUseCase$invoke$4$emit$1;
            int i;
            int i2;
            NativeConfigurationOuterClass.NativeStartMode nativeStartMode;
            fn0 fn0Var;
            String reason;
            UnityAds.UnityAdsShowError unityAdsShowError;
            String message;
            Integer numC;
            String message2;
            ShowEvent showEvent2 = showEvent;
            if (r10Var instanceof LegacyShowUseCase$invoke$4$emit$1) {
                legacyShowUseCase$invoke$4$emit$1 = (LegacyShowUseCase$invoke$4$emit$1) r10Var;
                int i3 = legacyShowUseCase$invoke$4$emit$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    legacyShowUseCase$invoke$4$emit$1.label = i3 - Integer.MIN_VALUE;
                } else {
                    legacyShowUseCase$invoke$4$emit$1 = new LegacyShowUseCase$invoke$4$emit$1(this, r10Var);
                }
            }
            LegacyShowUseCase$invoke$4$emit$1 legacyShowUseCase$invoke$4$emit$12 = legacyShowUseCase$invoke$4$emit$1;
            Object obj = legacyShowUseCase$invoke$4$emit$12.result;
            Object objF = xz0.f();
            int i4 = legacyShowUseCase$invoke$4$emit$12.label;
            try {
            } catch (Throwable th) {
                fn0 fn0Var2 = this.$reportShowError;
                UnityAds.UnityAdsShowError unityAdsShowError2 = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                String shortenedStackTrace$default = ExceptionExtensionsKt.getShortenedStackTrace$default(th, 0, 1, null);
                legacyShowUseCase$invoke$4$emit$12.L$0 = null;
                legacyShowUseCase$invoke$4$emit$12.label = 4;
            }
            if (i4 == 0) {
                n32.b(obj);
                if (showEvent2 instanceof ShowEvent.Started) {
                    a12 a12Var = this.$displayReadyEventSent;
                    i = (a12Var.a || this.$isBanner || !((nativeStartMode = this.$nativeStartMode) == NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_ON_DISPLAY || nativeStartMode == NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_DRY_RUN_ON_DISPLAY)) ? 0 : 1;
                    if (i != 0) {
                        a12Var.a = true;
                        GetOperativeEventApi getOperativeEventApi = this.this$0.getOperativeEventApi;
                        OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY;
                        AdObject adObject = this.$adObject;
                        ByteString byteString = ByteString.EMPTY;
                        byteString.getClass();
                        legacyShowUseCase$invoke$4$emit$12.I$0 = i;
                        legacyShowUseCase$invoke$4$emit$12.label = 1;
                        if (getOperativeEventApi.invoke(operativeEventType, adObject, byteString, legacyShowUseCase$invoke$4$emit$12) != objF) {
                            i2 = i;
                            SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(this.$startTime))), (Map) null, (Map) null, this.$adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
                            i = i2;
                        }
                    }
                    if (i != 0) {
                        this.this$0.showStarted(yv2.a.a(this.$startTime), this.$placement, this.$listeners);
                    }
                } else if (showEvent2 instanceof ShowEvent.Clicked) {
                    this.this$0.showClicked(yv2.a.a(this.$startTime), this.$placement, this.$listeners);
                } else if (showEvent2 instanceof ShowEvent.Completed) {
                    this.this$0.showCompleted(yv2.a.a(this.$startTime), this.$placement, ((ShowEvent.Completed) showEvent2).getStatus(), this.$listeners, ((ShowEvent.Completed) showEvent2).getReason(), ((ShowEvent.Completed) showEvent2).getReasonDebug(), this.$unityAdsShowOptions);
                } else if (showEvent2 instanceof ShowEvent.ReceivedReward) {
                    this.this$0.showReceivedReward(yv2.a.a(this.$startTime), this.$placement, this.$listeners);
                } else if (showEvent2 instanceof ShowEvent.Error) {
                    int iIntValue = ((Number) this.this$0.startedCount.getValue()).intValue();
                    LegacyShowUseCase legacyShowUseCase = this.this$0;
                    if (iIntValue > 0) {
                        legacyShowUseCase.showCompleted(yv2.a.a(this.$startTime), this.$placement, ShowStatus.ERROR, this.$listeners, ((ShowEvent.Error) showEvent2).getReason(), ((ShowEvent.Error) showEvent2).getMessage(), this.$unityAdsShowOptions);
                    } else {
                        OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType = OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_UNSPECIFIED;
                        String message3 = ((ShowEvent.Error) showEvent2).getMessage();
                        AdObject adObject2 = this.$adObject;
                        legacyShowUseCase$invoke$4$emit$12.L$0 = showEvent2;
                        legacyShowUseCase$invoke$4$emit$12.label = 2;
                        if (legacyShowUseCase.sendOperativeError(operativeEventErrorType, message3, adObject2, legacyShowUseCase$invoke$4$emit$12) != objF) {
                            fn0Var = this.$reportShowError;
                            reason = ((ShowEvent.Error) showEvent2).getReason();
                            unityAdsShowError = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                            message = ((ShowEvent.Error) showEvent2).getMessage();
                            numC = fn.c(((ShowEvent.Error) showEvent2).getErrorCode());
                            message2 = ((ShowEvent.Error) showEvent2).getMessage();
                            legacyShowUseCase$invoke$4$emit$12.L$0 = null;
                            legacyShowUseCase$invoke$4$emit$12.label = 3;
                            if (fn0Var.invoke(reason, unityAdsShowError, message, numC, message2, legacyShowUseCase$invoke$4$emit$12) == objF) {
                            }
                        }
                    }
                } else if (showEvent2 instanceof ShowEvent.CancelTimeout) {
                    this.this$0.cancelTimeout(yv2.a.a(this.$startTime));
                } else {
                    if (!(showEvent2 instanceof ShowEvent.LeftApplication)) {
                        throw new ok1();
                    }
                    this.this$0.bannerLeftApplication(yv2.a.a(this.$startTime), this.$placement, this.$listeners);
                }
                return objF;
            }
            if (i4 == 1) {
                i2 = legacyShowUseCase$invoke$4$emit$12.I$0;
                n32.b(obj);
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(this.$startTime))), (Map) null, (Map) null, this.$adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
                i = i2;
                if (i != 0 || this.$nativeStartMode != NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_DRY_RUN_ON_DISPLAY) {
                    this.this$0.showStarted(yv2.a.a(this.$startTime), this.$placement, this.$listeners);
                }
            } else if (i4 == 2) {
                showEvent2 = (ShowEvent) legacyShowUseCase$invoke$4$emit$12.L$0;
                n32.b(obj);
                fn0Var = this.$reportShowError;
                reason = ((ShowEvent.Error) showEvent2).getReason();
                unityAdsShowError = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                message = ((ShowEvent.Error) showEvent2).getMessage();
                numC = fn.c(((ShowEvent.Error) showEvent2).getErrorCode());
                message2 = ((ShowEvent.Error) showEvent2).getMessage();
                legacyShowUseCase$invoke$4$emit$12.L$0 = null;
                legacyShowUseCase$invoke$4$emit$12.label = 3;
                if (fn0Var.invoke(reason, unityAdsShowError, message, numC, message2, legacyShowUseCase$invoke$4$emit$12) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 3 && i4 != 4) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.LegacyShowUseCase$showError$1", f = "LegacyShowUseCase.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$showError$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01041 extends lt2 implements fn0 {
        final /* synthetic */ Listeners $listeners;
        final /* synthetic */ String $opportunityId;
        final /* synthetic */ String $placement;
        final /* synthetic */ UnityAdsShowOptions $showOptions;
        final /* synthetic */ wv2 $startTime;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ Object L$3;
        /* synthetic */ Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01041(String str, wv2 wv2Var, UnityAdsShowOptions unityAdsShowOptions, Listeners listeners, String str2, r10 r10Var) {
            super(6, r10Var);
            this.$opportunityId = str;
            this.$startTime = wv2Var;
            this.$showOptions = unityAdsShowOptions;
            this.$listeners = listeners;
            this.$placement = str2;
        }

        public static j03 f(Listeners listeners, String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
            listeners.onError(str, unityAdsShowError, str2);
            return j03.a;
        }

        @Override // defpackage.fn0
        public final Object invoke(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2, Integer num, String str3, r10 r10Var) {
            C01041 c01041 = LegacyShowUseCase.this.new C01041(this.$opportunityId, this.$startTime, this.$showOptions, this.$listeners, this.$placement, r10Var);
            c01041.L$0 = str;
            c01041.L$1 = unityAdsShowError;
            c01041.L$2 = str2;
            c01041.L$3 = num;
            c01041.L$4 = str3;
            return c01041.invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            String str = (String) this.L$0;
            final UnityAds.UnityAdsShowError unityAdsShowError = (UnityAds.UnityAdsShowError) this.L$1;
            final String str2 = (String) this.L$2;
            Integer num = (Integer) this.L$3;
            String str3 = (String) this.L$4;
            Logger.DefaultImpls.error$default(LegacyShowUseCase.this.logger, "Failed to show ad " + LegacyShowUseCase.this.getAdInfoString() + ", error: " + str2, null, 2, null);
            AdObject tmpAdObject = LegacyShowUseCase.this.adObject;
            if (tmpAdObject == null) {
                tmpAdObject = LegacyShowUseCase.this.getTmpAdObject(this.$opportunityId);
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(LegacyShowUseCase.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME, fn.b(TimeExtensionsKt.elapsedMillis(this.$startTime)), LegacyShowUseCase.this.getTags(str, num, str3, this.$showOptions), (Map) null, tmpAdObject, (Integer) null, (ByteString) null, (MediationInfo) null, 232, (Object) null);
            SafeCallbackInvoke safeCallbackInvoke = LegacyShowUseCase.this.safeCallbackInvoke;
            final Listeners listeners = this.$listeners;
            final String str4 = this.$placement;
            safeCallbackInvoke.invoke(new lm0() { // from class: com.unity3d.ads.core.domain.c
                @Override // defpackage.lm0
                public final Object invoke() {
                    return LegacyShowUseCase.C01041.f(listeners, str4, unityAdsShowError, str2);
                }
            });
            return j03.a;
        }
    }

    public LegacyShowUseCase(Show show, AdRepository adRepository, SendDiagnosticEvent sendDiagnosticEvent, GetOperativeEventApi getOperativeEventApi, GetInitializationState getInitializationState, SessionRepository sessionRepository, SafeCallbackInvoke safeCallbackInvoke, Logger logger) {
        show.getClass();
        adRepository.getClass();
        sendDiagnosticEvent.getClass();
        getOperativeEventApi.getClass();
        getInitializationState.getClass();
        sessionRepository.getClass();
        safeCallbackInvoke.getClass();
        logger.getClass();
        this.show = show;
        this.adRepository = adRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getOperativeEventApi = getOperativeEventApi;
        this.getInitializationState = getInitializationState;
        this.sessionRepository = sessionRepository;
        this.safeCallbackInvoke = safeCallbackInvoke;
        this.logger = logger;
        this.startedCount = dq2.a(0);
        this.timeoutCancellationRequested = dq2.a(Boolean.FALSE);
    }

    public static j03 a(Listeners listeners, String str) {
        listeners.onLeftApplication(str);
        return j03.a;
    }

    public static j03 b(Listeners listeners, String str) {
        listeners.onRewarded(str);
        return j03.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bannerLeftApplication(wv2 wv2Var, final String str, final Listeners listeners) {
        this.logger.info("Left app while showing ad " + getAdInfoString());
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP, Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
        this.safeCallbackInvoke.invoke(new lm0() { // from class: t81
            @Override // defpackage.lm0
            public final Object invoke() {
                return LegacyShowUseCase.a(listeners, str);
            }
        });
    }

    public static j03 c(Listeners listeners, String str) {
        listeners.onClick(str);
        return j03.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelTimeout(wv2 wv2Var) {
        this.timeoutCancellationRequested.setValue(Boolean.TRUE);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_cancel_timeout", Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
    }

    public static j03 d(Listeners listeners, String str) {
        listeners.onStart(str);
        return j03.a;
    }

    public static j03 e(Listeners listeners, String str, ShowStatus showStatus, LegacyShowUseCase legacyShowUseCase) {
        NativeConfigurationOuterClass.ShowCompletionState defaultShowCompletionState = legacyShowUseCase.sessionRepository.getNativeConfiguration().getDefaultShowCompletionState();
        defaultShowCompletionState.getClass();
        listeners.onComplete(str, ShowStatusExtensionsKt.toUnityAdsShowCompletionState(showStatus, defaultShowCompletionState));
        return j03.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAdInfoString() {
        ByteString opportunityId;
        StringBuilder sb = new StringBuilder("for placement ");
        AdObject adObject = this.adObject;
        UUID uuid = null;
        sb.append(adObject != null ? adObject.getPlacementId() : null);
        sb.append(" with instance id ");
        AdObject adObject2 = this.adObject;
        if (adObject2 != null && (opportunityId = adObject2.getOpportunityId()) != null) {
            uuid = ProtobufExtensionsKt.toUUID(opportunityId);
        }
        sb.append(uuid);
        return sb.toString();
    }

    private final String getOpportunityId(UnityAdsShowOptions unityAdsShowOptions) {
        Object objOpt;
        String string;
        JSONObject data = unityAdsShowOptions.getData();
        if (data == null || (objOpt = data.opt("objectId")) == null || (string = objOpt.toString()) == null) {
            return null;
        }
        return UUID.fromString(string).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> getTags(String str, Integer num, String str2, UnityAdsShowOptions unityAdsShowOptions) {
        Map<String, String> mapN = dc1.n(xx2.a("operation", OperationType.SHOW.toString()), xx2.a("reason", str), xx2.a("new_api", String.valueOf((unityAdsShowOptions != null ? unityAdsShowOptions.showConfiguration : null) != null)));
        if (num != null) {
            mapN.put("reason_code", String.valueOf(num.intValue()));
        }
        if (str2 != null) {
            mapN.put("reason_debug", str2);
        }
        return mapN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getTmpAdObject(String str) {
        UUID uuidFromString = UUID.fromString(str);
        uuidFromString.getClass();
        AdObject ad = this.adRepository.getAd(ProtobufExtensionsKt.toByteString(uuidFromString));
        if (ad != null) {
            return ad;
        }
        SendDiagnosticEvent.Companion companion = SendDiagnosticEvent.Companion;
        UUID uuidFromString2 = UUID.fromString(str);
        uuidFromString2.getClass();
        ByteString byteString = ProtobufExtensionsKt.toByteString(uuidFromString2);
        String str2 = this.placement;
        if (str2 == null) {
            str2 = "";
        }
        return SendDiagnosticEvent.Companion.getTmpAdObjectForEventSending$default(companion, byteString, str2, false, null, null, 28, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendOperativeError(OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType, String str, AdObject adObject, r10 r10Var) throws Throwable {
        OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.Companion;
        OperativeEventRequestOuterClass.OperativeEventErrorData.Builder builderNewBuilder = OperativeEventRequestOuterClass.OperativeEventErrorData.newBuilder();
        builderNewBuilder.getClass();
        OperativeEventErrorDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setErrorType(operativeEventErrorType);
        dsl_create.setMessage(str);
        OperativeEventRequestOuterClass.OperativeEventErrorData operativeEventErrorData_build = dsl_create._build();
        GetOperativeEventApi getOperativeEventApi = this.getOperativeEventApi;
        OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_SHOW_ERROR;
        ByteString byteString = operativeEventErrorData_build.toByteString();
        byteString.getClass();
        Object objInvoke = getOperativeEventApi.invoke(operativeEventType, adObject, byteString, r10Var);
        return objInvoke == xz0.f() ? objInvoke : j03.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showClicked(wv2 wv2Var, final String str, final Listeners listeners) {
        this.logger.info("Clicked on ad " + getAdInfoString());
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_CLICKED, Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
        this.safeCallbackInvoke.invoke(new lm0() { // from class: r81
            @Override // defpackage.lm0
            public final Object invoke() {
                return LegacyShowUseCase.c(listeners, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCompleted(wv2 wv2Var, final String str, final ShowStatus showStatus, final Listeners listeners, String str2, String str3, UnityAdsShowOptions unityAdsShowOptions) {
        this.logger.info("Finished showing ad " + getAdInfoString());
        Map mapC = cc1.c();
        if (str2 != null) {
        }
        if (str3 != null) {
        }
        xx2.a("new_api", String.valueOf((unityAdsShowOptions != null ? unityAdsShowOptions.showConfiguration : null) != null));
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), cc1.b(mapC), (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 232, (Object) null);
        this.safeCallbackInvoke.invoke(new lm0() { // from class: u81
            @Override // defpackage.lm0
            public final Object invoke() {
                return LegacyShowUseCase.e(listeners, str, showStatus, this);
            }
        });
    }

    public static /* synthetic */ void showCompleted$default(LegacyShowUseCase legacyShowUseCase, wv2 wv2Var, String str, ShowStatus showStatus, Listeners listeners, String str2, String str3, UnityAdsShowOptions unityAdsShowOptions, int i, Object obj) {
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        legacyShowUseCase.showCompleted(wv2Var, str, showStatus, listeners, str2, str3, unityAdsShowOptions);
    }

    private final fn0 showError(wv2 wv2Var, String str, String str2, Listeners listeners, UnityAdsShowOptions unityAdsShowOptions) {
        return new C01041(str2, wv2Var, unityAdsShowOptions, listeners, str, null);
    }

    private final void showStart(String str, UnityAdsShowOptions unityAdsShowOptions) {
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_STARTED, (Double) null, cc1.f(xx2.a("new_api", String.valueOf((unityAdsShowOptions != null ? unityAdsShowOptions.showConfiguration : null) != null))), (Map) null, getTmpAdObject(str), (Integer) null, (ByteString) null, (MediationInfo) null, 234, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showStarted(wv2 wv2Var, final String str, final Listeners listeners) {
        mg1 mg1Var = this.startedCount;
        mg1Var.setValue(Integer.valueOf(((Number) mg1Var.getValue()).intValue() + 1));
        if (((Number) this.startedCount.getValue()).intValue() >= 2) {
            return;
        }
        this.logger.info("Started showing ad " + getAdInfoString());
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_WV_STARTED, Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
        this.safeCallbackInvoke.invoke(new lm0() { // from class: s81
            @Override // defpackage.lm0
            public final Object invoke() {
                return LegacyShowUseCase.d(listeners, str);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x023c, code lost:
    
        if (r3.invoke("ad_object_expired", r5, com.unity3d.ads.core.domain.LegacyShowUseCase.MESSAGE_AD_OBJECT_EXPIRED, null, null, r9) == r12) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0269, code lost:
    
        if (r3.invoke("ad_player_scope_not_active", r5, com.unity3d.ads.core.domain.LegacyShowUseCase.MESSAGE_AD_PLAYER_UNAVAILABLE, null, null, r9) == r12) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x028c, code lost:
    
        if (r3.invoke("already_showing", r5, com.unity3d.ads.core.domain.LegacyShowUseCase.MESSAGE_ALREADY_SHOWING, null, null, r9) == r12) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02bd, code lost:
    
        if (r3.invoke("placement_validation", r5, com.unity3d.ads.core.domain.LegacyShowUseCase.MSG_OPPORTUNITY_AND_PLACEMENT_NOT_MATCHING, null, null, r9) == r12) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0174, code lost:
    
        if (r3.invoke("not_initialized", r0, com.unity3d.ads.core.data.model.LoadResult.MSG_NOT_INITIALIZED, null, null, r9) == r12) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x018d, code lost:
    
        if (r3.invoke("placement_null", r5, com.unity3d.ads.core.data.model.LoadResult.MSG_PLACEMENT_NULL, null, null, r9) == r12) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01bc, code lost:
    
        if (r3.invoke("no_opportunity_id", r5, com.unity3d.ads.core.domain.LegacyShowUseCase.MESSAGE_OPPORTUNITY_ID, null, r8, r9) == r12) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01e2, code lost:
    
        if (r3.invoke("placement_not_loaded", r5, r6, null, null, r9) == r12) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0218, code lost:
    
        if (r3.invoke("ad_object_not_found", r5, r6, null, null, r9) == r12) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(String str, UnityAdsShowOptions unityAdsShowOptions, Listeners listeners, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objB;
        ByteString byteString;
        AdObject ad;
        AnonymousClass1 anonymousClass12;
        int i;
        long j;
        long j2;
        AdObject adObject;
        UnityAdsShowOptions unityAdsShowOptions2;
        a12 a12Var;
        fn0 fn0Var;
        Listeners listeners2;
        int i2;
        String str2;
        NativeConfigurationOuterClass.NativeStartMode nativeStartMode;
        fn0 fn0Var2;
        Listeners listeners3;
        long j3;
        int i3;
        NativeConfigurationOuterClass.NativeStartMode nativeStartMode2;
        a12 a12Var2;
        long j4;
        LegacyShowUseCase legacyShowUseCase;
        String str3;
        UnityAdsShowOptions unityAdsShowOptions3;
        o20 scope;
        JSONObject data;
        Object objOpt;
        UUID uuid;
        mh0 mh0VarF;
        AnonymousClass4 anonymousClass4;
        int i4;
        int i5;
        LegacyShowUseCase legacyShowUseCase2 = this;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i6 = anonymousClass1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i6 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = legacyShowUseCase2.new AnonymousClass1(r10Var);
            }
        }
        AnonymousClass1 anonymousClass13 = anonymousClass1;
        Object obj = anonymousClass13.result;
        Object objF = xz0.f();
        switch (anonymousClass13.label) {
            case 0:
                n32.b(obj);
                long jB = yv2.a.b();
                legacyShowUseCase2.placement = str;
                legacyShowUseCase2.unityAdsShowOptions = unityAdsShowOptions;
                legacyShowUseCase2.logger.debug("Show for placement " + str + " called");
                a12 a12Var3 = new a12();
                a12 a12Var4 = new a12();
                try {
                    l32.a aVar = l32.b;
                    objB = l32.b(unityAdsShowOptions != null ? legacyShowUseCase2.getOpportunityId(unityAdsShowOptions) : null);
                } catch (Throwable th) {
                    l32.a aVar2 = l32.b;
                    objB = l32.b(n32.a(th));
                }
                if (l32.e(objB) != null) {
                    a12Var3.a = true;
                    objB = UUID.randomUUID().toString();
                }
                String string = (String) objB;
                if (string == null) {
                    if (str != null) {
                        ByteString byteStringPollOpportunityIdForPlacement = legacyShowUseCase2.adRepository.pollOpportunityIdForPlacement(str);
                        string = (byteStringPollOpportunityIdForPlacement == null || (uuid = ProtobufExtensionsKt.toUUID(byteStringPollOpportunityIdForPlacement)) == null) ? null : uuid.toString();
                        if (string == null) {
                            a12Var4.a = true;
                            string = UUID.randomUUID().toString();
                        }
                    } else {
                        string = UUID.randomUUID().toString();
                    }
                    string.getClass();
                }
                String str4 = string;
                legacyShowUseCase2.showStart(str4, unityAdsShowOptions);
                fn0 fn0VarShowError = legacyShowUseCase2.showError(yv2.a.a(jB), str == null ? "" : str, str4, listeners, unityAdsShowOptions);
                if (GetInitializationState.DefaultImpls.invoke$default(legacyShowUseCase2.getInitializationState, false, 1, null) == InitializationState.INITIALIZED) {
                    if (str != null) {
                        if (!a12Var3.a) {
                            if (!a12Var4.a) {
                                UUID uuidFromString = UUID.fromString(str4);
                                uuidFromString.getClass();
                                byteString = ProtobufExtensionsKt.toByteString(uuidFromString);
                                ad = legacyShowUseCase2.adRepository.getAd(byteString);
                                legacyShowUseCase2.adObject = ad;
                                if (ad != null) {
                                    if (ad.getState().getValue() != AdObjectState.EXPIRED) {
                                        AdPlayer adPlayer = ad.getAdPlayer();
                                        if (adPlayer != null && (scope = adPlayer.getScope()) != null && !p20.g(scope)) {
                                            UnityAds.UnityAdsShowError unityAdsShowError = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                                            anonymousClass13.label = 7;
                                            break;
                                        } else {
                                            ?? r5 = ad.getAdPlayer() instanceof EmbeddableAdPlayer;
                                            if (r5 != 0 || !isFullscreenAdShowing) {
                                                if (legacyShowUseCase2.sessionRepository.getNativeConfiguration().getFeatureFlags().getOpportunityIdPlacementValidation() && !vz0.a(ad.getPlacementId(), str)) {
                                                    UnityAds.UnityAdsShowError unityAdsShowError2 = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                                                    anonymousClass13.label = 9;
                                                    break;
                                                } else {
                                                    anonymousClass12 = anonymousClass13;
                                                    long showTimeoutMs = legacyShowUseCase2.sessionRepository.getNativeConfiguration().getAdOperations().getShowTimeoutMs();
                                                    if (r5 == 0) {
                                                        isFullscreenAdShowing = true;
                                                    }
                                                    NativeConfigurationOuterClass.NativeStartMode nativeStartMode3 = legacyShowUseCase2.sessionRepository.getNativeConfiguration().getFeatureFlags().getNativeStartMode();
                                                    a12 a12Var5 = new a12();
                                                    if (r5 != 0 || (nativeStartMode3 != NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_ON_SHOW && nativeStartMode3 != NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_DRY_RUN_ON_SHOW)) {
                                                        i = r5;
                                                        j = showTimeoutMs;
                                                        j2 = jB;
                                                        adObject = ad;
                                                        unityAdsShowOptions2 = unityAdsShowOptions;
                                                        a12Var = a12Var5;
                                                        fn0Var = fn0VarShowError;
                                                        listeners2 = listeners;
                                                        i2 = 1;
                                                        str2 = str;
                                                        nativeStartMode = nativeStartMode3;
                                                        mh0 mh0VarInvoke = legacyShowUseCase2.show.invoke(adObject, unityAdsShowOptions2);
                                                        boolean z = i2 != 0;
                                                        LegacyShowUseCase legacyShowUseCase3 = legacyShowUseCase2;
                                                        NativeConfigurationOuterClass.NativeStartMode nativeStartMode4 = nativeStartMode;
                                                        AdObject adObject2 = adObject;
                                                        mh0VarF = rh0.f(FlowExtensionsKt.timeoutAfter$default(mh0VarInvoke, j, false, new AnonymousClass2(nativeStartMode4, legacyShowUseCase3, adObject2, z, fn0Var, str2, null), 2, null), new AnonymousClass3(fn0Var, i != 0, null));
                                                        anonymousClass4 = new AnonymousClass4(a12Var, i != 0, nativeStartMode4, this, adObject2, j2, str2, listeners2, unityAdsShowOptions2, fn0Var);
                                                        anonymousClass12.L$0 = null;
                                                        anonymousClass12.L$1 = null;
                                                        anonymousClass12.L$2 = null;
                                                        anonymousClass12.L$3 = null;
                                                        anonymousClass12.L$4 = null;
                                                        anonymousClass12.L$5 = null;
                                                        anonymousClass12.L$6 = null;
                                                        anonymousClass12.I$0 = i;
                                                        anonymousClass12.label = 11;
                                                        if (mh0VarF.collect(anonymousClass4, anonymousClass12) == objF) {
                                                            return objF;
                                                        }
                                                        i4 = i;
                                                        if (i4 == 0) {
                                                            isFullscreenAdShowing = false;
                                                        }
                                                        return j03.a;
                                                    }
                                                    GetOperativeEventApi getOperativeEventApi = legacyShowUseCase2.getOperativeEventApi;
                                                    OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL;
                                                    ByteString byteString2 = ByteString.EMPTY;
                                                    byteString2.getClass();
                                                    anonymousClass12.L$0 = str;
                                                    anonymousClass12.L$1 = unityAdsShowOptions;
                                                    anonymousClass12.L$2 = listeners;
                                                    anonymousClass12.L$3 = fn0VarShowError;
                                                    anonymousClass12.L$4 = ad;
                                                    anonymousClass12.L$5 = nativeStartMode3;
                                                    anonymousClass12.L$6 = a12Var5;
                                                    anonymousClass12.J$0 = jB;
                                                    anonymousClass12.I$0 = r5;
                                                    anonymousClass12.I$1 = 1;
                                                    anonymousClass12.J$1 = showTimeoutMs;
                                                    anonymousClass12.label = 10;
                                                    if (getOperativeEventApi.invoke(operativeEventType, ad, byteString2, anonymousClass12) != objF) {
                                                        fn0Var2 = fn0VarShowError;
                                                        listeners3 = listeners;
                                                        j3 = jB;
                                                        i3 = 1;
                                                        nativeStartMode2 = nativeStartMode3;
                                                        a12Var2 = a12Var5;
                                                        j4 = showTimeoutMs;
                                                        legacyShowUseCase = this;
                                                        str3 = str;
                                                        unityAdsShowOptions3 = unityAdsShowOptions;
                                                        i5 = r5;
                                                        AdObject adObject3 = ad;
                                                        SendDiagnosticEvent.DefaultImpls.invoke$default(legacyShowUseCase.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j3))), (Map) null, (Map) null, adObject3, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
                                                        if (nativeStartMode2 == NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_ON_SHOW) {
                                                            legacyShowUseCase.showStarted(yv2.a.a(j3), str3, listeners3);
                                                        }
                                                        a12 a12Var6 = a12Var2;
                                                        unityAdsShowOptions2 = unityAdsShowOptions3;
                                                        a12Var = a12Var6;
                                                        j = j4;
                                                        i2 = i3;
                                                        j2 = j3;
                                                        nativeStartMode = nativeStartMode2;
                                                        str2 = str3;
                                                        fn0Var = fn0Var2;
                                                        legacyShowUseCase2 = legacyShowUseCase;
                                                        listeners2 = listeners3;
                                                        i = i5;
                                                        adObject = adObject3;
                                                        mh0 mh0VarInvoke2 = legacyShowUseCase2.show.invoke(adObject, unityAdsShowOptions2);
                                                        if (i2 != 0) {
                                                        }
                                                        LegacyShowUseCase legacyShowUseCase32 = legacyShowUseCase2;
                                                        NativeConfigurationOuterClass.NativeStartMode nativeStartMode42 = nativeStartMode;
                                                        AdObject adObject22 = adObject;
                                                        mh0VarF = rh0.f(FlowExtensionsKt.timeoutAfter$default(mh0VarInvoke2, j, false, new AnonymousClass2(nativeStartMode42, legacyShowUseCase32, adObject22, z, fn0Var, str2, null), 2, null), new AnonymousClass3(fn0Var, i != 0, null));
                                                        anonymousClass4 = new AnonymousClass4(a12Var, i != 0, nativeStartMode42, this, adObject22, j2, str2, listeners2, unityAdsShowOptions2, fn0Var);
                                                        anonymousClass12.L$0 = null;
                                                        anonymousClass12.L$1 = null;
                                                        anonymousClass12.L$2 = null;
                                                        anonymousClass12.L$3 = null;
                                                        anonymousClass12.L$4 = null;
                                                        anonymousClass12.L$5 = null;
                                                        anonymousClass12.L$6 = null;
                                                        anonymousClass12.I$0 = i;
                                                        anonymousClass12.label = 11;
                                                        if (mh0VarF.collect(anonymousClass4, anonymousClass12) == objF) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                UnityAds.UnityAdsShowError unityAdsShowError3 = UnityAds.UnityAdsShowError.ALREADY_SHOWING;
                                                anonymousClass13.label = 8;
                                                break;
                                            }
                                        }
                                    } else {
                                        UnityAds.UnityAdsShowError unityAdsShowError4 = UnityAds.UnityAdsShowError.EXPIRED;
                                        anonymousClass13.L$0 = byteString;
                                        anonymousClass13.label = 6;
                                        break;
                                    }
                                } else {
                                    UnityAds.UnityAdsShowError unityAdsShowError5 = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                                    String str5 = MESSAGE_NO_AD_OBJECT + str4;
                                    anonymousClass13.label = 5;
                                    break;
                                }
                            } else {
                                UnityAds.UnityAdsShowError unityAdsShowError6 = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                                String str6 = String.format(MESSAGE_PLACEMENT_NOT_LOADED, Arrays.copyOf(new Object[]{str}, 1));
                                anonymousClass13.label = 4;
                                break;
                            }
                        } else {
                            String string2 = (unityAdsShowOptions == null || (data = unityAdsShowOptions.getData()) == null || (objOpt = data.opt("objectId")) == null) ? null : objOpt.toString();
                            UnityAds.UnityAdsShowError unityAdsShowError7 = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                            anonymousClass13.label = 3;
                            break;
                        }
                    } else {
                        UnityAds.UnityAdsShowError unityAdsShowError8 = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                        anonymousClass13.label = 2;
                        break;
                    }
                } else {
                    UnityAds.UnityAdsShowError unityAdsShowError9 = UnityAds.UnityAdsShowError.NOT_INITIALIZED;
                    anonymousClass13.label = 1;
                    break;
                }
                return objF;
            case 1:
                n32.b(obj);
                return j03.a;
            case 2:
                n32.b(obj);
                return j03.a;
            case 3:
                n32.b(obj);
                return j03.a;
            case 4:
                n32.b(obj);
                return j03.a;
            case 5:
                n32.b(obj);
                return j03.a;
            case 6:
                byteString = (ByteString) anonymousClass13.L$0;
                n32.b(obj);
                legacyShowUseCase2.adRepository.removeAd(byteString);
                return j03.a;
            case 7:
                n32.b(obj);
                return j03.a;
            case 8:
                n32.b(obj);
                return j03.a;
            case 9:
                n32.b(obj);
                return j03.a;
            case 10:
                j4 = anonymousClass13.J$1;
                i3 = anonymousClass13.I$1;
                int i7 = anonymousClass13.I$0;
                j3 = anonymousClass13.J$0;
                a12Var2 = (a12) anonymousClass13.L$6;
                nativeStartMode2 = (NativeConfigurationOuterClass.NativeStartMode) anonymousClass13.L$5;
                ad = (AdObject) anonymousClass13.L$4;
                fn0 fn0Var3 = (fn0) anonymousClass13.L$3;
                listeners3 = (Listeners) anonymousClass13.L$2;
                unityAdsShowOptions3 = (UnityAdsShowOptions) anonymousClass13.L$1;
                str3 = (String) anonymousClass13.L$0;
                n32.b(obj);
                legacyShowUseCase = legacyShowUseCase2;
                fn0Var2 = fn0Var3;
                anonymousClass12 = anonymousClass13;
                i5 = i7;
                AdObject adObject32 = ad;
                SendDiagnosticEvent.DefaultImpls.invoke$default(legacyShowUseCase.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j3))), (Map) null, (Map) null, adObject32, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
                if (nativeStartMode2 == NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_ON_SHOW) {
                }
                a12 a12Var62 = a12Var2;
                unityAdsShowOptions2 = unityAdsShowOptions3;
                a12Var = a12Var62;
                j = j4;
                i2 = i3;
                j2 = j3;
                nativeStartMode = nativeStartMode2;
                str2 = str3;
                fn0Var = fn0Var2;
                legacyShowUseCase2 = legacyShowUseCase;
                listeners2 = listeners3;
                i = i5;
                adObject = adObject32;
                mh0 mh0VarInvoke22 = legacyShowUseCase2.show.invoke(adObject, unityAdsShowOptions2);
                if (i2 != 0) {
                }
                LegacyShowUseCase legacyShowUseCase322 = legacyShowUseCase2;
                NativeConfigurationOuterClass.NativeStartMode nativeStartMode422 = nativeStartMode;
                AdObject adObject222 = adObject;
                mh0VarF = rh0.f(FlowExtensionsKt.timeoutAfter$default(mh0VarInvoke22, j, false, new AnonymousClass2(nativeStartMode422, legacyShowUseCase322, adObject222, z, fn0Var, str2, null), 2, null), new AnonymousClass3(fn0Var, i != 0, null));
                anonymousClass4 = new AnonymousClass4(a12Var, i != 0, nativeStartMode422, this, adObject222, j2, str2, listeners2, unityAdsShowOptions2, fn0Var);
                anonymousClass12.L$0 = null;
                anonymousClass12.L$1 = null;
                anonymousClass12.L$2 = null;
                anonymousClass12.L$3 = null;
                anonymousClass12.L$4 = null;
                anonymousClass12.L$5 = null;
                anonymousClass12.L$6 = null;
                anonymousClass12.I$0 = i;
                anonymousClass12.label = 11;
                if (mh0VarF.collect(anonymousClass4, anonymousClass12) == objF) {
                }
                break;
            case 11:
                i4 = anonymousClass13.I$0;
                n32.b(obj);
                if (i4 == 0) {
                }
                return j03.a;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public final void showReceivedReward(wv2 wv2Var, final String str, final Listeners listeners) {
        wv2Var.getClass();
        str.getClass();
        listeners.getClass();
        this.logger.info("Rewarding ad " + getAdInfoString());
        mg1 mg1Var = this.startedCount;
        mg1Var.setValue(Integer.valueOf(Math.max(((Number) mg1Var.getValue()).intValue(), 2)));
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_REWARDED, Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
        this.safeCallbackInvoke.invoke(new lm0() { // from class: v81
            @Override // defpackage.lm0
            public final Object invoke() {
                return LegacyShowUseCase.b(listeners, str);
            }
        });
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
