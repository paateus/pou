package com.unity3d.services;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.CoroutineOpportunity;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import defpackage.a20;
import defpackage.bn0;
import defpackage.bo;
import defpackage.cc1;
import defpackage.d50;
import defpackage.h20;
import defpackage.i20;
import defpackage.j03;
import defpackage.lt2;
import defpackage.m20;
import defpackage.n32;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class SDKErrorHandler implements i20 {
    public static final Companion Companion = new Companion(null);
    public static final String UNITY_PACKAGE = "com.unity3d";
    public static final String UNKNOWN_FILE = "unknown";
    private final i20.b key;
    private final o20 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.SDKErrorHandler$handleException$1", f = "SDKErrorHandler.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.services.SDKErrorHandler$handleException$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ a20 $context;
        final /* synthetic */ Throwable $exception;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a20 a20Var, Throwable th, r10 r10Var) {
            super(2, r10Var);
            this.$context = a20Var;
            this.$exception = th;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return SDKErrorHandler.this.new AnonymousClass1(this.$context, this.$exception, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            String strRetrieveCoroutineName = SDKErrorHandler.this.retrieveCoroutineName(this.$context);
            ByteString byteStringRetrieveOpportunityId = SDKErrorHandler.this.retrieveOpportunityId(this.$context);
            Throwable th = this.$exception;
            String str = th instanceof NullPointerException ? "native_exception_npe" : th instanceof OutOfMemoryError ? "native_exception_oom" : th instanceof IllegalStateException ? "native_exception_ise" : th instanceof SecurityException ? "native_exception_se" : th instanceof RuntimeException ? "native_exception_re" : "native_exception";
            String strRetrieveUnityCrashValue = ExceptionExtensionsKt.retrieveUnityCrashValue(th);
            DeviceLog.error("Unity Ads SDK encountered an exception: " + strRetrieveUnityCrashValue);
            SDKErrorHandler.this.sendDiagnostic(str, strRetrieveUnityCrashValue, strRetrieveCoroutineName, ExceptionExtensionsKt.getShortenedStackTrace(this.$exception, 15), byteStringRetrieveOpportunityId);
            return j03.a;
        }
    }

    public SDKErrorHandler(h20 h20Var, SendDiagnosticEvent sendDiagnosticEvent) {
        h20Var.getClass();
        sendDiagnosticEvent.getClass();
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        o20 o20VarH = p20.h(p20.a(h20Var), new m20("SDKErrorHandler"));
        i20.b bVar = i20.Ro;
        this.scope = p20.h(o20VarH, new SDKErrorHandler$special$$inlined$CoroutineExceptionHandler$1(bVar));
        this.key = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String retrieveCoroutineName(a20 a20Var) {
        String strJ;
        m20 m20Var = (m20) a20Var.get(m20.c);
        return (m20Var == null || (strJ = m20Var.j()) == null) ? "unknown" : strJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ByteString retrieveOpportunityId(a20 a20Var) {
        CoroutineOpportunity coroutineOpportunity = (CoroutineOpportunity) a20Var.get(CoroutineOpportunity.Key);
        if (coroutineOpportunity != null) {
            return coroutineOpportunity.getValue();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendDiagnostic(String str, String str2, String str3, String str4, ByteString byteString) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        Map mapC = cc1.c();
        mapC.put("reason", str2);
        mapC.put("reason_debug", str4);
        mapC.put("coroutine_name", str3);
        if (byteString != null) {
            String string = ProtobufExtensionsKt.toUUID(byteString).toString();
            string.getClass();
            mapC.put("impressionOpportunityId", string);
        }
        j03 j03Var = j03.a;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, str, (Double) null, cc1.b(mapC), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
    }

    @Override // defpackage.a20
    public <R> R fold(R r, bn0 bn0Var) {
        return (R) i20.a.a(this, r, bn0Var);
    }

    @Override // a20.b, defpackage.a20
    public <E extends a20.b> E get(a20.c cVar) {
        return (E) i20.a.b(this, cVar);
    }

    @Override // defpackage.i20
    public void handleException(a20 a20Var, Throwable th) {
        a20Var.getClass();
        th.getClass();
        bo.d(this.scope, null, null, new AnonymousClass1(a20Var, th, null), 3, null);
    }

    @Override // defpackage.a20
    public a20 minusKey(a20.c cVar) {
        return i20.a.c(this, cVar);
    }

    @Override // defpackage.a20
    public a20 plus(a20 a20Var) {
        return i20.a.d(this, a20Var);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }

    @Override // a20.b
    public i20.b getKey() {
        return this.key;
    }
}
