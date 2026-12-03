package com.unity3d.ads.core.domain.work;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.events.UniversalRequestEventSender;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.g12;
import defpackage.i81;
import defpackage.k81;
import defpackage.l32;
import defpackage.lm0;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xz0;
import gatewayprotocol.v1.UniversalRequestOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class DiagnosticEventJob extends UniversalRequestJob implements IServiceComponent {
    private final g81 diagnosticEventRequestWorkModifier$delegate;
    private final g81 getDiagnosticRequestPolicy$delegate;
    private final g81 universalRequestEventSender$delegate;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.work.DiagnosticEventJob", f = "DiagnosticEventJob.kt", l = {28, 35, 37}, m = "doWork")
    /* renamed from: com.unity3d.ads.core.domain.work.DiagnosticEventJob$doWork$1, reason: invalid class name */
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
            return DiagnosticEventJob.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticEventJob(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        k81 k81Var = k81.c;
        final String str = ServiceProvider.NAMED_OTHER_REQ;
        this.getDiagnosticRequestPolicy$delegate = i81.b(k81Var, new lm0() { // from class: com.unity3d.ads.core.domain.work.DiagnosticEventJob$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.GetRequestPolicy, java.lang.Object] */
            @Override // defpackage.lm0
            public final GetRequestPolicy invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, g12.b(GetRequestPolicy.class));
            }
        });
        final String str2 = "";
        this.diagnosticEventRequestWorkModifier$delegate = i81.b(k81Var, new lm0() { // from class: com.unity3d.ads.core.domain.work.DiagnosticEventJob$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.work.DiagnosticEventRequestWorkModifier, java.lang.Object] */
            @Override // defpackage.lm0
            public final DiagnosticEventRequestWorkModifier invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, g12.b(DiagnosticEventRequestWorkModifier.class));
            }
        });
        final String str3 = ServiceProvider.DIAGNOSTICS_EVENT_SENDER;
        this.universalRequestEventSender$delegate = i81.b(k81Var, new lm0() { // from class: com.unity3d.ads.core.domain.work.DiagnosticEventJob$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.events.UniversalRequestEventSender, java.lang.Object] */
            @Override // defpackage.lm0
            public final UniversalRequestEventSender invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str3, g12.b(UniversalRequestEventSender.class));
            }
        });
    }

    private final DiagnosticEventRequestWorkModifier getDiagnosticEventRequestWorkModifier() {
        return (DiagnosticEventRequestWorkModifier) this.diagnosticEventRequestWorkModifier$delegate.getValue();
    }

    private final GetRequestPolicy getGetDiagnosticRequestPolicy() {
        return (GetRequestPolicy) this.getDiagnosticRequestPolicy$delegate.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cb, code lost:
    
        if (r8 != r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // com.unity3d.ads.core.domain.work.UniversalRequestJob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object doWork(r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objB;
        String str;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objDoWork = anonymousClass1.result;
        Object objF = xz0.f();
        ?? r2 = anonymousClass1.label;
        try {
            try {
            } catch (Throwable th) {
                l32.a aVar = l32.b;
                objB = l32.b(n32.a(th));
                str = r2;
            }
            if (r2 == 0) {
                n32.b(objDoWork);
                ensureApplicationContextSet();
                String strK = getWorkerParams().d().k(UniversalRequestWorkerData.KEY_UNIVERSAL_REQUEST_ID);
                if (strK == null) {
                    ListenableWorker.a aVarC = ListenableWorker.a.c();
                    aVarC.getClass();
                    return aVarC;
                }
                l32.a aVar2 = l32.b;
                UniversalRequestDataSource universalRequestDataSource = getUniversalRequestDataSource();
                anonymousClass1.L$0 = strK;
                anonymousClass1.label = 1;
                objDoWork = universalRequestDataSource.get(anonymousClass1);
                r2 = strK;
                if (objDoWork == objF) {
                    return objF;
                }
            } else if (r2 == 1) {
                String str2 = (String) anonymousClass1.L$0;
                n32.b(objDoWork);
                r2 = str2;
            } else {
                if (r2 != 2) {
                    if (r2 == 3) {
                        n32.b(objDoWork);
                        return (ListenableWorker.a) objDoWork;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(objDoWork);
                setRequestPolicy(getGetDiagnosticRequestPolicy().invoke());
                anonymousClass1.label = 3;
                objDoWork = super.doWork(anonymousClass1);
            }
            objB = l32.b(((UniversalRequestStoreOuterClass.UniversalRequestStore) objDoWork).getUniversalRequestMapOrThrow(r2));
            str = r2;
            if (l32.e(objB) != null) {
                ListenableWorker.a aVarC2 = ListenableWorker.a.c();
                aVarC2.getClass();
                return aVarC2;
            }
            UniversalRequestOuterClass.UniversalRequest from = UniversalRequestOuterClass.UniversalRequest.parseFrom((ByteString) objB);
            DiagnosticEventRequestWorkModifier diagnosticEventRequestWorkModifier = getDiagnosticEventRequestWorkModifier();
            from.getClass();
            UniversalRequestOuterClass.UniversalRequest universalRequestInvoke = diagnosticEventRequestWorkModifier.invoke(from);
            UniversalRequestDataSource universalRequestDataSource2 = getUniversalRequestDataSource();
            ByteString byteString = universalRequestInvoke.toByteString();
            byteString.getClass();
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 2;
            if (universalRequestDataSource2.set(str, byteString, anonymousClass1) != objF) {
                setRequestPolicy(getGetDiagnosticRequestPolicy().invoke());
                anonymousClass1.label = 3;
                objDoWork = super.doWork(anonymousClass1);
            }
            return objF;
        } catch (Throwable th2) {
            getLogger().trace("DiagnosticEventJob failed to process work", th2);
            ListenableWorker.a aVarB = ListenableWorker.a.b();
            aVarB.getClass();
            return aVarB;
        }
    }

    @Override // com.unity3d.ads.core.domain.work.UniversalRequestJob
    public UniversalRequestEventSender getUniversalRequestEventSender() {
        return (UniversalRequestEventSender) this.universalRequestEventSender$delegate.getValue();
    }
}
