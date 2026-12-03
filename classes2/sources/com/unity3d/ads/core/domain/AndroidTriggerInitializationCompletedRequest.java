package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import defpackage.dc1;
import defpackage.fn;
import defpackage.j03;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidTriggerInitializationCompletedRequest implements TriggerInitializationCompletedRequest {
    private final GatewayClient gatewayClient;
    private final GetInitializationCompletedRequest getInitializationCompletedRequest;
    private final GetRequestPolicy getRequestPolicy;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidTriggerInitializationCompletedRequest", f = "AndroidTriggerInitializationCompletedRequest.kt", l = {30, 32}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.AndroidTriggerInitializationCompletedRequest$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidTriggerInitializationCompletedRequest.this.invoke(this);
        }
    }

    public AndroidTriggerInitializationCompletedRequest(GetInitializationCompletedRequest getInitializationCompletedRequest, GetRequestPolicy getRequestPolicy, GatewayClient gatewayClient, SendDiagnosticEvent sendDiagnosticEvent) {
        getInitializationCompletedRequest.getClass();
        getRequestPolicy.getClass();
        gatewayClient.getClass();
        sendDiagnosticEvent.getClass();
        this.getInitializationCompletedRequest = getInitializationCompletedRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.gatewayClient = gatewayClient;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(1:8)(1:6)|7|9|(1:52)|(5:(1:(1:(6:13|50|14|35|36|(2:38|39)(2:40|41))(2:18|19))(2:20|21))(4:25|26|(0)|33)|53|31|(4:34|35|36|(0)(0))|33)|48|29|30|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x011d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x011e, code lost:
    
        r16 = r5 == true ? 1 : 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab A[Catch: Exception -> 0x003b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x003b, blocks: (B:14:0x0037, B:35:0x00a1, B:38:0x00ab), top: B:50:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f3  */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // com.unity3d.ads.core.domain.TriggerInitializationCompletedRequest
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ?? r5;
        long j;
        long j2;
        UniversalRequestOuterClass.UniversalRequest universalRequest;
        RequestPolicy requestPolicyInvoke;
        GatewayClient gatewayClient;
        OperationType operationType;
        boolean zHasError;
        int i;
        if (!(r10Var instanceof AnonymousClass1) || (r5 = (i = (anonymousClass1 = (AnonymousClass1) r10Var).label) & Integer.MIN_VALUE) == 0) {
            anonymousClass1 = new AnonymousClass1(r10Var);
        } else {
            anonymousClass1.label = i - Integer.MIN_VALUE;
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object objInvoke = anonymousClass12.result;
        Object objF = xz0.f();
        int i2 = anonymousClass12.label;
        try {
        } catch (Exception e) {
            e = e;
            j = r5;
        }
        try {
            if (i2 == 0) {
                n32.b(objInvoke);
                long jB = yv2.a.b();
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_COMPLETED_EVENT_REQUEST_STARTED, (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
                GetInitializationCompletedRequest getInitializationCompletedRequest = this.getInitializationCompletedRequest;
                anonymousClass12.J$0 = jB;
                anonymousClass12.label = 1;
                objInvoke = getInitializationCompletedRequest.invoke(anonymousClass12);
                r5 = jB;
                if (objInvoke != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = anonymousClass12.J$0;
                try {
                    n32.b(objInvoke);
                    UniversalResponseOuterClass.UniversalResponse universalResponse = (UniversalResponseOuterClass.UniversalResponse) objInvoke;
                    zHasError = universalResponse.hasError();
                    SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
                    if (zHasError) {
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_COMPLETED_EVENT_REQUEST_SUCCESS_TIME, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                        return j03.a;
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_COMPLETED_EVENT_REQUEST_FAILURE_TIME, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j))), dc1.l(xx2.a("operation", OperationType.INITIALIZATION_COMPLETED.toString()), xx2.a("reason", "gateway"), xx2.a("reason_debug", universalResponse.getError().getErrorText())), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                    return j03.a;
                } catch (Exception e2) {
                    e = e2;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_COMPLETED_EVENT_REQUEST_FAILURE_TIME, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j))), dc1.l(xx2.a("operation", OperationType.INITIALIZATION_COMPLETED.toString()), xx2.a("reason", "uncaught_exception"), xx2.a("reason_debug", ExceptionExtensionsKt.getShortenedStackTrace$default(e, 0, 1, null))), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                    return j03.a;
                }
            }
            long j3 = anonymousClass12.J$0;
            n32.b(objInvoke);
            r5 = j3;
            objInvoke = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, anonymousClass12, 1, null);
            if (objInvoke != objF) {
                j = j2;
                UniversalResponseOuterClass.UniversalResponse universalResponse2 = (UniversalResponseOuterClass.UniversalResponse) objInvoke;
                zHasError = universalResponse2.hasError();
                SendDiagnosticEvent sendDiagnosticEvent2 = this.sendDiagnosticEvent;
                if (zHasError) {
                }
            }
            return objF;
        } catch (Exception e3) {
            e = e3;
            j = j2;
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_COMPLETED_EVENT_REQUEST_FAILURE_TIME, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j))), dc1.l(xx2.a("operation", OperationType.INITIALIZATION_COMPLETED.toString()), xx2.a("reason", "uncaught_exception"), xx2.a("reason_debug", ExceptionExtensionsKt.getShortenedStackTrace$default(e, 0, 1, null))), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
            return j03.a;
        }
        universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
        requestPolicyInvoke = this.getRequestPolicy.invoke();
        gatewayClient = this.gatewayClient;
        operationType = OperationType.INITIALIZATION_COMPLETED;
        anonymousClass12.J$0 = r5 == true ? 1L : 0L;
        anonymousClass12.label = 2;
        j2 = r5 == true ? 1 : 0;
    }
}
