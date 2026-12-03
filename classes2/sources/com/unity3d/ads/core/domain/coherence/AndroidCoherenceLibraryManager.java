package com.unity3d.ads.core.domain.coherence;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.coherence.a;
import defpackage.bv;
import defpackage.d50;
import defpackage.dv;
import defpackage.ev;
import defpackage.j03;
import defpackage.rw;
import defpackage.yv2;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidCoherenceLibraryManager implements CoherenceLibraryManager {
    private static final Companion Companion = new Companion(null);
    private static final int PRODUCT_ID = 2;
    private final Context appContext;
    private dv cachedPipeline;
    private final AtomicBoolean initialized;
    private final Logger logger;
    private final Object pipelineLock;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public AndroidCoherenceLibraryManager(Context context, Logger logger, SendDiagnosticEvent sendDiagnosticEvent) {
        context.getClass();
        logger.getClass();
        sendDiagnosticEvent.getClass();
        this.logger = logger;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.appContext = context.getApplicationContext();
        this.initialized = new AtomicBoolean(false);
        this.pipelineLock = new Object();
    }

    private final void initializeLibrary() {
        if (this.initialized.get()) {
            return;
        }
        synchronized (this) {
            if (this.initialized.get()) {
                return;
            }
            bv bvVarA = new bv.a(this.appContext).b(2).a();
            bvVarA.getClass();
            long jB = yv2.a.b();
            a.e(bvVarA);
            this.initialized.set(true);
            j03 j03Var = j03.a;
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_init_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
        }
    }

    @Override // com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager
    public byte[] executeWasmData() {
        dv dvVar;
        synchronized (this.pipelineLock) {
            dvVar = this.cachedPipeline;
        }
        if (dvVar == null) {
            return new byte[0];
        }
        try {
            long jB = yv2.a.b();
            byte[] bArrE = dvVar.E(new byte[0]);
            bArrE.getClass();
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_execute_wasm_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            return bArrE;
        } catch (Throwable th) {
            this.logger.error("CoherenceLibrary WASM execution failed", th);
            return null;
        }
    }

    @Override // com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager
    public byte[] getCommonAttributes(int i) {
        try {
            initializeLibrary();
            rw rwVarA = new rw.a().c(2).b(i).a();
            rwVarA.getClass();
            long jB = yv2.a.b();
            byte[] bArrA = a.d().b().a(rwVarA);
            if (bArrA == null) {
                return bArrA;
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_get_common_attributes_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            return bArrA;
        } catch (Throwable th) {
            this.logger.error("CoherenceLibrary fetching payload failed", th);
            return null;
        }
    }

    @Override // com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager
    public void initialize(byte[] bArr) {
        bArr.getClass();
        try {
            initializeLibrary();
            if (bArr.length == 0) {
                return;
            }
            long jB = yv2.a.b();
            synchronized (this.pipelineLock) {
                try {
                    dv dvVar = this.cachedPipeline;
                    if (dvVar != null) {
                        dvVar.N(bArr);
                    } else {
                        ev evVarA = new ev.a().c(bArr).b(1).a();
                        evVarA.getClass();
                        this.cachedPipeline = a.d().c().a(evVarA);
                    }
                    j03 j03Var = j03.a;
                } finally {
                }
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_warm_wasm_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
        } catch (Throwable th) {
            this.logger.error("CoherenceLibrary WASM warm-up failed", th);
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
