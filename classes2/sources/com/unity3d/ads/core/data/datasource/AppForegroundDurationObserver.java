package com.unity3d.ads.core.data.datasource;

import android.os.SystemClock;
import com.unity3d.ads.core.data.datasource.AppForegroundDurationObserver;
import com.unity3d.services.core.properties.SdkProperties;
import defpackage.bn0;
import defpackage.d50;
import defpackage.dq2;
import defpackage.h20;
import defpackage.i20;
import defpackage.j03;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.mg1;
import defpackage.n32;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.xz0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AppForegroundDurationObserver implements ForegroundDurationReader {
    private final AtomicLong accumulatedBackgroundMs;
    private final AtomicLong backgroundStartMs;
    private final h20 defaultDispatcher;
    private final lm0 elapsedRealtimeProvider;
    private final lm0 initTimeProvider;
    private final AtomicBoolean isInBackground;
    private final mg1 isRunning;
    private final LifecycleDataSource lifecycleDataSource;
    private final o20 scope;

    public AppForegroundDurationObserver(LifecycleDataSource lifecycleDataSource, h20 h20Var, lm0 lm0Var, lm0 lm0Var2) {
        lifecycleDataSource.getClass();
        h20Var.getClass();
        lm0Var.getClass();
        lm0Var2.getClass();
        this.lifecycleDataSource = lifecycleDataSource;
        this.defaultDispatcher = h20Var;
        this.elapsedRealtimeProvider = lm0Var;
        this.initTimeProvider = lm0Var2;
        this.isRunning = dq2.a(Boolean.FALSE);
        this.accumulatedBackgroundMs = new AtomicLong(0L);
        this.backgroundStartMs = new AtomicLong(0L);
        this.isInBackground = new AtomicBoolean(false);
        this.scope = p20.a(h20Var.plus(new AppForegroundDurationObserver$special$$inlined$CoroutineExceptionHandler$1(i20.Ro)));
    }

    public static long a() {
        return SystemClock.elapsedRealtime();
    }

    public static long b() {
        return SdkProperties.getInitializationTime();
    }

    private final long currentAccumulatedBackgroundMs(long j, long j2) {
        long j3 = this.accumulatedBackgroundMs.get();
        return !this.isInBackground.get() ? j3 : j3 + Math.max(0L, j2 - Math.max(this.backgroundStartMs.get(), j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBackground() {
        if (this.isInBackground.compareAndSet(false, true)) {
            this.backgroundStartMs.set(((Number) this.elapsedRealtimeProvider.invoke()).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onForeground() {
        if (this.isInBackground.compareAndSet(true, false)) {
            long jLongValue = ((Number) this.initTimeProvider.invoke()).longValue();
            if (jLongValue == 0) {
                return;
            }
            long jMax = Math.max(this.backgroundStartMs.get(), jLongValue);
            this.accumulatedBackgroundMs.addAndGet(Math.max(0L, ((Number) this.elapsedRealtimeProvider.invoke()).longValue() - jMax));
        }
    }

    @Override // com.unity3d.ads.core.data.datasource.ForegroundDurationReader
    public long getSessionDurationInForegroundMs() {
        long jLongValue = ((Number) this.initTimeProvider.invoke()).longValue();
        if (jLongValue == 0) {
            return 0L;
        }
        long jLongValue2 = ((Number) this.elapsedRealtimeProvider.invoke()).longValue();
        return Math.max(0L, (jLongValue2 - jLongValue) - currentAccumulatedBackgroundMs(jLongValue, jLongValue2));
    }

    public final void invoke() {
        Object value;
        Boolean bool;
        mg1 mg1Var = this.isRunning;
        do {
            value = mg1Var.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!mg1Var.a(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        if (!this.lifecycleDataSource.appIsForeground()) {
            this.isInBackground.set(true);
            long jLongValue = ((Number) this.initTimeProvider.invoke()).longValue();
            AtomicLong atomicLong = this.backgroundStartMs;
            if (jLongValue == 0) {
                jLongValue = ((Number) this.elapsedRealtimeProvider.invoke()).longValue();
            }
            atomicLong.set(jLongValue);
        }
        rh0.x(rh0.C(this.lifecycleDataSource.getAppActive(), new AnonymousClass2(null)), this.scope);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.AppForegroundDurationObserver$invoke$2", f = "AppForegroundDurationObserver.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.AppForegroundDurationObserver$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = AppForegroundDurationObserver.this.new AnonymousClass2(r10Var);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        public final Object invoke(boolean z, r10 r10Var) {
            return ((AnonymousClass2) create(Boolean.valueOf(z), r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            boolean z = this.Z$0;
            AppForegroundDurationObserver appForegroundDurationObserver = AppForegroundDurationObserver.this;
            if (z) {
                appForegroundDurationObserver.onForeground();
            } else {
                appForegroundDurationObserver.onBackground();
            }
            return j03.a;
        }

        @Override // defpackage.bn0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (r10) obj2);
        }
    }

    public /* synthetic */ AppForegroundDurationObserver(LifecycleDataSource lifecycleDataSource, h20 h20Var, lm0 lm0Var, lm0 lm0Var2, int i, d50 d50Var) {
        this(lifecycleDataSource, h20Var, (i & 4) != 0 ? new lm0() { // from class: ni
            @Override // defpackage.lm0
            public final Object invoke() {
                return Long.valueOf(AppForegroundDurationObserver.a());
            }
        } : lm0Var, (i & 8) != 0 ? new lm0() { // from class: oi
            @Override // defpackage.lm0
            public final Object invoke() {
                return Long.valueOf(AppForegroundDurationObserver.b());
            }
        } : lm0Var2);
    }
}
