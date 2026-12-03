package com.unity3d.ads.core.domain.events;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.ads.core.data.repository.TransactionEventRepository;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import defpackage.bn0;
import defpackage.dc1;
import defpackage.dq2;
import defpackage.fn;
import defpackage.j03;
import defpackage.lt2;
import defpackage.mg1;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.TransactionEventRequestOuterClass;
import gatewayprotocol.v1.UniversalRequestKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class TransactionEventObserver {
    private final GatewayClient gatewayClient;
    private final GetRequestPolicy getRequestPolicy;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final ByteStringDataSource iapTransactionStore;
    private final mg1 isRunning;
    private final o20 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final TransactionEventRepository transactionEventRepository;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.events.TransactionEventObserver$invoke$2", f = "TransactionEventObserver.kt", l = {46, 47, 55}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.events.TransactionEventObserver$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        long J$0;
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = TransactionEventObserver.this.new AnonymousClass2(r10Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.bn0
        public final Object invoke(TransactionEventRequestOuterClass.TransactionEventRequest transactionEventRequest, r10 r10Var) {
            return ((AnonymousClass2) create(transactionEventRequest, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x00c4, code lost:
        
            if (r0.set(r1, r17) == r8) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0099 A[Catch: UnityAdsNetworkException -> 0x00c7, PHI: r0 r2 r11
          0x0099: PHI (r0v18 java.lang.Object) = (r0v16 java.lang.Object), (r0v30 java.lang.Object) binds: [B:28:0x0096, B:16:0x002d] A[DONT_GENERATE, DONT_INLINE]
          0x0099: PHI (r2v7 gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest) = 
          (r2v6 gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest)
          (r2v9 gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest)
         binds: [B:28:0x0096, B:16:0x002d] A[DONT_GENERATE, DONT_INLINE]
          0x0099: PHI (r11v4 long) = (r11v2 long), (r11v7 long) binds: [B:28:0x0096, B:16:0x002d] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {UnityAdsNetworkException -> 0x00c7, blocks: (B:30:0x0099, B:32:0x00a1, B:27:0x0074), top: B:54:0x0074 }] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00a1 A[Catch: UnityAdsNetworkException -> 0x00c7, TRY_LEAVE, TryCatch #3 {UnityAdsNetworkException -> 0x00c7, blocks: (B:30:0x0099, B:32:0x00a1, B:27:0x0074), top: B:54:0x0074 }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0117  */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v16, types: [long] */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v2, types: [long] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v8 */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String message;
            Object objInvoke;
            long j;
            UniversalRequestOuterClass.UniversalRequest universalRequest;
            Object objRequest$default;
            Object objF = xz0.f();
            int i = this.label;
            ?? r1 = 2;
            try {
                if (i == 0) {
                    n32.b(obj);
                    TransactionEventRequestOuterClass.TransactionEventRequest transactionEventRequest = (TransactionEventRequestOuterClass.TransactionEventRequest) this.L$0;
                    long jB = yv2.a.b();
                    try {
                        UniversalRequestKt universalRequestKt = UniversalRequestKt.INSTANCE;
                        UniversalRequestKt.PayloadKt.Dsl.Companion companion = UniversalRequestKt.PayloadKt.Dsl.Companion;
                        UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
                        builderNewBuilder.getClass();
                        UniversalRequestKt.PayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
                        dsl_create.setTransactionEventRequest(transactionEventRequest);
                        UniversalRequestOuterClass.UniversalRequest.Payload payload_build = dsl_create._build();
                        GetUniversalRequestForPayLoad getUniversalRequestForPayLoad = TransactionEventObserver.this.getUniversalRequestForPayLoad;
                        this.J$0 = jB;
                        this.label = 1;
                        objInvoke = getUniversalRequestForPayLoad.invoke(payload_build, this);
                        if (objInvoke != objF) {
                            j = jB;
                            universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                            GatewayClient gatewayClient = TransactionEventObserver.this.gatewayClient;
                            RequestPolicy requestPolicyInvoke = TransactionEventObserver.this.getRequestPolicy.invoke();
                            OperationType operationType = OperationType.TRANSACTION_EVENT;
                            this.L$0 = universalRequest;
                            this.J$0 = j;
                            this.label = 2;
                            objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, this, 1, null);
                            if (objRequest$default == objF) {
                            }
                        }
                        return objF;
                    } catch (UnityAdsNetworkException e) {
                        e = e;
                        r1 = jB;
                        SendDiagnosticEvent sendDiagnosticEvent = TransactionEventObserver.this.sendDiagnosticEvent;
                        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_TRANSACTION_FAILURE_TIME;
                        Double dB = fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(r1)));
                        lo1 lo1VarA = xx2.a("reason", e.getClass().getSimpleName());
                        message = e.getMessage();
                        if (message == null) {
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, dB, dc1.l(lo1VarA, xx2.a("reason_debug", message)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                        return j03.a;
                    }
                }
                if (i == 1) {
                    long j2 = this.J$0;
                    try {
                        n32.b(obj);
                        objInvoke = obj;
                        j = j2;
                    } catch (UnityAdsNetworkException e2) {
                        e = e2;
                        r1 = j2;
                        SendDiagnosticEvent sendDiagnosticEvent2 = TransactionEventObserver.this.sendDiagnosticEvent;
                        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType2 = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_TRANSACTION_FAILURE_TIME;
                        Double dB2 = fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(r1)));
                        lo1 lo1VarA2 = xx2.a("reason", e.getClass().getSimpleName());
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, diagnosticEventType2, dB2, dc1.l(lo1VarA2, xx2.a("reason_debug", message)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                        return j03.a;
                    }
                    try {
                        universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                        GatewayClient gatewayClient2 = TransactionEventObserver.this.gatewayClient;
                        RequestPolicy requestPolicyInvoke2 = TransactionEventObserver.this.getRequestPolicy.invoke();
                        OperationType operationType2 = OperationType.TRANSACTION_EVENT;
                        this.L$0 = universalRequest;
                        this.J$0 = j;
                        this.label = 2;
                        objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient2, null, universalRequest, requestPolicyInvoke2, operationType2, this, 1, null);
                        if (objRequest$default == objF) {
                            if (((UniversalResponseOuterClass.UniversalResponse) objRequest$default).getError() != null) {
                            }
                            r1 = j;
                            SendDiagnosticEvent.DefaultImpls.invoke$default(TransactionEventObserver.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_TRANSACTION_SUCCESS_TIME, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(r1))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                        }
                        return objF;
                    } catch (UnityAdsNetworkException e3) {
                        e = e3;
                        r1 = j;
                        SendDiagnosticEvent sendDiagnosticEvent22 = TransactionEventObserver.this.sendDiagnosticEvent;
                        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType22 = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_TRANSACTION_FAILURE_TIME;
                        Double dB22 = fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(r1)));
                        lo1 lo1VarA22 = xx2.a("reason", e.getClass().getSimpleName());
                        message = e.getMessage();
                        if (message == null) {
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent22, diagnosticEventType22, dB22, dc1.l(lo1VarA22, xx2.a("reason_debug", message)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                        return j03.a;
                    }
                }
                if (i == 2) {
                    long j3 = this.J$0;
                    UniversalRequestOuterClass.UniversalRequest universalRequest2 = (UniversalRequestOuterClass.UniversalRequest) this.L$0;
                    n32.b(obj);
                    j = j3;
                    universalRequest = universalRequest2;
                    objRequest$default = obj;
                    if (((UniversalResponseOuterClass.UniversalResponse) objRequest$default).getError() != null) {
                        ByteStringDataSource byteStringDataSource = TransactionEventObserver.this.iapTransactionStore;
                        ByteString byteString = universalRequest.getSharedData().getTimestamps().getTimestamp().toByteString();
                        byteString.getClass();
                        this.L$0 = null;
                        this.J$0 = j;
                        this.label = 3;
                    }
                    r1 = j;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(TransactionEventObserver.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_TRANSACTION_SUCCESS_TIME, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(r1))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                } else {
                    if (i != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    long j4 = this.J$0;
                    n32.b(obj);
                    r1 = j4;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(TransactionEventObserver.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_TRANSACTION_SUCCESS_TIME, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(r1))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                }
            } catch (UnityAdsNetworkException e4) {
                e = e4;
            }
            return j03.a;
        }
    }

    public TransactionEventObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, o20 o20Var, TransactionEventRepository transactionEventRepository, GatewayClient gatewayClient, GetRequestPolicy getRequestPolicy, ByteStringDataSource byteStringDataSource, SendDiagnosticEvent sendDiagnosticEvent) {
        getUniversalRequestForPayLoad.getClass();
        o20Var.getClass();
        transactionEventRepository.getClass();
        gatewayClient.getClass();
        getRequestPolicy.getClass();
        byteStringDataSource.getClass();
        sendDiagnosticEvent.getClass();
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.scope = o20Var;
        this.transactionEventRepository = transactionEventRepository;
        this.gatewayClient = gatewayClient;
        this.getRequestPolicy = getRequestPolicy;
        this.iapTransactionStore = byteStringDataSource;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.isRunning = dq2.a(Boolean.FALSE);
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
        rh0.x(rh0.C(this.transactionEventRepository.getTransactionEvents(), new AnonymousClass2(null)), this.scope);
    }
}
