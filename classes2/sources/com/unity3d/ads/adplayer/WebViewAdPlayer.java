package com.unity3d.ads.adplayer;

import android.util.Base64;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.adplayer.model.OnActivityDestroyedEvent;
import com.unity3d.ads.adplayer.model.OnAllowedPiiChangeEvent;
import com.unity3d.ads.adplayer.model.OnBroadcastEvent;
import com.unity3d.ads.adplayer.model.OnFocusChangeEvent;
import com.unity3d.ads.adplayer.model.OnMuteChangeEvent;
import com.unity3d.ads.adplayer.model.OnOfferwallEvent;
import com.unity3d.ads.adplayer.model.OnPrivacyFsmChangeEvent;
import com.unity3d.ads.adplayer.model.OnUserConsentChangeEvent;
import com.unity3d.ads.adplayer.model.OnVisibilityChangeEvent;
import com.unity3d.ads.adplayer.model.OnVolumeChangeEvent;
import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OfferwallShowEvent;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageEventInfo;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.bo;
import defpackage.dc1;
import defpackage.dq2;
import defpackage.fk2;
import defpackage.fn;
import defpackage.h20;
import defpackage.j03;
import defpackage.j21;
import defpackage.kg1;
import defpackage.lm0;
import defpackage.m20;
import defpackage.mg1;
import defpackage.mh0;
import defpackage.mk2;
import defpackage.n32;
import defpackage.nh0;
import defpackage.nm0;
import defpackage.nn0;
import defpackage.o20;
import defpackage.oj;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.s10;
import defpackage.vz0;
import defpackage.xx2;
import defpackage.xz0;
import gatewayprotocol.v1.AllowedPiiOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class WebViewAdPlayer implements AdPlayer {
    private final WebViewBridge bridge;
    private final DeviceInfoRepository deviceInfoRepository;
    private final h20 dispatcher;
    private final mg1 isCompletedManually;
    private final mh0 onBroadcastEvents;
    private final mh0 onLoadEvent;
    private final mh0 onOfferwallEvent;
    private final fk2 onShowEvent;
    private final o20 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final mg1 shouldTriggerShowEventStarted;
    private final nm0 storageEventCallback;
    private final WebViewContainer webViewContainer;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.WebViewAdPlayer", f = "WebViewAdPlayer.kt", l = {192, 193, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE}, m = "requestShow")
    /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$requestShow$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewAdPlayer.this.requestShow(null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.WebViewAdPlayer", f = "WebViewAdPlayer.kt", l = {Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 234}, m = "sendEvent")
    /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$sendEvent$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00641 extends s10 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00641(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewAdPlayer.this.sendEvent(null, this);
        }
    }

    public WebViewAdPlayer(WebViewBridge webViewBridge, DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, h20 h20Var, SendDiagnosticEvent sendDiagnosticEvent, WebViewContainer webViewContainer, o20 o20Var) {
        webViewBridge.getClass();
        deviceInfoRepository.getClass();
        sessionRepository.getClass();
        h20Var.getClass();
        sendDiagnosticEvent.getClass();
        webViewContainer.getClass();
        o20Var.getClass();
        this.bridge = webViewBridge;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.dispatcher = h20Var;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.webViewContainer = webViewContainer;
        Boolean bool = Boolean.FALSE;
        mg1 mg1VarA = dq2.a(bool);
        this.isCompletedManually = mg1VarA;
        final mg1 mg1VarA2 = dq2.a(bool);
        this.shouldTriggerShowEventStarted = mg1VarA2;
        nm0 nm0Var = new nm0() { // from class: c63
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return WebViewAdPlayer.h(this.a, (StorageEventInfo) obj);
            }
        };
        this.storageEventCallback = nm0Var;
        this.scope = p20.h(p20.h(o20Var, h20Var), new m20("WebViewAdPlayer"));
        final fk2 onInvocation = webViewBridge.getOnInvocation();
        final mh0 mh0Var = new mh0() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1$2", f = "WebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1$2$1, reason: invalid class name */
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
                        if (oj.F(new String[]{ExposedFunctionLocation.SHOW_OFFERWALL_AD}, ((Invocation) obj).getLocation())) {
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
                Object objCollect = onInvocation.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        };
        this.onOfferwallEvent = new mh0() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1$2", f = "WebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends s10 {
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
                        Invocation invocation = (Invocation) obj;
                        if (!vz0.a(invocation.getLocation(), ExposedFunctionLocation.SHOW_OFFERWALL_AD)) {
                            throw new IllegalStateException(("Unexpected location: " + invocation.getLocation()).toString());
                        }
                        OfferwallShowEvent.Show show = OfferwallShowEvent.Show.INSTANCE;
                        anonymousClass1.label = 1;
                        if (nh0Var.emit(show, anonymousClass1) == objF) {
                            return objF;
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
                Object objCollect = mh0Var.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        };
        final fk2 onInvocation2 = webViewBridge.getOnInvocation();
        final mh0 mh0Var2 = new mh0() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2$2", f = "WebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2$2$1, reason: invalid class name */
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
                        if (oj.F(WebViewAdPlayerKt.SHOW_EVENTS, ((Invocation) obj).getLocation())) {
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
                Object objCollect = onInvocation2.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        };
        mh0 mh0VarV = rh0.v(new mh0() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2$2", f = "WebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends s10 {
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
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(nh0 nh0Var) {
                    this.$this_unsafeFlow = nh0Var;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Removed duplicated region for block: B:51:0x00ed A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.nh0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, r10 r10Var) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    Object completed;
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
                        Invocation invocation = (Invocation) obj;
                        String location = invocation.getLocation();
                        switch (location.hashCode()) {
                            case -1250843874:
                                if (location.equals(ExposedFunctionLocation.CANCEL_SHOW_TIMEOUT)) {
                                    completed = ShowEvent.CancelTimeout.INSTANCE;
                                    anonymousClass1.label = 1;
                                    if (nh0Var.emit(completed, anonymousClass1) == objF) {
                                        return objF;
                                    }
                                }
                                i42.a("Unexpected location: ", invocation.getLocation());
                                return null;
                            case -928612193:
                                if (location.equals(ExposedFunctionLocation.COMPLETED)) {
                                    Object objJ = oj.J(invocation.getParameters());
                                    String str = objJ instanceof String ? (String) objJ : null;
                                    completed = new ShowEvent.Completed(vz0.a(str, "COMPLETED") ? ShowStatus.COMPLETED : vz0.a(str, "SKIPPED") ? ShowStatus.SKIPPED : ShowStatus.ERROR, null, null, 6, null);
                                    anonymousClass1.label = 1;
                                    if (nh0Var.emit(completed, anonymousClass1) == objF) {
                                    }
                                }
                                i42.a("Unexpected location: ", invocation.getLocation());
                                return null;
                            case -707523043:
                                if (location.equals(ExposedFunctionLocation.LEFT_APPLICATION)) {
                                    completed = ShowEvent.LeftApplication.INSTANCE;
                                    anonymousClass1.label = 1;
                                    if (nh0Var.emit(completed, anonymousClass1) == objF) {
                                    }
                                }
                                i42.a("Unexpected location: ", invocation.getLocation());
                                return null;
                            case -497639557:
                                if (location.equals(ExposedFunctionLocation.CLICKED)) {
                                    completed = ShowEvent.Clicked.INSTANCE;
                                    anonymousClass1.label = 1;
                                    if (nh0Var.emit(completed, anonymousClass1) == objF) {
                                    }
                                }
                                i42.a("Unexpected location: ", invocation.getLocation());
                                return null;
                            case -92323172:
                                if (location.equals(ExposedFunctionLocation.RECEIVED_REWARD)) {
                                    completed = ShowEvent.ReceivedReward.INSTANCE;
                                    anonymousClass1.label = 1;
                                    if (nh0Var.emit(completed, anonymousClass1) == objF) {
                                    }
                                }
                                i42.a("Unexpected location: ", invocation.getLocation());
                                return null;
                            case 1039618005:
                                if (location.equals(ExposedFunctionLocation.STARTED)) {
                                    completed = ShowEvent.Started.INSTANCE;
                                    anonymousClass1.label = 1;
                                    if (nh0Var.emit(completed, anonymousClass1) == objF) {
                                    }
                                }
                                i42.a("Unexpected location: ", invocation.getLocation());
                                return null;
                            case 1306610281:
                                if (location.equals(ExposedFunctionLocation.FAILED)) {
                                    Object objJ2 = oj.J(invocation.getParameters());
                                    objJ2.getClass();
                                    JSONObject jSONObject = (JSONObject) objJ2;
                                    int iOptInt = jSONObject.optInt("code");
                                    String strOptString = jSONObject.optString("message");
                                    strOptString.getClass();
                                    completed = new ShowEvent.Error(strOptString, iOptInt, "adviewer");
                                    anonymousClass1.label = 1;
                                    if (nh0Var.emit(completed, anonymousClass1) == objF) {
                                    }
                                }
                                i42.a("Unexpected location: ", invocation.getLocation());
                                return null;
                            default:
                                i42.a("Unexpected location: ", invocation.getLocation());
                                return null;
                        }
                    }
                    if (i2 != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj2);
                    return j03.a;
                }
            }

            @Override // defpackage.mh0
            public Object collect(nh0 nh0Var, r10 r10Var) {
                Object objCollect = mh0Var2.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        }, mg1VarA, new WebViewAdPlayer$onShowEvent$3(null));
        final mh0 mh0Var3 = new mh0() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3$2", f = "WebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3$2$1, reason: invalid class name */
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
                Object objCollect = mg1VarA2.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        };
        mh0 mh0VarA = rh0.A(mh0VarV, new mh0() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3$2", f = "WebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends s10 {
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
                        ((Boolean) obj).getClass();
                        ShowEvent.Started started = ShowEvent.Started.INSTANCE;
                        anonymousClass1.label = 1;
                        if (nh0Var.emit(started, anonymousClass1) == objF) {
                            return objF;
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
                Object objCollect = mh0Var3.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        });
        o20 scope = getScope();
        mk2.a aVar = mk2.a;
        this.onShowEvent = rh0.G(mh0VarA, scope, aVar.a(), 10);
        final fk2 onInvocation3 = webViewBridge.getOnInvocation();
        final mh0 mh0Var4 = new mh0() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4$2", f = "WebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4$2$1, reason: invalid class name */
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
                        if (oj.F(WebViewAdPlayerKt.LOAD_EVENTS, ((Invocation) obj).getLocation())) {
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
                Object objCollect = onInvocation3.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        };
        this.onLoadEvent = rh0.J(rh0.G(new mh0() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4$2", f = "WebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends s10 {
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
                    Object error;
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
                        Invocation invocation = (Invocation) obj;
                        if (vz0.a(invocation.getLocation(), ExposedFunctionLocation.LOAD_ERROR)) {
                            Object objJ = oj.J(invocation.getParameters());
                            objJ.getClass();
                            JSONObject jSONObject = (JSONObject) objJ;
                            int iOptInt = jSONObject.optInt("code");
                            String strOptString = jSONObject.optString("message");
                            strOptString.getClass();
                            error = new LoadEvent.Error(strOptString, iOptInt);
                        } else {
                            error = LoadEvent.Completed.INSTANCE;
                        }
                        anonymousClass1.label = 1;
                        if (nh0Var.emit(error, anonymousClass1) == objF) {
                            return objF;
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
                Object objCollect = mh0Var4.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        }, getScope(), aVar.a(), 1), 1);
        final fk2 onInvocation4 = webViewBridge.getOnInvocation();
        final mh0 mh0Var5 = new mh0() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5$2", f = "WebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5$2$1, reason: invalid class name */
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
                        if (vz0.a(((Invocation) obj).getLocation(), ExposedFunctionLocation.BROADCAST_EVENT)) {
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
                Object objCollect = onInvocation4.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        };
        mh0 mh0Var6 = new mh0() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5$2", f = "WebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends s10 {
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
                        String string = oj.J(((Invocation) obj).getParameters()).toString();
                        anonymousClass1.label = 1;
                        if (nh0Var.emit(string, anonymousClass1) == objF) {
                            return objF;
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
                Object objCollect = mh0Var5.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        };
        this.onBroadcastEvents = mh0Var6;
        Storage.Companion.addStorageEventCallback(nm0Var);
        j21.h(o20Var.getCoroutineContext()).a0(new nm0() { // from class: s53
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return WebViewAdPlayer.b(this.a, (Throwable) obj);
            }
        });
        AdPlayer.Companion companion = AdPlayer.Companion;
        rh0.x(rh0.C(mh0Var6, new AnonymousClass2(companion.getBroadcastEventChannel())), getScope());
        rh0.x(rh0.C(companion.getBroadcastEventChannel(), new AnonymousClass3(this)), getScope());
    }

    public static WebViewEvent a(boolean z) {
        return new OnFocusChangeEvent(z);
    }

    public static j03 b(WebViewAdPlayer webViewAdPlayer, Throwable th) {
        Storage.Companion.removeStorageEventCallback(webViewAdPlayer.storageEventCallback);
        return j03.a;
    }

    public static WebViewEvent c(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        strEncodeToString.getClass();
        return new OnPrivacyFsmChangeEvent(strEncodeToString);
    }

    public static WebViewEvent d(boolean z) {
        return new OnMuteChangeEvent(z);
    }

    public static WebViewEvent e(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        strEncodeToString.getClass();
        return new OnAllowedPiiChangeEvent(strEncodeToString);
    }

    public static WebViewEvent f(OfferwallEvent offerwallEvent) {
        return new OnOfferwallEvent(offerwallEvent);
    }

    public static WebViewEvent g() {
        return new OnActivityDestroyedEvent();
    }

    public static j03 h(WebViewAdPlayer webViewAdPlayer, StorageEventInfo storageEventInfo) {
        storageEventInfo.getClass();
        bo.d(webViewAdPlayer.getScope(), null, null, new WebViewAdPlayer$storageEventCallback$1$1(webViewAdPlayer, storageEventInfo, null), 3, null);
        return j03.a;
    }

    public static WebViewEvent i(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("eventType");
        String strOptString = jSONObject.optString("data");
        string.getClass();
        return new OnBroadcastEvent(string, strOptString);
    }

    public static WebViewEvent j(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        strEncodeToString.getClass();
        return new OnUserConsentChangeEvent(strEncodeToString);
    }

    public static WebViewEvent k(boolean z) {
        return new OnVisibilityChangeEvent(z);
    }

    public static WebViewEvent l(double d) {
        return new OnVolumeChangeEvent(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a9, code lost:
    
        if (r0.sendEvent(r1, r2) == r3) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendEvent(lm0 lm0Var, r10 r10Var) throws Throwable {
        C00641 c00641;
        lm0 lm0Var2;
        if (r10Var instanceof C00641) {
            c00641 = (C00641) r10Var;
            int i = c00641.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00641.label = i - Integer.MIN_VALUE;
            } else {
                c00641 = new C00641(r10Var);
            }
        }
        Object objI = c00641.result;
        Object objF = xz0.f();
        int i2 = c00641.label;
        if (i2 == 0) {
            n32.b(objI);
            mh0 onLoadEvent = getOnLoadEvent();
            lm0Var2 = lm0Var;
            c00641.L$0 = lm0Var2;
            c00641.label = 1;
            objI = rh0.I(onLoadEvent, c00641);
            if (objI != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objI);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        lm0Var2 = (lm0) c00641.L$0;
        n32.b(objI);
        LoadEvent loadEvent = (LoadEvent) objI;
        if (loadEvent instanceof LoadEvent.Error) {
            LoadEvent.Error error = (LoadEvent.Error) loadEvent;
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "bridge_send_event_failed", (Double) null, dc1.l(xx2.a("reason", "adviewer"), xx2.a("reason_debug", error.getMessage()), xx2.a("reason_code", String.valueOf(error.getErrorCode()))), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            return j03.a;
        }
        WebViewEvent webViewEvent = (WebViewEvent) lm0Var2.invoke();
        WebViewBridge webViewBridge = this.bridge;
        c00641.L$0 = null;
        c00641.label = 2;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object destroy(r10 r10Var) {
        return AdPlayer.DefaultImpls.destroy(this, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void dispatchShowCompleted() {
        this.isCompletedManually.setValue(Boolean.TRUE);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public mh0 getOnLoadEvent() {
        return this.onLoadEvent;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public mh0 getOnOfferwallEvent() {
        return this.onOfferwallEvent;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public o20 getScope() {
        return this.scope;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public WebViewContainer getWebViewContainer() {
        return this.webViewContainer;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object onAllowedPiiChange(final byte[] bArr, r10 r10Var) throws Throwable {
        Object objSendEvent = sendEvent(new lm0() { // from class: b63
            @Override // defpackage.lm0
            public final Object invoke() {
                return WebViewAdPlayer.e(bArr);
            }
        }, r10Var);
        return objSendEvent == xz0.f() ? objSendEvent : j03.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object onBroadcastEvent(final String str, r10 r10Var) throws Throwable {
        Object objSendEvent = sendEvent(new lm0() { // from class: u53
            @Override // defpackage.lm0
            public final Object invoke() {
                return WebViewAdPlayer.i(str);
            }
        }, r10Var);
        return objSendEvent == xz0.f() ? objSendEvent : j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0185, code lost:
    
        if (r12.bridge.request("webview", "show", new java.lang.Object[]{r8}, r0) != r1) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.adplayer.AdPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object requestShow(Map<String, ? extends Object> map, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        JSONObject jSONObject;
        String str;
        Object privacy;
        Map<String, ? extends Object> map2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String str2;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        Map<String, ? extends Object> map3;
        JSONObject jSONObject6;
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
        if (i2 == 0) {
            n32.b(obj);
            NativeConfigurationOuterClass.NativeStartMode nativeStartMode = this.sessionRepository.getFeatureFlags().getNativeStartMode();
            if (nativeStartMode == NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_ON_DISPLAY || nativeStartMode == NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_DRY_RUN_ON_DISPLAY) {
                this.shouldTriggerShowEventStarted.setValue(fn.a(true));
            }
            jSONObject = new JSONObject();
            jSONObject.put("orientation", this.deviceInfoRepository.getOrientation());
            jSONObject.put("connectionType", this.deviceInfoRepository.getConnectionTypeStr());
            jSONObject.put("isMuted", this.deviceInfoRepository.getRingerMode() != 2);
            jSONObject.put("volume", this.deviceInfoRepository.getVolume());
            SessionRepository sessionRepository = this.sessionRepository;
            anonymousClass1.L$0 = map;
            anonymousClass1.L$1 = jSONObject;
            anonymousClass1.L$2 = jSONObject;
            str = "privacy";
            anonymousClass1.L$3 = "privacy";
            anonymousClass1.L$4 = jSONObject;
            anonymousClass1.label = 1;
            privacy = sessionRepository.getPrivacy(anonymousClass1);
            if (privacy != objF) {
                map2 = map;
                jSONObject2 = jSONObject;
                jSONObject3 = jSONObject2;
            }
            return objF;
        }
        if (i2 == 1) {
            jSONObject2 = (JSONObject) anonymousClass1.L$4;
            String str3 = (String) anonymousClass1.L$3;
            JSONObject jSONObject7 = (JSONObject) anonymousClass1.L$2;
            jSONObject3 = (JSONObject) anonymousClass1.L$1;
            map2 = (Map) anonymousClass1.L$0;
            n32.b(obj);
            privacy = obj;
            jSONObject = jSONObject7;
            str = str3;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jSONObject6 = (JSONObject) anonymousClass1.L$4;
            str2 = (String) anonymousClass1.L$3;
            jSONObject4 = (JSONObject) anonymousClass1.L$2;
            jSONObject5 = (JSONObject) anonymousClass1.L$1;
            map3 = (Map) anonymousClass1.L$0;
            n32.b(obj);
            jSONObject6.put(str2, ProtobufExtensionsKt.toBase64$default((ByteString) obj, false, 1, null));
            ByteString byteString = ((AllowedPiiOuterClass.AllowedPii) this.deviceInfoRepository.getAllowedPii().getValue()).toByteString();
            byteString.getClass();
            jSONObject4.put("allowedPii", ProtobufExtensionsKt.toBase64$default(byteString, false, 1, null));
            if (map3 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, ? extends Object> entry : map3.entrySet()) {
                    if (!vz0.a(entry.getKey(), "objectId")) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    jSONObject4.put("showOptions", new JSONObject(linkedHashMap));
                }
            }
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.label = 3;
        }
        jSONObject2.put(str, ProtobufExtensionsKt.toBase64$default((ByteString) privacy, false, 1, null));
        SessionRepository sessionRepository2 = this.sessionRepository;
        anonymousClass1.L$0 = map2;
        anonymousClass1.L$1 = jSONObject3;
        anonymousClass1.L$2 = jSONObject;
        str2 = "privacyFsm";
        anonymousClass1.L$3 = "privacyFsm";
        anonymousClass1.L$4 = jSONObject;
        anonymousClass1.label = 2;
        Object privacyFsm = sessionRepository2.getPrivacyFsm(anonymousClass1);
        if (privacyFsm != objF) {
            jSONObject4 = jSONObject;
            jSONObject5 = jSONObject3;
            map3 = map2;
            obj = privacyFsm;
            jSONObject6 = jSONObject4;
            jSONObject6.put(str2, ProtobufExtensionsKt.toBase64$default((ByteString) obj, false, 1, null));
            ByteString byteString2 = ((AllowedPiiOuterClass.AllowedPii) this.deviceInfoRepository.getAllowedPii().getValue()).toByteString();
            byteString2.getClass();
            jSONObject4.put("allowedPii", ProtobufExtensionsKt.toBase64$default(byteString2, false, 1, null));
            if (map3 != null) {
            }
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.label = 3;
        }
        return objF;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendActivityDestroyed(r10 r10Var) throws Throwable {
        Object objSendEvent = sendEvent(new lm0() { // from class: a63
            @Override // defpackage.lm0
            public final Object invoke() {
                return WebViewAdPlayer.g();
            }
        }, r10Var);
        return objSendEvent == xz0.f() ? objSendEvent : j03.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendFocusChange(final boolean z, r10 r10Var) throws Throwable {
        Object objSendEvent = sendEvent(new lm0() { // from class: t53
            @Override // defpackage.lm0
            public final Object invoke() {
                return WebViewAdPlayer.a(z);
            }
        }, r10Var);
        return objSendEvent == xz0.f() ? objSendEvent : j03.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendMuteChange(final boolean z, r10 r10Var) throws Throwable {
        Object objSendEvent = sendEvent(new lm0() { // from class: y53
            @Override // defpackage.lm0
            public final Object invoke() {
                return WebViewAdPlayer.d(z);
            }
        }, r10Var);
        return objSendEvent == xz0.f() ? objSendEvent : j03.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendOfferwallEvent(final OfferwallEvent offerwallEvent, r10 r10Var) throws Throwable {
        Object objSendEvent = sendEvent(new lm0() { // from class: v53
            @Override // defpackage.lm0
            public final Object invoke() {
                return WebViewAdPlayer.f(offerwallEvent);
            }
        }, r10Var);
        return objSendEvent == xz0.f() ? objSendEvent : j03.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendPrivacyFsmChange(final byte[] bArr, r10 r10Var) throws Throwable {
        Object objSendEvent = sendEvent(new lm0() { // from class: z53
            @Override // defpackage.lm0
            public final Object invoke() {
                return WebViewAdPlayer.c(bArr);
            }
        }, r10Var);
        return objSendEvent == xz0.f() ? objSendEvent : j03.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendUserConsentChange(final byte[] bArr, r10 r10Var) throws Throwable {
        Object objSendEvent = sendEvent(new lm0() { // from class: r53
            @Override // defpackage.lm0
            public final Object invoke() {
                return WebViewAdPlayer.j(bArr);
            }
        }, r10Var);
        return objSendEvent == xz0.f() ? objSendEvent : j03.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendVisibilityChange(final boolean z, r10 r10Var) throws Throwable {
        Object objSendEvent = sendEvent(new lm0() { // from class: w53
            @Override // defpackage.lm0
            public final Object invoke() {
                return WebViewAdPlayer.k(z);
            }
        }, r10Var);
        return objSendEvent == xz0.f() ? objSendEvent : j03.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendVolumeChange(final double d, r10 r10Var) throws Throwable {
        Object objSendEvent = sendEvent(new lm0() { // from class: x53
            @Override // defpackage.lm0
            public final Object invoke() {
                return WebViewAdPlayer.l(d);
            }
        }, r10Var);
        return objSendEvent == xz0.f() ? objSendEvent : j03.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void show(ShowOptions showOptions) {
        AdPlayer.DefaultImpls.show(this, showOptions);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public fk2 getOnShowEvent() {
        return this.onShowEvent;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends nn0 implements bn0 {
        public AnonymousClass2(Object obj) {
            super(2, obj, kg1.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.bn0
        public final Object invoke(String str, r10 r10Var) {
            return ((kg1) this.receiver).emit(str, r10Var);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends nn0 implements bn0 {
        public AnonymousClass3(Object obj) {
            super(2, obj, WebViewAdPlayer.class, "onBroadcastEvent", "onBroadcastEvent(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.bn0
        public final Object invoke(String str, r10 r10Var) {
            return ((WebViewAdPlayer) this.receiver).onBroadcastEvent(str, r10Var);
        }
    }
}
