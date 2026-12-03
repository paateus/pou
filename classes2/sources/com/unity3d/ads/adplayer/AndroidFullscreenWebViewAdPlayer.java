package com.unity3d.ads.adplayer;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.adplayer.DisplayMessage;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.ads.core.data.datasource.VolumeSettingsChange;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OfferwallShowEvent;
import com.unity3d.ads.core.data.model.SessionChange;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.OpenMeasurementRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.offerwall.OfferwallEventData;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.unity3d.services.core.properties.ClientProperties;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ax;
import defpackage.b21;
import defpackage.bn0;
import defpackage.bo;
import defpackage.cx;
import defpackage.d50;
import defpackage.fk2;
import defpackage.fn;
import defpackage.hk2;
import defpackage.i81;
import defpackage.j03;
import defpackage.j21;
import defpackage.kg1;
import defpackage.kn0;
import defpackage.l32;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.mh0;
import defpackage.mk2;
import defpackage.n32;
import defpackage.nh0;
import defpackage.nm0;
import defpackage.nn0;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.rk1;
import defpackage.s10;
import defpackage.t3;
import defpackage.t50;
import defpackage.vz0;
import defpackage.xm0;
import defpackage.xz0;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidFullscreenWebViewAdPlayer implements AdPlayer, FullscreenAdPlayer {
    public static final Companion Companion = new Companion(null);
    private static final kg1 displayMessages = hk2.b(0, 0, null, 7, null);
    private final g81 adObject$delegate;
    private final AdRepository adRepository;
    private final Context context;
    private final CurrentActivityDataSource currentActivityDataSource;
    private final DeviceInfoRepository deviceInfoRepository;
    private final DisplayRecovererFactory displayRecovererFactory;
    private final OfferwallManager offerwallManager;
    private final OpenMeasurementRepository openMeasurementRepository;
    private final String opportunityId;
    private final OrientationRepository orientationRepository;
    private DisplayRecoverer recoverer;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final AtomicBoolean wasDestroyed;
    private final WebViewAdPlayer webViewAdPlayer;
    private final WebViewContainer webViewContainer;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE, 230, 234, 238}, m = "destroy")
    /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$destroy$1, reason: invalid class name */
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
            return AndroidFullscreenWebViewAdPlayer.this.destroy(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$displayEventsRouter$1", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {247, 248, 249, 250, 253, 254, 257}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$displayEventsRouter$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00441 extends lt2 implements bn0 {
        final /* synthetic */ DisplayMessage $displayMessage;
        int label;
        final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00441(DisplayMessage displayMessage, AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, r10 r10Var) {
            super(2, r10Var);
            this.$displayMessage = displayMessage;
            this.this$0 = androidFullscreenWebViewAdPlayer;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new C00441(this.$displayMessage, this.this$0, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00441) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
        
            if (r5.requestShow(r1, r4) == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x006a, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0087, code lost:
        
            if (r5.sendVisibilityChange(r1, r4) == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
        
            if (r5.sendFocusChange(r1, r4) == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00cc, code lost:
        
            if (r5 == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00e5, code lost:
        
            if (r5.sendActivityDestroyed(r4) == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00f5, code lost:
        
            if (r5.destroy(r4) == r0) goto L49;
         */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            DisplayRecoverer displayRecoverer;
            Object objF = xz0.f();
            switch (this.label) {
                case 0:
                    n32.b(obj);
                    DisplayMessage displayMessage = this.$displayMessage;
                    if (displayMessage instanceof DisplayMessage.DisplayReady) {
                        if (!((DisplayMessage.DisplayReady) displayMessage).isRecoveryReattach()) {
                            WebViewAdPlayer webViewAdPlayer = this.this$0.webViewAdPlayer;
                            Map<String, Object> showOptions = ((DisplayMessage.DisplayReady) this.$displayMessage).getShowOptions();
                            this.label = 1;
                            break;
                        }
                        return j03.a;
                    }
                    if (displayMessage instanceof DisplayMessage.WebViewInstanceRequest) {
                        kg1 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                        DisplayMessage.WebViewInstanceResponse webViewInstanceResponse = new DisplayMessage.WebViewInstanceResponse(this.$displayMessage.getOpportunityId(), this.this$0.getWebViewContainer().getWebView());
                        this.label = 2;
                        break;
                    } else if (displayMessage instanceof DisplayMessage.VisibilityChanged) {
                        WebViewAdPlayer webViewAdPlayer2 = this.this$0.webViewAdPlayer;
                        boolean zIsVisible = ((DisplayMessage.VisibilityChanged) this.$displayMessage).isVisible();
                        this.label = 3;
                        break;
                    } else {
                        if (!(displayMessage instanceof DisplayMessage.FocusChanged)) {
                            if (!(displayMessage instanceof DisplayMessage.DisplayDestroyed)) {
                                if (displayMessage instanceof DisplayMessage.DisplayError) {
                                    AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer = this.this$0;
                                    this.label = 7;
                                    break;
                                }
                                return j03.a;
                            }
                            if (!((DisplayMessage.DisplayDestroyed) displayMessage).getFinishedBySdk() && (displayRecoverer = this.this$0.recoverer) != null) {
                                boolean z = this.this$0.wasDestroyed.get();
                                this.label = 5;
                                obj = displayRecoverer.handleExternalDestroy(z, this);
                                break;
                            } else {
                                WebViewAdPlayer webViewAdPlayer3 = this.this$0.webViewAdPlayer;
                                this.label = 6;
                                break;
                            }
                            return objF;
                        }
                        WebViewAdPlayer webViewAdPlayer4 = this.this$0.webViewAdPlayer;
                        boolean zIsFocused = ((DisplayMessage.FocusChanged) this.$displayMessage).isFocused();
                        this.label = 4;
                        break;
                    }
                case 1:
                case 2:
                case 3:
                case 4:
                case 6:
                case 7:
                    n32.b(obj);
                    return j03.a;
                case 5:
                    n32.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                    return j03.a;
                default:
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$1", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00451 extends lt2 implements bn0 {
        final /* synthetic */ ax $listenerStarted;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00451(ax axVar, r10 r10Var) {
            super(2, r10Var);
            this.$listenerStarted = axVar;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new C00451(this.$listenerStarted, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(nh0 nh0Var, r10 r10Var) {
            return ((C00451) create(nh0Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            ax axVar = this.$listenerStarted;
            j03 j03Var = j03.a;
            axVar.L(j03Var);
            return j03Var;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$11", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {158}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$11, reason: invalid class name */
    public static final class AnonymousClass11 extends lt2 implements bn0 {
        final /* synthetic */ int $defaultIntentFlags;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ ax $listenerStarted;
        final /* synthetic */ int $selectedIntentFlags;
        final /* synthetic */ ShowOptions $showOptions;
        final /* synthetic */ Context $startContext;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(ax axVar, int i, int i2, AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, Context context, ShowOptions showOptions, Intent intent, r10 r10Var) {
            super(2, r10Var);
            this.$listenerStarted = axVar;
            this.$selectedIntentFlags = i;
            this.$defaultIntentFlags = i2;
            this.this$0 = androidFullscreenWebViewAdPlayer;
            this.$startContext = context;
            this.$showOptions = showOptions;
            this.$intent = intent;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass11 anonymousClass11 = new AnonymousClass11(this.$listenerStarted, this.$selectedIntentFlags, this.$defaultIntentFlags, this.this$0, this.$startContext, this.$showOptions, this.$intent, r10Var);
            anonymousClass11.L$0 = obj;
            return anonymousClass11;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass11) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objB;
            Object objB2;
            Activity currentActivity;
            Object objB3;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                o20 o20Var = (o20) this.L$0;
                ax axVar = this.$listenerStarted;
                this.L$0 = o20Var;
                this.label = 1;
                if (axVar.G(this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            int i2 = this.$selectedIntentFlags;
            int i3 = this.$defaultIntentFlags;
            Intent intent = i2 != i3 ? this.this$0.getIntent(this.$startContext, (AndroidShowOptions) this.$showOptions, i3) : this.$intent;
            Context context = this.$startContext;
            Intent intent2 = this.$intent;
            try {
                l32.a aVar = l32.b;
                context.startActivity(intent2);
                objB = l32.b(j03.a);
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                objB = l32.b(n32.a(th));
            }
            int i4 = this.$selectedIntentFlags;
            int i5 = this.$defaultIntentFlags;
            Context context2 = this.$startContext;
            AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer = this.this$0;
            Throwable thE = l32.e(objB);
            if (thE != null) {
                if (i4 != i5) {
                    try {
                        context2.startActivity(intent);
                        objB2 = l32.b(j03.a);
                    } catch (Throwable th2) {
                        l32.a aVar3 = l32.b;
                        objB2 = l32.b(n32.a(th2));
                    }
                } else {
                    objB2 = l32.b(n32.a(thE));
                }
                Throwable thE2 = l32.e(objB2);
                if (thE2 != null) {
                    if (!androidFullscreenWebViewAdPlayer.sessionRepository.getNativeConfiguration().getFeatureFlags().getRetryShowWithCurrentActivity() || (currentActivity = androidFullscreenWebViewAdPlayer.currentActivityDataSource.getCurrentActivity()) == null) {
                        throw thE2;
                    }
                    try {
                        currentActivity.startActivity(intent);
                        objB3 = l32.b(j03.a);
                    } catch (Throwable th3) {
                        l32.a aVar4 = l32.b;
                        objB3 = l32.b(n32.a(th3));
                    }
                    if (l32.h(objB3)) {
                        SendDiagnosticEvent.DefaultImpls.invoke$default(androidFullscreenWebViewAdPlayer.sendDiagnosticEvent, "native_show_start_activity_retried_with_current_activity", (Double) null, (Map) null, (Map) null, androidFullscreenWebViewAdPlayer.getAdObject(), (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
                    }
                    Throwable thE3 = l32.e(objB3);
                    if (thE3 != null) {
                        throw thE3;
                    }
                }
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {191, 194, 199}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12, reason: invalid class name */
    public static final class AnonymousClass12 extends lt2 implements bn0 {
        final /* synthetic */ ax $listenerStarted;
        final /* synthetic */ ShowOptions $showOptions;
        int label;
        final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$1", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {193}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$1, reason: invalid class name */
        public static final class AnonymousClass1 extends lt2 implements bn0 {
            final /* synthetic */ ShowOptions $showOptions;
            int label;
            final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, ShowOptions showOptions, r10 r10Var) {
                super(2, r10Var);
                this.this$0 = androidFullscreenWebViewAdPlayer;
                this.$showOptions = showOptions;
            }

            @Override // defpackage.ok
            public final r10 create(Object obj, r10 r10Var) {
                return new AnonymousClass1(this.this$0, this.$showOptions, r10Var);
            }

            @Override // defpackage.bn0
            public final Object invoke(nh0 nh0Var, r10 r10Var) {
                return ((AnonymousClass1) create(nh0Var, r10Var)).invokeSuspend(j03.a);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objF = xz0.f();
                int i = this.label;
                if (i == 0) {
                    n32.b(obj);
                    kg1 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                    DisplayMessage.DisplayReady displayReady = new DisplayMessage.DisplayReady(this.this$0.opportunityId, ((AndroidShowOptions) this.$showOptions).getUnityAdsShowOptions(), false, 4, null);
                    this.label = 1;
                    if (displayMessages.emit(displayReady, this) == objF) {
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
        @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$2, reason: invalid class name */
        public static final class AnonymousClass2 extends lt2 implements bn0 {
            /* synthetic */ Object L$0;
            int label;

            public AnonymousClass2(r10 r10Var) {
                super(2, r10Var);
            }

            @Override // defpackage.ok
            public final r10 create(Object obj, r10 r10Var) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(r10Var);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // defpackage.bn0
            public final Object invoke(OfferwallShowEvent offerwallShowEvent, r10 r10Var) {
                return ((AnonymousClass2) create(offerwallShowEvent, r10Var)).invokeSuspend(j03.a);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                xz0.f();
                if (this.label == 0) {
                    n32.b(obj);
                    return fn.a(vz0.a((OfferwallShowEvent) this.L$0, OfferwallShowEvent.Show.INSTANCE));
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$4, reason: invalid class name */
        public /* synthetic */ class AnonymousClass4 implements nh0, kn0 {
            final /* synthetic */ WebViewAdPlayer $tmp0;

            public AnonymousClass4(WebViewAdPlayer webViewAdPlayer) {
                this.$tmp0 = webViewAdPlayer;
            }

            @Override // defpackage.nh0
            public final Object emit(OfferwallEvent offerwallEvent, r10 r10Var) throws Throwable {
                Object objSendOfferwallEvent = this.$tmp0.sendOfferwallEvent(offerwallEvent, r10Var);
                return objSendOfferwallEvent == xz0.f() ? objSendOfferwallEvent : j03.a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof nh0) && (obj instanceof kn0)) {
                    return vz0.a(getFunctionDelegate(), ((kn0) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // defpackage.kn0
            public final xm0 getFunctionDelegate() {
                return new nn0(2, this.$tmp0, WebViewAdPlayer.class, "sendOfferwallEvent", "sendOfferwallEvent(Lcom/unity3d/services/ads/offerwall/OfferwallEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(ax axVar, AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, ShowOptions showOptions, r10 r10Var) {
            super(2, r10Var);
            this.$listenerStarted = axVar;
            this.this$0 = androidFullscreenWebViewAdPlayer;
            this.$showOptions = showOptions;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass12(this.$listenerStarted, this.this$0, this.$showOptions, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass12) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0091, code lost:
        
            if (r1.collect(r2, r7) != r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String offerwallPlacementName;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                ax axVar = this.$listenerStarted;
                this.label = 1;
                if (axVar.G(this) != objF) {
                }
                return objF;
            }
            if (i == 1) {
                n32.b(obj);
            } else {
                if (i != 2) {
                    if (i == 3) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                OfferwallManager offerwallManager = this.this$0.offerwallManager;
                offerwallPlacementName = ((AndroidShowOptions) this.$showOptions).getOfferwallPlacementName();
                if (offerwallPlacementName == null) {
                    offerwallPlacementName = "";
                }
                final fk2 fk2VarG = rh0.G(offerwallManager.showAd(offerwallPlacementName), this.this$0.getScope(), mk2.a.a(), 5);
                mh0 mh0Var = new mh0() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$invokeSuspend$$inlined$mapNotNull$1

                    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                    /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements nh0 {
                        final /* synthetic */ nh0 $this_unsafeFlow;

                        @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$invokeSuspend$$inlined$mapNotNull$1$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {52}, m = "emit")
                        /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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
                                OfferwallEvent offerwallEvent = ((OfferwallEventData) obj).getOfferwallEvent();
                                if (offerwallEvent != null) {
                                    anonymousClass1.label = 1;
                                    if (nh0Var.emit(offerwallEvent, anonymousClass1) == objF) {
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
                        Object objCollect = fk2VarG.collect(new AnonymousClass2(nh0Var), r10Var);
                        return objCollect == xz0.f() ? objCollect : j03.a;
                    }
                };
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0.webViewAdPlayer);
                this.label = 3;
            }
            mh0 mh0VarD = rh0.D(this.this$0.getOnOfferwallEvent(), new AnonymousClass1(this.this$0, this.$showOptions, null));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            this.label = 2;
            if (rh0.s(mh0VarD, anonymousClass2, this) != objF) {
                OfferwallManager offerwallManager2 = this.this$0.offerwallManager;
                offerwallPlacementName = ((AndroidShowOptions) this.$showOptions).getOfferwallPlacementName();
                if (offerwallPlacementName == null) {
                }
                final mh0 fk2VarG2 = rh0.G(offerwallManager2.showAd(offerwallPlacementName), this.this$0.getScope(), mk2.a.a(), 5);
                mh0 mh0Var2 = new mh0() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$invokeSuspend$$inlined$mapNotNull$1

                    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                    /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements nh0 {
                        final /* synthetic */ nh0 $this_unsafeFlow;

                        @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$invokeSuspend$$inlined$mapNotNull$1$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {52}, m = "emit")
                        /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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
                                OfferwallEvent offerwallEvent = ((OfferwallEventData) obj).getOfferwallEvent();
                                if (offerwallEvent != null) {
                                    anonymousClass1.label = 1;
                                    if (nh0Var.emit(offerwallEvent, anonymousClass1) == objF) {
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
                        Object objCollect = fk2VarG2.collect(new AnonymousClass2(nh0Var), r10Var);
                        return objCollect == xz0.f() ? objCollect : j03.a;
                    }
                };
                AnonymousClass4 anonymousClass42 = new AnonymousClass4(this.this$0.webViewAdPlayer);
                this.label = 3;
            }
            return objF;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends t3 implements bn0 {
        public AnonymousClass3(Object obj) {
            super(2, obj, AndroidFullscreenWebViewAdPlayer.class, "displayEventsRouter", "displayEventsRouter(Lcom/unity3d/ads/adplayer/DisplayMessage;)Lkotlinx/coroutines/Job;", 12);
        }

        @Override // defpackage.bn0
        public final Object invoke(DisplayMessage displayMessage, r10 r10Var) {
            return AndroidFullscreenWebViewAdPlayer.show$displayEventsRouter((AndroidFullscreenWebViewAdPlayer) this.receiver, displayMessage, r10Var);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends nn0 implements bn0 {
        public AnonymousClass4(Object obj) {
            super(2, obj, AndroidFullscreenWebViewAdPlayer.class, "handleVolumeSettingsChange", "handleVolumeSettingsChange(Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.bn0
        public final Object invoke(VolumeSettingsChange volumeSettingsChange, r10 r10Var) {
            return ((AndroidFullscreenWebViewAdPlayer) this.receiver).handleVolumeSettingsChange(volumeSettingsChange, r10Var);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$6", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$6, reason: invalid class name */
    public static final class AnonymousClass6 extends lt2 implements bn0 {
        int label;

        public AnonymousClass6(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidFullscreenWebViewAdPlayer.this.new AnonymousClass6(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(ShowEvent showEvent, r10 r10Var) {
            return ((AnonymousClass6) create(showEvent, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer = AndroidFullscreenWebViewAdPlayer.this;
                this.label = 1;
                if (androidFullscreenWebViewAdPlayer.destroy(this) == objF) {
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
    @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$8", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {120}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$8, reason: invalid class name */
    public static final class AnonymousClass8 extends lt2 implements bn0 {
        int label;

        public AnonymousClass8(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidFullscreenWebViewAdPlayer.this.new AnonymousClass8(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(ShowEvent showEvent, r10 r10Var) {
            return ((AnonymousClass8) create(showEvent, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                kg1 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                DisplayMessage.DisplayStarted displayStarted = new DisplayMessage.DisplayStarted(AndroidFullscreenWebViewAdPlayer.this.opportunityId);
                this.label = 1;
                if (displayMessages.emit(displayStarted, this) == objF) {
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
    /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9, reason: invalid class name */
    public /* synthetic */ class AnonymousClass9 extends nn0 implements bn0 {
        public AnonymousClass9(Object obj) {
            super(2, obj, AndroidFullscreenWebViewAdPlayer.class, "handleSessionChange", "handleSessionChange(Lcom/unity3d/ads/core/data/model/SessionChange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.bn0
        public final Object invoke(SessionChange sessionChange, r10 r10Var) {
            return ((AndroidFullscreenWebViewAdPlayer) this.receiver).handleSessionChange(sessionChange, r10Var);
        }
    }

    public AndroidFullscreenWebViewAdPlayer(WebViewAdPlayer webViewAdPlayer, String str, WebViewContainer webViewContainer, DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, OpenMeasurementRepository openMeasurementRepository, OfferwallManager offerwallManager, SendDiagnosticEvent sendDiagnosticEvent, AdRepository adRepository, OrientationRepository orientationRepository, Context context, CurrentActivityDataSource currentActivityDataSource, DisplayRecovererFactory displayRecovererFactory) {
        webViewAdPlayer.getClass();
        str.getClass();
        webViewContainer.getClass();
        deviceInfoRepository.getClass();
        sessionRepository.getClass();
        openMeasurementRepository.getClass();
        offerwallManager.getClass();
        sendDiagnosticEvent.getClass();
        adRepository.getClass();
        orientationRepository.getClass();
        context.getClass();
        currentActivityDataSource.getClass();
        displayRecovererFactory.getClass();
        this.webViewAdPlayer = webViewAdPlayer;
        this.opportunityId = str;
        this.webViewContainer = webViewContainer;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.openMeasurementRepository = openMeasurementRepository;
        this.offerwallManager = offerwallManager;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.adRepository = adRepository;
        this.orientationRepository = orientationRepository;
        this.context = context;
        this.currentActivityDataSource = currentActivityDataSource;
        this.displayRecovererFactory = displayRecovererFactory;
        this.adObject$delegate = i81.a(new lm0() { // from class: c8
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidFullscreenWebViewAdPlayer.a(this.a);
            }
        });
        this.wasDestroyed = new AtomicBoolean(false);
    }

    public static AdObject a(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer) {
        Object objB;
        try {
            l32.a aVar = l32.b;
            AdRepository adRepository = androidFullscreenWebViewAdPlayer.adRepository;
            UUID uuidFromString = UUID.fromString(androidFullscreenWebViewAdPlayer.opportunityId);
            uuidFromString.getClass();
            objB = l32.b(adRepository.getAd(ProtobufExtensionsKt.toByteString(uuidFromString)));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.g(objB)) {
            objB = null;
        }
        return (AdObject) objB;
    }

    public static j03 b(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, Throwable th) {
        if (th != null) {
            bo.d(p20.a(androidFullscreenWebViewAdPlayer.getScope().getCoroutineContext().plus(rk1.b)), null, null, new AndroidFullscreenWebViewAdPlayer$show$10$1(androidFullscreenWebViewAdPlayer, null), 3, null);
        }
        return j03.a;
    }

    private final b21 displayEventsRouter(DisplayMessage displayMessage) {
        return bo.d(getScope(), null, null, new C00441(displayMessage, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getAdObject() {
        return (AdObject) this.adObject$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Intent getIntent(Context context, AndroidShowOptions androidShowOptions, int i) {
        Intent intent = new Intent(context, (Class<?>) FullScreenWebViewDisplay.class);
        intent.putExtra("opportunityId", this.opportunityId);
        Map<String, Object> unityAdsShowOptions = androidShowOptions.getUnityAdsShowOptions();
        if (unityAdsShowOptions != null) {
            intent.putExtra("showOptions", new JSONObject(unityAdsShowOptions).toString());
        }
        intent.addFlags(i);
        intent.putExtra("orientation", ((Number) this.orientationRepository.getResumedActivityOrientation().getValue()).intValue());
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleSessionChange(SessionChange sessionChange, r10 r10Var) throws Throwable {
        if (sessionChange instanceof SessionChange.UserConsentChange) {
            WebViewAdPlayer webViewAdPlayer = this.webViewAdPlayer;
            byte[] byteArray = ((SessionChange.UserConsentChange) sessionChange).getValue().toByteArray();
            byteArray.getClass();
            Object objSendUserConsentChange = webViewAdPlayer.sendUserConsentChange(byteArray, r10Var);
            return objSendUserConsentChange == xz0.f() ? objSendUserConsentChange : j03.a;
        }
        if (!(sessionChange instanceof SessionChange.PrivacyFsmChange)) {
            iq3.a();
            return null;
        }
        WebViewAdPlayer webViewAdPlayer2 = this.webViewAdPlayer;
        byte[] byteArray2 = ((SessionChange.PrivacyFsmChange) sessionChange).getValue().toByteArray();
        byteArray2.getClass();
        Object objSendPrivacyFsmChange = webViewAdPlayer2.sendPrivacyFsmChange(byteArray2, r10Var);
        return objSendPrivacyFsmChange == xz0.f() ? objSendPrivacyFsmChange : j03.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleVolumeSettingsChange(VolumeSettingsChange volumeSettingsChange, r10 r10Var) throws Throwable {
        if (volumeSettingsChange instanceof VolumeSettingsChange.MuteChange) {
            Object objSendMuteChange = this.webViewAdPlayer.sendMuteChange(((VolumeSettingsChange.MuteChange) volumeSettingsChange).isMuted(), r10Var);
            return objSendMuteChange == xz0.f() ? objSendMuteChange : j03.a;
        }
        if (volumeSettingsChange instanceof VolumeSettingsChange.VolumeChange) {
            Object objSendVolumeChange = this.webViewAdPlayer.sendVolumeChange(((VolumeSettingsChange.VolumeChange) volumeSettingsChange).getVolume(), r10Var);
            return objSendVolumeChange == xz0.f() ? objSendVolumeChange : j03.a;
        }
        iq3.a();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object show$displayEventsRouter(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, DisplayMessage displayMessage, r10 r10Var) {
        androidFullscreenWebViewAdPlayer.displayEventsRouter(displayMessage);
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x009e, code lost:
    
        if (com.unity3d.ads.adplayer.AdPlayer.DefaultImpls.destroy(r8, r0) != r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.adplayer.AdPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object destroy(r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        WebViewContainer webViewContainer;
        DisplayRecoverer displayRecoverer;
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
            if (this.wasDestroyed.getAndSet(true)) {
                return j03.a;
            }
            this.webViewAdPlayer.dispatchShowCompleted();
            kg1 kg1Var = displayMessages;
            DisplayMessage.DisplayFinishRequest displayFinishRequest = new DisplayMessage.DisplayFinishRequest(this.opportunityId);
            anonymousClass1.label = 1;
            if (kg1Var.emit(displayFinishRequest, anonymousClass1) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            n32.b(obj);
        } else {
            if (i2 == 2) {
                n32.b(obj);
                webViewContainer = getWebViewContainer();
                anonymousClass1.label = 3;
                if (webViewContainer.destroy(anonymousClass1) != objF) {
                    displayRecoverer = this.recoverer;
                    if (displayRecoverer != null) {
                    }
                    anonymousClass1.label = 4;
                }
                return objF;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            displayRecoverer = this.recoverer;
            if (displayRecoverer != null) {
                displayRecoverer.stop();
            }
            anonymousClass1.label = 4;
        }
        if (this.openMeasurementRepository.hasSessionFinished(ByteStringsKt.toByteStringUtf8(this.opportunityId))) {
            anonymousClass1.label = 2;
            if (t50.a(1000L, anonymousClass1) != objF) {
            }
            return objF;
        }
        webViewContainer = getWebViewContainer();
        anonymousClass1.label = 3;
        if (webViewContainer.destroy(anonymousClass1) != objF) {
        }
        return objF;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void dispatchShowCompleted() {
        this.webViewAdPlayer.dispatchShowCompleted();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public mh0 getOnLoadEvent() {
        return this.webViewAdPlayer.getOnLoadEvent();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public mh0 getOnOfferwallEvent() {
        return this.webViewAdPlayer.getOnOfferwallEvent();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public mh0 getOnShowEvent() {
        return this.webViewAdPlayer.getOnShowEvent();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public o20 getScope() {
        return this.webViewAdPlayer.getScope();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public WebViewContainer getWebViewContainer() {
        return this.webViewContainer;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object onAllowedPiiChange(byte[] bArr, r10 r10Var) {
        return this.webViewAdPlayer.onAllowedPiiChange(bArr, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object onBroadcastEvent(String str, r10 r10Var) {
        return this.webViewAdPlayer.onBroadcastEvent(str, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object requestShow(Map<String, ? extends Object> map, r10 r10Var) {
        return this.webViewAdPlayer.requestShow(map, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendActivityDestroyed(r10 r10Var) {
        return this.webViewAdPlayer.sendActivityDestroyed(r10Var);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendFocusChange(boolean z, r10 r10Var) {
        return this.webViewAdPlayer.sendFocusChange(z, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendMuteChange(boolean z, r10 r10Var) {
        return this.webViewAdPlayer.sendMuteChange(z, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendOfferwallEvent(OfferwallEvent offerwallEvent, r10 r10Var) {
        return this.webViewAdPlayer.sendOfferwallEvent(offerwallEvent, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendPrivacyFsmChange(byte[] bArr, r10 r10Var) {
        return this.webViewAdPlayer.sendPrivacyFsmChange(bArr, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendUserConsentChange(byte[] bArr, r10 r10Var) {
        return this.webViewAdPlayer.sendUserConsentChange(bArr, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendVisibilityChange(boolean z, r10 r10Var) {
        return this.webViewAdPlayer.sendVisibilityChange(z, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendVolumeChange(double d, r10 r10Var) {
        return this.webViewAdPlayer.sendVolumeChange(d, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void show(ShowOptions showOptions) {
        Context context;
        showOptions.getClass();
        if (!(showOptions instanceof AndroidShowOptions)) {
            kn.a("Failed requirement.");
            return;
        }
        AndroidShowOptions androidShowOptions = (AndroidShowOptions) showOptions;
        this.recoverer = this.displayRecovererFactory.create(this.opportunityId, getAdObject(), androidShowOptions, getScope());
        boolean zIsOfferwallAd = androidShowOptions.isOfferwallAd();
        ax axVarC = cx.c(null, 1, null);
        final fk2 fk2VarE = rh0.E(displayMessages, new C00451(axVarC, null));
        rh0.x(rh0.C(new mh0() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;
                final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

                @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2$1, reason: invalid class name */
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

                public AnonymousClass2(nh0 nh0Var, AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer) {
                    this.$this_unsafeFlow = nh0Var;
                    this.this$0 = androidFullscreenWebViewAdPlayer;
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
                        if (vz0.a(((DisplayMessage) obj).getOpportunityId(), this.this$0.opportunityId)) {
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
                Object objCollect = fk2VarE.collect(new AnonymousClass2(nh0Var, this), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        }, new AnonymousClass3(this)), getScope());
        rh0.x(rh0.C(this.deviceInfoRepository.getVolumeSettingsChange(), new AnonymousClass4(this)), getScope());
        final fk2 onShowEvent = this.webViewAdPlayer.getOnShowEvent();
        rh0.x(rh0.C(new mh0() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2$1, reason: invalid class name */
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
                        ShowEvent showEvent = (ShowEvent) obj;
                        if ((showEvent instanceof ShowEvent.Completed) || (showEvent instanceof ShowEvent.Error)) {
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
                Object objCollect = onShowEvent.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        }, new AnonymousClass6(null)), getScope());
        final fk2 onShowEvent2 = this.webViewAdPlayer.getOnShowEvent();
        rh0.x(rh0.C(new mh0() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3$2$1, reason: invalid class name */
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
                        if (((ShowEvent) obj) instanceof ShowEvent.Started) {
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
                Object objCollect = onShowEvent2.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        }, new AnonymousClass8(null)), getScope());
        rh0.x(rh0.C(this.sessionRepository.getOnChange(), new AnonymousClass9(this)), getScope());
        j21.h(getScope().getCoroutineContext()).a0(new nm0() { // from class: b8
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return AndroidFullscreenWebViewAdPlayer.b(this.a, (Throwable) obj);
            }
        });
        AdObject adObject = getAdObject();
        WeakReference<Activity> activity = adObject != null ? adObject.getActivity() : null;
        Activity activity2 = activity != null ? activity.get() : null;
        boolean z = activity2 != null;
        if (z) {
            ClientProperties.setActivity(activity2);
        }
        if (activity != null && !z) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_activity_not_available", (Double) null, (Map) null, (Map) null, getAdObject(), (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
        }
        if (zIsOfferwallAd) {
            bo.d(getScope(), null, null, new AnonymousClass12(axVarC, this, showOptions, null), 3, null);
            return;
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_ad_viewer_fullscreen", (Double) null, (Map) null, (Map) null, getAdObject(), (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
        Integer numValueOf = Integer.valueOf(this.sessionRepository.getNativeConfiguration().getOverwriteIntentFlagActivity());
        Integer num = numValueOf.intValue() != 0 ? numValueOf : null;
        int iIntValue = num != null ? num.intValue() : 268500992;
        if (z) {
            activity2.getClass();
            context = activity2;
        } else {
            context = this.context;
        }
        bo.d(getScope(), null, null, new AnonymousClass11(axVarC, iIntValue, 268500992, this, context, showOptions, getIntent(context, androidShowOptions, iIntValue), null), 3, null);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final kg1 getDisplayMessages() {
            return AndroidFullscreenWebViewAdPlayer.displayMessages;
        }

        private Companion() {
        }
    }
}
