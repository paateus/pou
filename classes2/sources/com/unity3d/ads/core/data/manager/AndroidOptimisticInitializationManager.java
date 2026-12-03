package com.unity3d.ads.core.data.manager;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.TriggerInitializeListener;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.preferences.AndroidPreferences;
import defpackage.b21;
import defpackage.bn0;
import defpackage.bo;
import defpackage.bw;
import defpackage.d50;
import defpackage.fn;
import defpackage.h20;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.t50;
import defpackage.tv;
import defpackage.vz0;
import defpackage.xz0;
import defpackage.zn;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidOptimisticInitializationManager implements OptimisticInitializationManager {
    public static final Companion Companion = new Companion(null);
    private static final String DIAGNOSTIC_EVENT = "native_initialize_success_optimistically";
    private static final String KEY_LAST_SUCCESS = "last_init_success";
    private static final String PREFERENCES_FILE = "unityads-optimistic-init";
    private final h20 ioDispatcher;
    private final Logger logger;
    private final o20 optimisticScope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final StaticDeviceInfoDataSource staticDeviceInfoDataSource;
    private final AtomicBoolean terminal;
    private volatile b21 timerJob;
    private final TriggerInitializeListener triggerInitializeListener;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$onInitializationFinished$1", f = "AndroidOptimisticInitializationManager.kt", l = {91}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$onInitializationFinished$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        int label;

        public AnonymousClass1(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidOptimisticInitializationManager.this.new AnonymousClass1(r10Var);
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
                AndroidOptimisticInitializationManager androidOptimisticInitializationManager = AndroidOptimisticInitializationManager.this;
                this.label = 1;
                if (androidOptimisticInitializationManager.storeKey(this) == objF) {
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
    @r40(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager", f = "AndroidOptimisticInitializationManager.kt", l = {108}, m = "storeKey")
    /* renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$storeKey$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00821 extends s10 {
        int label;
        /* synthetic */ Object result;

        public C00821(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidOptimisticInitializationManager.this.storeKey(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$storeKey$2", f = "AndroidOptimisticInitializationManager.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$storeKey$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ String $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, r10 r10Var) {
            super(2, r10Var);
            this.$key = str;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass2(this.$key, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            AndroidPreferences.setString(AndroidOptimisticInitializationManager.PREFERENCES_FILE, AndroidOptimisticInitializationManager.KEY_LAST_SUCCESS, this.$key);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager", f = "AndroidOptimisticInitializationManager.kt", l = {59, 71}, m = "tryOptimisticCompletion")
    /* renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00831 extends s10 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00831(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidOptimisticInitializationManager.this.tryOptimisticCompletion(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$2", f = "AndroidOptimisticInitializationManager.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00842 extends lt2 implements bn0 {
        int label;

        public C00842(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new C00842(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00842) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label == 0) {
                n32.b(obj);
                return AndroidPreferences.getString(AndroidOptimisticInitializationManager.PREFERENCES_FILE, AndroidOptimisticInitializationManager.KEY_LAST_SUCCESS);
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$3", f = "AndroidOptimisticInitializationManager.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$3, reason: invalid class name */
    public static final class AnonymousClass3 extends lt2 implements bn0 {
        int label;

        public AnonymousClass3(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass3(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass3) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            AndroidPreferences.removeKey(AndroidOptimisticInitializationManager.PREFERENCES_FILE, AndroidOptimisticInitializationManager.KEY_LAST_SUCCESS);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$4", f = "AndroidOptimisticInitializationManager.kt", l = {80}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$4, reason: invalid class name */
    public static final class AnonymousClass4 extends lt2 implements bn0 {
        final /* synthetic */ int $delayMs;
        int label;
        final /* synthetic */ AndroidOptimisticInitializationManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(int i, AndroidOptimisticInitializationManager androidOptimisticInitializationManager, r10 r10Var) {
            super(2, r10Var);
            this.$delayMs = i;
            this.this$0 = androidOptimisticInitializationManager;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass4(this.$delayMs, this.this$0, r10Var);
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
                long j = this.$delayMs;
                this.label = 1;
                if (t50.a(j, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            this.this$0.sendOptimistic();
            return j03.a;
        }
    }

    public AndroidOptimisticInitializationManager(SessionRepository sessionRepository, TriggerInitializeListener triggerInitializeListener, SendDiagnosticEvent sendDiagnosticEvent, o20 o20Var, StaticDeviceInfoDataSource staticDeviceInfoDataSource, Logger logger, h20 h20Var) {
        sessionRepository.getClass();
        triggerInitializeListener.getClass();
        sendDiagnosticEvent.getClass();
        o20Var.getClass();
        staticDeviceInfoDataSource.getClass();
        logger.getClass();
        h20Var.getClass();
        this.sessionRepository = sessionRepository;
        this.triggerInitializeListener = triggerInitializeListener;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.optimisticScope = o20Var;
        this.staticDeviceInfoDataSource = staticDeviceInfoDataSource;
        this.logger = logger;
        this.ioDispatcher = h20Var;
        this.terminal = new AtomicBoolean(false);
    }

    private final String computeKey() {
        String gameId = this.sessionRepository.getGameId();
        if (gameId == null) {
            gameId = "";
        }
        return bw.c0(tv.o(gameId, "4.21.0", this.staticDeviceInfoDataSource.getBundleVersion()), "|", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendOptimistic() {
        if (this.terminal.compareAndSet(false, true)) {
            try {
                Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: timer fired, sending success callback", null, 2, null);
                this.triggerInitializeListener.success();
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DIAGNOSTIC_EVENT, (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
            } catch (Throwable th) {
                this.logger.trace("Optimistic init: failed to send success callback: " + th.getMessage(), th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object storeKey(r10 r10Var) throws Throwable {
        C00821 c00821;
        if (r10Var instanceof C00821) {
            c00821 = (C00821) r10Var;
            int i = c00821.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00821.label = i - Integer.MIN_VALUE;
            } else {
                c00821 = new C00821(r10Var);
            }
        }
        Object obj = c00821.result;
        Object objF = xz0.f();
        int i2 = c00821.label;
        try {
            if (i2 == 0) {
                n32.b(obj);
                String strComputeKey = computeKey();
                h20 h20Var = this.ioDispatcher;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(strComputeKey, null);
                c00821.label = 1;
                Object objG = zn.g(h20Var, anonymousClass2, c00821);
                this = objG;
                if (objG == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                this = this;
            }
        } catch (Exception e) {
            Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: failed to store key: " + e.getMessage(), null, 2, null);
        }
        return j03.a;
    }

    @Override // com.unity3d.ads.core.data.manager.OptimisticInitializationManager
    public void onInitializationFinished(boolean z) {
        this.terminal.set(true);
        b21 b21Var = this.timerJob;
        if (b21Var != null) {
            b21.a.a(b21Var, null, 1, null);
        }
        if (z) {
            bo.d(this.optimisticScope, null, null, new AnonymousClass1(null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.data.manager.OptimisticInitializationManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object tryOptimisticCompletion(r10 r10Var) throws Throwable {
        C00831 c00831;
        String strComputeKey;
        int i;
        Exception exc;
        int i2;
        h20 h20Var;
        AnonymousClass3 anonymousClass3;
        if (r10Var instanceof C00831) {
            c00831 = (C00831) r10Var;
            int i3 = c00831.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00831.label = i3 - Integer.MIN_VALUE;
            } else {
                c00831 = new C00831(r10Var);
            }
        }
        Object obj = c00831.result;
        Object objF = xz0.f();
        int i4 = c00831.label;
        try {
            if (i4 == 0) {
                n32.b(obj);
                b21 b21Var = this.timerJob;
                if (b21Var != null) {
                    b21.a.a(b21Var, null, 1, null);
                }
                this.timerJob = null;
                this.terminal.set(false);
                int optimisticInitDelayMs = this.sessionRepository.getNativeConfiguration().getOptimisticInitDelayMs();
                if (optimisticInitDelayMs <= 0) {
                    return fn.a(false);
                }
                strComputeKey = computeKey();
                h20 h20Var2 = this.ioDispatcher;
                C00842 c00842 = new C00842(null);
                c00831.L$0 = strComputeKey;
                c00831.I$0 = optimisticInitDelayMs;
                c00831.label = 1;
                Object objG = zn.g(h20Var2, c00842, c00831);
                if (objG == objF) {
                    return objF;
                }
                i = optimisticInitDelayMs;
                obj = objG;
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = c00831.I$0;
                    try {
                        n32.b(obj);
                    } catch (Exception e) {
                        exc = e;
                        Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: failed to delete key: " + exc.getMessage(), null, 2, null);
                        this.timerJob = bo.d(this.optimisticScope, null, null, new AnonymousClass4(i2, this, null), 3, null);
                        Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: timer armed for " + i2 + "ms", null, 2, null);
                        return fn.a(true);
                    }
                    this.timerJob = bo.d(this.optimisticScope, null, null, new AnonymousClass4(i2, this, null), 3, null);
                    Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: timer armed for " + i2 + "ms", null, 2, null);
                    return fn.a(true);
                }
                i = c00831.I$0;
                strComputeKey = (String) c00831.L$0;
                n32.b(obj);
            }
            if (!vz0.a((String) obj, strComputeKey)) {
                return fn.a(false);
            }
            try {
                h20Var = this.ioDispatcher;
                anonymousClass3 = new AnonymousClass3(null);
                c00831.L$0 = null;
                c00831.I$0 = i;
                c00831.label = 2;
            } catch (Exception e2) {
                exc = e2;
                i2 = i;
                Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: failed to delete key: " + exc.getMessage(), null, 2, null);
                this.timerJob = bo.d(this.optimisticScope, null, null, new AnonymousClass4(i2, this, null), 3, null);
                Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: timer armed for " + i2 + "ms", null, 2, null);
                return fn.a(true);
            }
            if (zn.g(h20Var, anonymousClass3, c00831) != objF) {
                i2 = i;
                this.timerJob = bo.d(this.optimisticScope, null, null, new AnonymousClass4(i2, this, null), 3, null);
                Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: timer armed for " + i2 + "ms", null, 2, null);
                return fn.a(true);
            }
            return objF;
        } catch (Exception e3) {
            Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: failed to read key: " + e3.getMessage(), null, 2, null);
            return fn.a(false);
        }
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
