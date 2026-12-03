package com.unity3d.ads.core.domain.events;

import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.OperativeEventRepository;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.work.BackgroundWorker;
import com.unity3d.ads.core.domain.work.OperativeEventJob;
import com.unity3d.ads.core.domain.work.UniversalRequestWorkerData;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import defpackage.bn0;
import defpackage.dq2;
import defpackage.fn;
import defpackage.h20;
import defpackage.i20;
import defpackage.j03;
import defpackage.lt2;
import defpackage.mg1;
import defpackage.n32;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.xz0;
import defpackage.zn;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import gatewayprotocol.v1.UniversalRequestKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class OperativeEventObserver {
    private final BackgroundWorker backgroundWorker;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final mg1 isRunning;
    private final OperativeEventRepository operativeEventRepository;
    private final GetRequestPolicy operativeRequestPolicy;
    private final o20 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final UniversalRequestDataSource universalRequestDataSource;
    private final UniversalRequestEventSender universalRequestEventSender;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.events.OperativeEventObserver$invoke$2", f = "OperativeEventObserver.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.events.OperativeEventObserver$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        int label;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @r40(c = "com.unity3d.ads.core.domain.events.OperativeEventObserver$invoke$2$2", f = "OperativeEventObserver.kt", l = {47, 51, 59}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.core.domain.events.OperativeEventObserver$invoke$2$2, reason: invalid class name and collision with other inner class name */
        public static final class C00142 extends lt2 implements bn0 {
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ OperativeEventObserver this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00142(OperativeEventObserver operativeEventObserver, r10 r10Var) {
                super(2, r10Var);
                this.this$0 = operativeEventObserver;
            }

            @Override // defpackage.ok
            public final r10 create(Object obj, r10 r10Var) {
                C00142 c00142 = new C00142(this.this$0, r10Var);
                c00142.L$0 = obj;
                return c00142;
            }

            @Override // defpackage.bn0
            public final Object invoke(OperativeEventRequestOuterClass.OperativeEventRequest operativeEventRequest, r10 r10Var) {
                return ((C00142) create(operativeEventRequest, r10Var)).invokeSuspend(j03.a);
            }

            /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(1:(1:(1:(3:7|28|29)(2:8|9))(6:10|33|11|22|28|29))(1:13))(3:14|(0)|27)|17|31|18|(4:21|22|28|29)|27|(1:(0))) */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x00d6, code lost:
            
                r5 = r2;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x00f1, code lost:
            
                if (r2.invoke(r5, r6, r18) == r1) goto L27;
             */
            @Override // defpackage.ok
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objInvoke;
                UniversalRequestOuterClass.UniversalRequest universalRequest;
                String str;
                Object objF = xz0.f();
                int i = this.label;
                if (i == 0) {
                    n32.b(obj);
                    OperativeEventRequestOuterClass.OperativeEventRequest operativeEventRequest = (OperativeEventRequestOuterClass.OperativeEventRequest) this.L$0;
                    UniversalRequestKt universalRequestKt = UniversalRequestKt.INSTANCE;
                    UniversalRequestKt.PayloadKt.Dsl.Companion companion = UniversalRequestKt.PayloadKt.Dsl.Companion;
                    UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
                    builderNewBuilder.getClass();
                    UniversalRequestKt.PayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
                    dsl_create.setOperativeEvent(operativeEventRequest);
                    UniversalRequestOuterClass.UniversalRequest.Payload payload_build = dsl_create._build();
                    GetUniversalRequestForPayLoad getUniversalRequestForPayLoad = this.this$0.getUniversalRequestForPayLoad;
                    this.label = 1;
                    objInvoke = getUniversalRequestForPayLoad.invoke(payload_build, this);
                    if (objInvoke != objF) {
                    }
                    return objF;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            n32.b(obj);
                            return j03.a;
                        }
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = (String) this.L$1;
                    universalRequest = (UniversalRequestOuterClass.UniversalRequest) this.L$0;
                    try {
                        n32.b(obj);
                        SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SAVED_OPERATIVE_EVENT_SENT, (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
                        UniversalRequestWorkerData universalRequestWorkerData = new UniversalRequestWorkerData(str);
                        BackgroundWorker backgroundWorker = this.this$0.backgroundWorker;
                        xm1 xm1VarB = new a(OperativeEventJob.class).f(universalRequestWorkerData.invoke()).a(BackgroundWorker.TAG).b();
                        xm1VarB.getClass();
                        backgroundWorker.getWorkManager().b(xm1VarB);
                    } catch (Throwable unused) {
                        UniversalRequestEventSender universalRequestEventSender = this.this$0.universalRequestEventSender;
                        RequestPolicy requestPolicyInvoke = this.this$0.operativeRequestPolicy.invoke();
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 3;
                    }
                    return j03.a;
                }
                n32.b(obj);
                objInvoke = obj;
                UniversalRequestOuterClass.UniversalRequest universalRequest2 = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                String string = UUID.randomUUID().toString();
                string.getClass();
                UniversalRequestDataSource universalRequestDataSource = this.this$0.universalRequestDataSource;
                byte[] byteArray = universalRequest2.toByteArray();
                byteArray.getClass();
                ByteString byteString = ByteStringsKt.toByteString(byteArray);
                this.L$0 = universalRequest2;
                this.L$1 = string;
                this.label = 2;
                if (universalRequestDataSource.set(string, byteString, this) != objF) {
                    universalRequest = universalRequest2;
                    str = string;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SAVED_OPERATIVE_EVENT_SENT, (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
                    UniversalRequestWorkerData universalRequestWorkerData2 = new UniversalRequestWorkerData(str);
                    BackgroundWorker backgroundWorker2 = this.this$0.backgroundWorker;
                    xm1 xm1VarB2 = new a(OperativeEventJob.class).f(universalRequestWorkerData2.invoke()).a(BackgroundWorker.TAG).b();
                    xm1VarB2.getClass();
                    backgroundWorker2.getWorkManager().b(xm1VarB2);
                    return j03.a;
                }
                return objF;
            }
        }

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return OperativeEventObserver.this.new AnonymousClass2(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object value;
            Boolean bool;
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            mg1 mg1Var = OperativeEventObserver.this.isRunning;
            do {
                value = mg1Var.getValue();
                bool = (Boolean) value;
                bool.getClass();
            } while (!mg1Var.a(value, fn.a(true)));
            if (bool.booleanValue()) {
                return j03.a;
            }
            rh0.x(rh0.C(OperativeEventObserver.this.operativeEventRepository.getOperativeEvents(), new C00142(OperativeEventObserver.this, null)), OperativeEventObserver.this.scope);
            return j03.a;
        }
    }

    public OperativeEventObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, h20 h20Var, OperativeEventRepository operativeEventRepository, UniversalRequestDataSource universalRequestDataSource, BackgroundWorker backgroundWorker, UniversalRequestEventSender universalRequestEventSender, GetRequestPolicy getRequestPolicy, SendDiagnosticEvent sendDiagnosticEvent) {
        getUniversalRequestForPayLoad.getClass();
        h20Var.getClass();
        operativeEventRepository.getClass();
        universalRequestDataSource.getClass();
        backgroundWorker.getClass();
        universalRequestEventSender.getClass();
        getRequestPolicy.getClass();
        sendDiagnosticEvent.getClass();
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.operativeEventRepository = operativeEventRepository;
        this.universalRequestDataSource = universalRequestDataSource;
        this.backgroundWorker = backgroundWorker;
        this.universalRequestEventSender = universalRequestEventSender;
        this.operativeRequestPolicy = getRequestPolicy;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.isRunning = dq2.a(Boolean.FALSE);
        this.scope = p20.a(h20Var.plus(new OperativeEventObserver$special$$inlined$CoroutineExceptionHandler$1(i20.Ro)));
    }

    public final Object invoke(r10 r10Var) {
        Object objG = zn.g(this.scope.getCoroutineContext(), new AnonymousClass2(null), r10Var);
        return objG == xz0.f() ? objG : j03.a;
    }
}
