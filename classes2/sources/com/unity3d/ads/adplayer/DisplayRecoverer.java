package com.unity3d.ads.adplayer;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.DisplayMessage;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.cc1;
import defpackage.d50;
import defpackage.fn;
import defpackage.fw2;
import defpackage.j03;
import defpackage.kg1;
import defpackage.l32;
import defpackage.lt2;
import defpackage.mh0;
import defpackage.n32;
import defpackage.nh0;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.s10;
import defpackage.vz0;
import defpackage.xx2;
import defpackage.xz0;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class DisplayRecoverer {
    public static final Companion Companion = new Companion(null);
    public static final long DEFAULT_MAX_BACKGROUND_AGE_MS = 30000;
    public static final String EXTRA_RECOVERY_REATTACH = "isRecoveryReattach";
    private static final long RECOVERY_TIMEOUT_MS = 5000;
    private final AdObject adObject;
    private final Context context;
    private final AtomicLong displayHiddenAtMs;
    private final FocusRepository focusRepository;
    private final AtomicBoolean incidentInProgress;
    private final String opportunityId;
    private final OrientationRepository orientationRepository;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final AndroidShowOptions showOptions;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.DisplayRecoverer", f = "DisplayRecoverer.kt", l = {151, 172}, m = "attemptDisplayRecovery")
    /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$1, reason: invalid class name */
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
            return DisplayRecoverer.this.attemptDisplayRecovery(false, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.DisplayRecoverer", f = "DisplayRecoverer.kt", l = {Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE}, m = "handleExternalDestroy")
    /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$handleExternalDestroy$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00561 extends s10 {
        int label;
        /* synthetic */ Object result;

        public C00561(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisplayRecoverer.this.handleExternalDestroy(false, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.DisplayRecoverer$start$2", f = "DisplayRecoverer.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = DisplayRecoverer.this.new AnonymousClass2(r10Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.bn0
        public final Object invoke(DisplayMessage.VisibilityChanged visibilityChanged, r10 r10Var) {
            return ((AnonymousClass2) create(visibilityChanged, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            boolean zIsVisible = ((DisplayMessage.VisibilityChanged) this.L$0).isVisible();
            DisplayRecoverer displayRecoverer = DisplayRecoverer.this;
            if (zIsVisible) {
                displayRecoverer.displayHiddenAtMs.set(0L);
            } else {
                fn.a(displayRecoverer.displayHiddenAtMs.compareAndSet(0L, SystemClock.elapsedRealtime()));
            }
            return j03.a;
        }
    }

    public DisplayRecoverer(String str, AdObject adObject, SessionRepository sessionRepository, FocusRepository focusRepository, SendDiagnosticEvent sendDiagnosticEvent, Context context, OrientationRepository orientationRepository, AndroidShowOptions androidShowOptions) {
        str.getClass();
        sessionRepository.getClass();
        focusRepository.getClass();
        sendDiagnosticEvent.getClass();
        context.getClass();
        orientationRepository.getClass();
        androidShowOptions.getClass();
        this.opportunityId = str;
        this.adObject = adObject;
        this.sessionRepository = sessionRepository;
        this.focusRepository = focusRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.context = context;
        this.orientationRepository = orientationRepository;
        this.showOptions = androidShowOptions;
        this.incidentInProgress = new AtomicBoolean(false);
        this.displayHiddenAtMs = new AtomicLong(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e6, code lost:
    
        if (r1 == r3) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object attemptDisplayRecovery(boolean z, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        WeakReference<Activity> activity;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objE = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        boolean z2 = true;
        if (i2 == 0) {
            n32.b(objE);
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_display_recovery_attempt", (Double) null, (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
            AdObject adObject = this.adObject;
            if ((adObject != null ? adObject.getWebViewLessLoadingRequiredData() : null) != null) {
                fail("webview_less_unsupported");
                return fn.a(false);
            }
            if (z) {
                fail("task_removed");
                return fn.a(false);
            }
            long j = this.displayHiddenAtMs.get();
            if (j != 0 && SystemClock.elapsedRealtime() - j > maxBackgroundAgeMs()) {
                fail("background_age_exceeded");
                return fn.a(false);
            }
            DisplayRecoverer$attemptDisplayRecovery$foregrounded$1 displayRecoverer$attemptDisplayRecovery$foregrounded$1 = new DisplayRecoverer$attemptDisplayRecovery$foregrounded$1(this, null);
            anonymousClass1.label = 1;
            objE = fw2.e(RECOVERY_TIMEOUT_MS, displayRecoverer$attemptDisplayRecovery$foregrounded$1, anonymousClass1);
            if (objE != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objE);
            if (((DisplayMessage) objE) != null) {
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_display_recovery_success", (Double) null, (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
            } else {
                fail("confirm_timeout");
                z2 = false;
            }
            return fn.a(z2);
        }
        n32.b(objE);
        Activity activity2 = (Activity) objE;
        if (activity2 == null) {
            fail("foreground_timeout");
            return fn.a(false);
        }
        AdObject adObject2 = this.adObject;
        Activity activity3 = (adObject2 == null || (activity = adObject2.getActivity()) == null) ? null : activity.get();
        if (activity3 != null && activity3 != activity2) {
            fail("host_mismatch");
            return fn.a(false);
        }
        DisplayRecoverer$attemptDisplayRecovery$confirmed$1 displayRecoverer$attemptDisplayRecovery$confirmed$1 = new DisplayRecoverer$attemptDisplayRecovery$confirmed$1(this, activity2, null);
        anonymousClass1.label = 2;
        objE = fw2.e(RECOVERY_TIMEOUT_MS, displayRecoverer$attemptDisplayRecovery$confirmed$1, anonymousClass1);
    }

    private final void fail(String str) {
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_display_recovery_failure", (Double) null, cc1.f(xx2.a("reason", str)), (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 234, (Object) null);
    }

    private final Intent getIntent(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) FullScreenWebViewDisplay.class);
        intent.putExtra("opportunityId", this.opportunityId);
        Map<String, Object> unityAdsShowOptions = this.showOptions.getUnityAdsShowOptions();
        if (unityAdsShowOptions != null) {
            intent.putExtra("showOptions", new JSONObject(unityAdsShowOptions).toString());
        }
        intent.addFlags(i);
        intent.putExtra("orientation", ((Number) this.orientationRepository.getResumedActivityOrientation().getValue()).intValue());
        intent.putExtra(EXTRA_RECOVERY_REATTACH, true);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: launchDisplay-IoAF18A, reason: not valid java name */
    public final Object m28launchDisplayIoAF18A(Context context) {
        Object objB;
        Object objB2;
        Integer numValueOf = Integer.valueOf(this.sessionRepository.getNativeConfiguration().getOverwriteIntentFlagActivity());
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 268500992;
        try {
            l32.a aVar = l32.b;
            context.startActivity(getIntent(context, iIntValue));
            objB = l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE == null) {
            return objB;
        }
        try {
        } catch (Throwable th2) {
            l32.a aVar3 = l32.b;
            objB2 = l32.b(n32.a(th2));
        }
        if (iIntValue == 268500992) {
            throw thE;
        }
        context.startActivity(getIntent(context, 268500992));
        objB2 = l32.b(j03.a);
        return objB2;
    }

    private final long maxBackgroundAgeMs() {
        Integer numValueOf = Integer.valueOf(this.sessionRepository.getFeatureFlags().getRecoverFullscreenDisplayMaxBackgroundAgeMs());
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : DEFAULT_MAX_BACKGROUND_AGE_MS;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007d A[Catch: all -> 0x002e, CancellationException -> 0x00a3, TryCatch #2 {CancellationException -> 0x00a3, all -> 0x002e, blocks: (B:11:0x002a, B:26:0x0071, B:31:0x007d, B:32:0x0084, B:21:0x0047, B:23:0x0068), top: B:41:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleExternalDestroy(boolean z, r10 r10Var) {
        C00561 c00561;
        Object objB;
        if (r10Var instanceof C00561) {
            c00561 = (C00561) r10Var;
            int i = c00561.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00561.label = i - Integer.MIN_VALUE;
            } else {
                c00561 = new C00561(r10Var);
            }
        }
        Object objAttemptDisplayRecovery = c00561.result;
        Object objF = xz0.f();
        int i2 = c00561.label;
        boolean z2 = true;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            l32.a aVar = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (i2 == 0) {
            n32.b(objAttemptDisplayRecovery);
            if (!this.incidentInProgress.compareAndSet(false, true)) {
                return fn.a(true);
            }
            l32.a aVar2 = l32.b;
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_display_external_destroy", (Double) null, (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
            boolean zConsumeTaskRemoved = AdTaskRemovalDetectionService.Companion.consumeTaskRemoved();
            if (!z) {
                c00561.label = 1;
                objAttemptDisplayRecovery = attemptDisplayRecovery(zConsumeTaskRemoved, c00561);
                if (objAttemptDisplayRecovery == objF) {
                    return objF;
                }
            }
            z2 = false;
            if (z2) {
                this.incidentInProgress.set(false);
            }
            objB = l32.b(fn.a(z2));
            return !l32.g(objB) ? fn.a(false) : objB;
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(objAttemptDisplayRecovery);
        if (!((Boolean) objAttemptDisplayRecovery).booleanValue()) {
            z2 = false;
        }
        if (z2) {
        }
        objB = l32.b(fn.a(z2));
        if (!l32.g(objB)) {
        }
    }

    public final void start(o20 o20Var) {
        o20Var.getClass();
        final kg1 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
        final mh0 mh0Var = new mh0() { // from class: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;

                @r40(c = "com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2", f = "DisplayRecoverer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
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
                        if (obj instanceof DisplayMessage.VisibilityChanged) {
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
                Object objCollect = displayMessages.collect(new AnonymousClass2(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        };
        rh0.x(rh0.C(new mh0() { // from class: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;
                final /* synthetic */ DisplayRecoverer this$0;

                @r40(c = "com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2", f = "DisplayRecoverer.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2$1, reason: invalid class name */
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

                public AnonymousClass2(nh0 nh0Var, DisplayRecoverer displayRecoverer) {
                    this.$this_unsafeFlow = nh0Var;
                    this.this$0 = displayRecoverer;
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
                        if (vz0.a(((DisplayMessage.VisibilityChanged) obj).getOpportunityId(), this.this$0.opportunityId)) {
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
                Object objCollect = mh0Var.collect(new AnonymousClass2(nh0Var, this), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        }, new AnonymousClass2(null)), o20Var);
    }

    public final void stop() {
        AdTaskRemovalDetectionService.Companion.stop(this.context);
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
