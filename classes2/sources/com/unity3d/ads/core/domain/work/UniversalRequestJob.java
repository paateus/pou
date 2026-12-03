package com.unity3d.ads.core.domain.work;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.domain.events.UniversalRequestEventSender;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.properties.ClientProperties;
import defpackage.g12;
import defpackage.i81;
import defpackage.j03;
import defpackage.k81;
import defpackage.l32;
import defpackage.lm0;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.vz0;
import defpackage.xz0;
import gatewayprotocol.v1.UniversalRequestOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class UniversalRequestJob extends CoroutineWorker implements IServiceComponent {
    private final g81 logger$delegate;
    public RequestPolicy requestPolicy;
    private final g81 universalRequestDataSource$delegate;
    private final g81 universalRequestEventSender$delegate;
    private final WorkerParameters workerParams;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.work.UniversalRequestJob", f = "UniversalRequestJob.kt", l = {36, 43, 46}, m = "doWork$suspendImpl")
    /* renamed from: com.unity3d.ads.core.domain.work.UniversalRequestJob$doWork$1, reason: invalid class name */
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
            return UniversalRequestJob.doWork$suspendImpl(UniversalRequestJob.this, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UniversalRequestJob(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.workerParams = workerParameters;
        k81 k81Var = k81.c;
        final String str = "universal";
        this.universalRequestEventSender$delegate = i81.b(k81Var, new lm0() { // from class: com.unity3d.ads.core.domain.work.UniversalRequestJob$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.events.UniversalRequestEventSender, java.lang.Object] */
            @Override // defpackage.lm0
            public final UniversalRequestEventSender invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, g12.b(UniversalRequestEventSender.class));
            }
        });
        final String str2 = "";
        this.universalRequestDataSource$delegate = i81.b(k81Var, new lm0() { // from class: com.unity3d.ads.core.domain.work.UniversalRequestJob$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.data.datasource.UniversalRequestDataSource, java.lang.Object] */
            @Override // defpackage.lm0
            public final UniversalRequestDataSource invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, g12.b(UniversalRequestDataSource.class));
            }
        });
        this.logger$delegate = i81.b(k81Var, new lm0() { // from class: com.unity3d.ads.core.domain.work.UniversalRequestJob$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.log.Logger, java.lang.Object] */
            @Override // defpackage.lm0
            public final Logger invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, g12.b(Logger.class));
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ed, code lost:
    
        if (r10.remove(r9, r0) == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v21, types: [com.unity3d.ads.datastore.UniversalRequestStoreOuterClass$UniversalRequestStore] */
    /* JADX WARN: Type inference failed for: r10v7, types: [com.unity3d.ads.core.data.datasource.UniversalRequestDataSource] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object doWork$suspendImpl(UniversalRequestJob universalRequestJob, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objB;
        ?? r9;
        UniversalRequestJob universalRequestJob2;
        ?? K;
        UniversalRequestJob universalRequestJob3;
        ?? r92;
        UniversalRequestJob universalRequestJob4;
        UniversalRequestJob universalRequestJob5;
        Object objB2;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = universalRequestJob.new AnonymousClass1(r10Var);
            }
        }
        Object obj = anonymousClass1.result;
        Object objF = xz0.f();
        ?? r2 = anonymousClass1.label;
        try {
        } catch (Throwable th) {
            l32.a aVar = l32.b;
            objB = l32.b(n32.a(th));
            universalRequestJob2 = r2;
            r9 = universalRequestJob;
        }
        if (r2 == 0) {
            n32.b(obj);
            K = universalRequestJob.workerParams.d().k(UniversalRequestWorkerData.KEY_UNIVERSAL_REQUEST_ID);
            if (K == null) {
                ListenableWorker.a aVarC = ListenableWorker.a.c();
                aVarC.getClass();
                return aVarC;
            }
            try {
                l32.a aVar2 = l32.b;
                UniversalRequestDataSource universalRequestDataSource = universalRequestJob.getUniversalRequestDataSource();
                anonymousClass1.L$0 = universalRequestJob;
                anonymousClass1.L$1 = K;
                anonymousClass1.label = 1;
                Object obj2 = universalRequestDataSource.get(anonymousClass1);
                if (obj2 != objF) {
                    universalRequestJob3 = universalRequestJob;
                    r92 = K;
                    obj = obj2;
                }
            } catch (Throwable th2) {
                th = th2;
                l32.a aVar3 = l32.b;
                Object objB3 = l32.b(n32.a(th));
                universalRequestJob4 = universalRequestJob;
                universalRequestJob5 = K;
                objB2 = objB3;
                if (l32.e(objB2) != null) {
                }
            }
            return objF;
        }
        if (r2 == 1) {
            r92 = (String) anonymousClass1.L$1;
            universalRequestJob3 = (UniversalRequestJob) anonymousClass1.L$0;
            try {
                n32.b(obj);
                universalRequestJob3 = universalRequestJob3;
                r92 = r92;
            } catch (Throwable th3) {
                K = r92;
                universalRequestJob = universalRequestJob3;
                th = th3;
                l32.a aVar32 = l32.b;
                Object objB32 = l32.b(n32.a(th));
                universalRequestJob4 = universalRequestJob;
                universalRequestJob5 = K;
                objB2 = objB32;
                if (l32.e(objB2) != null) {
                }
            }
        } else {
            if (r2 != 2) {
                if (r2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                ListenableWorker.a aVarC2 = ListenableWorker.a.c();
                aVarC2.getClass();
                return aVarC2;
            }
            ?? r93 = (String) anonymousClass1.L$1;
            UniversalRequestJob universalRequestJob6 = (UniversalRequestJob) anonymousClass1.L$0;
            n32.b(obj);
            r2 = universalRequestJob6;
            universalRequestJob = r93;
            objB = l32.b(j03.a);
            universalRequestJob2 = r2;
            r9 = universalRequestJob;
            if (l32.h(objB)) {
                ListenableWorker.a aVarB = ListenableWorker.a.b();
                aVarB.getClass();
                return aVarB;
            }
            ?? universalRequestDataSource2 = universalRequestJob2.getUniversalRequestDataSource();
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 3;
        }
        objB2 = l32.b(((UniversalRequestStoreOuterClass.UniversalRequestStore) obj).getUniversalRequestMapOrThrow(r92));
        universalRequestJob4 = universalRequestJob3;
        universalRequestJob5 = r92;
        if (l32.e(objB2) != null) {
            ListenableWorker.a aVarC3 = ListenableWorker.a.c();
            aVarC3.getClass();
            return aVarC3;
        }
        UniversalRequestOuterClass.UniversalRequest from = UniversalRequestOuterClass.UniversalRequest.parseFrom((ByteString) objB2);
        UniversalRequestEventSender universalRequestEventSender = universalRequestJob4.getUniversalRequestEventSender();
        from.getClass();
        RequestPolicy requestPolicy = universalRequestJob4.getRequestPolicy();
        anonymousClass1.L$0 = universalRequestJob4;
        anonymousClass1.L$1 = universalRequestJob5;
        anonymousClass1.label = 2;
        r2 = universalRequestJob4;
        universalRequestJob = universalRequestJob5;
        if (universalRequestEventSender.invoke(from, requestPolicy, anonymousClass1) == objF) {
            return objF;
        }
        objB = l32.b(j03.a);
        universalRequestJob2 = r2;
        r9 = universalRequestJob;
        if (l32.h(objB)) {
        }
    }

    public Object doWork(r10 r10Var) {
        return doWork$suspendImpl(this, r10Var);
    }

    public final void ensureApplicationContextSet() {
        if (ClientProperties.getApplicationContext() == null) {
            ClientProperties.setApplicationContext(getApplicationContext());
        }
    }

    public final Logger getLogger() {
        return (Logger) this.logger$delegate.getValue();
    }

    public final RequestPolicy getRequestPolicy() {
        RequestPolicy requestPolicy = this.requestPolicy;
        if (requestPolicy != null) {
            return requestPolicy;
        }
        vz0.l("requestPolicy");
        return null;
    }

    @Override // com.unity3d.services.core.di.IServiceComponent
    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }

    public final UniversalRequestDataSource getUniversalRequestDataSource() {
        return (UniversalRequestDataSource) this.universalRequestDataSource$delegate.getValue();
    }

    public UniversalRequestEventSender getUniversalRequestEventSender() {
        return (UniversalRequestEventSender) this.universalRequestEventSender$delegate.getValue();
    }

    public final WorkerParameters getWorkerParams() {
        return this.workerParams;
    }

    public final void setRequestPolicy(RequestPolicy requestPolicy) {
        requestPolicy.getClass();
        this.requestPolicy = requestPolicy;
    }
}
