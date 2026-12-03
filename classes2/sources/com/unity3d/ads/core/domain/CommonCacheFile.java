package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cc1;
import defpackage.cn0;
import defpackage.dc1;
import defpackage.fn;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CommonCacheFile implements CacheFile {
    private final CacheRepository cacheRepository;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.CommonCacheFile", f = "CommonCacheFile.kt", l = {33}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.CommonCacheFile$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        long J$0;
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
            return CommonCacheFile.this.invoke(null, null, null, 0, 0, null, this);
        }
    }

    public CommonCacheFile(CacheRepository cacheRepository, SendDiagnosticEvent sendDiagnosticEvent) {
        cacheRepository.getClass();
        sendDiagnosticEvent.getClass();
        this.cacheRepository = cacheRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.unity3d.ads.core.domain.CacheFile
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(String str, AdObject adObject, JSONArray jSONArray, int i, int i2, cn0 cn0Var, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        AdObject adObject2;
        long j;
        String message;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object obj = anonymousClass12.result;
        Object objF = xz0.f();
        int i4 = anonymousClass12.label;
        if (i4 == 0) {
            n32.b(obj);
            long jB = yv2.a.b();
            CacheRepository cacheRepository = this.cacheRepository;
            anonymousClass12.L$0 = adObject;
            anonymousClass12.J$0 = jB;
            anonymousClass12.label = 1;
            Object file = cacheRepository.getFile(str, jSONArray, i, i2, cn0Var, anonymousClass12);
            if (file == objF) {
                return objF;
            }
            adObject2 = adObject;
            obj = file;
            j = jB;
        } else {
            if (i4 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = anonymousClass12.J$0;
            AdObject adObject3 = (AdObject) anonymousClass12.L$0;
            n32.b(obj);
            adObject2 = adObject3;
        }
        CacheResult cacheResult = (CacheResult) obj;
        if (cacheResult instanceof CacheResult.Success) {
            CacheResult.Success success = (CacheResult.Success) cacheResult;
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_CACHE_SUCCESS_TIME, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j))), dc1.l(xx2.a("cache_source", success.getSource().toString()), xx2.a("protocol", success.getCachedFile().getProtocol())), cc1.f(xx2.a("size_kb", fn.c((int) (success.getCachedFile().getContentLength() / 1024)))), adObject2, (Integer) null, (ByteString) null, (MediationInfo) null, Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE, (Object) null);
            return cacheResult;
        }
        if (!(cacheResult instanceof CacheResult.Failure)) {
            iq3.a();
            return null;
        }
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_CACHE_FAILURE_TIME;
        Double dB = fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(j)));
        CacheResult.Failure failure = (CacheResult.Failure) cacheResult;
        lo1 lo1VarA = xx2.a("cache_source", failure.getSource().toString());
        lo1 lo1VarA2 = xx2.a("reason", failure.getError().toString());
        Throwable reason = failure.getReason();
        if (reason == null || (message = reason.getMessage()) == null) {
            message = "";
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, dB, dc1.l(lo1VarA, lo1VarA2, xx2.a("reason_debug", message)), (Map) null, adObject2, (Integer) null, (ByteString) null, (MediationInfo) null, 232, (Object) null);
        return cacheResult;
    }
}
