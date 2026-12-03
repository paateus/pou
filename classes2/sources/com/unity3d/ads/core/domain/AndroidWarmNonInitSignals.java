package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import defpackage.bn0;
import defpackage.bo;
import defpackage.fn;
import defpackage.h20;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;
import defpackage.yv2;
import defpackage.zn;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidWarmNonInitSignals implements WarmNonInitSignals {
    private final h20 ioDispatcher;
    private final Logger logger;
    private final PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final AtomicBoolean started;
    private final o20 warmUpScope;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidWarmNonInitSignals$invoke$1", f = "AndroidWarmNonInitSignals.kt", l = {36}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidWarmNonInitSignals$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        long J$0;
        int label;

        public AnonymousClass1(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWarmNonInitSignals.this.new AnonymousClass1(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            long j;
            Object objB;
            Throwable thE;
            Object objF = xz0.f();
            int i = this.label;
            try {
                if (i == 0) {
                    n32.b(obj);
                    long jB = yv2.a.b();
                    AndroidWarmNonInitSignals androidWarmNonInitSignals = AndroidWarmNonInitSignals.this;
                    try {
                        l32.a aVar = l32.b;
                        h20 h20Var = androidWarmNonInitSignals.ioDispatcher;
                        AndroidWarmNonInitSignals$invoke$1$result$1$1 androidWarmNonInitSignals$invoke$1$result$1$1 = new AndroidWarmNonInitSignals$invoke$1$result$1$1(androidWarmNonInitSignals, null);
                        this.J$0 = jB;
                        this.label = 1;
                        if (zn.g(h20Var, androidWarmNonInitSignals$invoke$1$result$1$1, this) == objF) {
                            return objF;
                        }
                        j = jB;
                    } catch (Throwable th2) {
                        th = th2;
                        j = jB;
                        l32.a aVar2 = l32.b;
                        objB = l32.b(n32.a(th));
                        thE = l32.e(objB);
                        if (thE != null) {
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidWarmNonInitSignals.this.sendDiagnosticEvent, l32.h(objB) ? "native_warm_non_init_signals_success_time" : "native_warm_non_init_signals_failure_time", fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                        return j03.a;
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
                        thE = l32.e(objB);
                        if (thE != null) {
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidWarmNonInitSignals.this.sendDiagnosticEvent, l32.h(objB) ? "native_warm_non_init_signals_success_time" : "native_warm_non_init_signals_failure_time", fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                        return j03.a;
                    }
                }
                objB = l32.b(j03.a);
                thE = l32.e(objB);
                if (thE != null) {
                    AndroidWarmNonInitSignals.this.logger.error("Failed to warm non-init signals: " + thE.getMessage(), thE);
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidWarmNonInitSignals.this.sendDiagnosticEvent, l32.h(objB) ? "native_warm_non_init_signals_success_time" : "native_warm_non_init_signals_failure_time", fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                return j03.a;
            } catch (CancellationException e) {
                throw e;
            }
        }
    }

    public AndroidWarmNonInitSignals(o20 o20Var, h20 h20Var, PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource, SendDiagnosticEvent sendDiagnosticEvent, Logger logger) {
        o20Var.getClass();
        h20Var.getClass();
        privacyDeviceInfoDataSource.getClass();
        sendDiagnosticEvent.getClass();
        logger.getClass();
        this.warmUpScope = o20Var;
        this.ioDispatcher = h20Var;
        this.privacyDeviceInfoDataSource = privacyDeviceInfoDataSource;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        this.started = new AtomicBoolean(false);
    }

    @Override // com.unity3d.ads.core.domain.WarmNonInitSignals
    public void invoke() {
        if (this.started.compareAndSet(false, true)) {
            bo.d(this.warmUpScope, null, null, new AnonymousClass1(null), 3, null);
        }
    }
}
