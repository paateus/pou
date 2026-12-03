package com.unity3d.ads.core.domain.om;

import android.webkit.WebView;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OMResult;
import com.unity3d.ads.core.data.model.OmidOptions;
import com.unity3d.ads.core.data.repository.OpenMeasurementRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import defpackage.cc1;
import defpackage.j03;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xz0;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidOmStartSession extends AndroidOmInteraction {
    private final OpenMeasurementRepository openMeasurementRepository;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.om.AndroidOmStartSession", f = "AndroidOmStartSession.kt", l = {18}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.om.AndroidOmStartSession$invoke$1, reason: invalid class name */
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
            return AndroidOmStartSession.this.invoke(null, null, this);
        }
    }

    public AndroidOmStartSession(OpenMeasurementRepository openMeasurementRepository, SendDiagnosticEvent sendDiagnosticEvent) {
        openMeasurementRepository.getClass();
        sendDiagnosticEvent.getClass();
        this.openMeasurementRepository = openMeasurementRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.unity3d.ads.core.domain.om.OmInteraction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(AdObject adObject, JSONObject jSONObject, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        AdObject adObject2;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objStartSession = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(objStartSession);
            OpenMeasurementRepository openMeasurementRepository = this.openMeasurementRepository;
            ByteString opportunityId = adObject.getOpportunityId();
            WebView webview = getWebview(adObject);
            OmidOptions oMidOptions = getOMidOptions(jSONObject);
            anonymousClass1.L$0 = adObject;
            anonymousClass1.label = 1;
            objStartSession = openMeasurementRepository.startSession(opportunityId, webview, oMidOptions, anonymousClass1);
            if (objStartSession == objF) {
                return objF;
            }
            adObject2 = adObject;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AdObject adObject3 = (AdObject) anonymousClass1.L$0;
            n32.b(objStartSession);
            adObject2 = adObject3;
        }
        OMResult oMResult = (OMResult) objStartSession;
        if (oMResult instanceof OMResult.Success) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "om_session_start_success", (Double) null, (Map) null, (Map) null, adObject2, (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
        } else {
            if (!(oMResult instanceof OMResult.Failure)) {
                iq3.a();
                return null;
            }
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            Map mapC = cc1.c();
            OMResult.Failure failure = (OMResult.Failure) oMResult;
            mapC.put("reason", failure.getReason());
            if (failure.getReasonDebug() != null) {
                mapC.put("reason_debug", failure.getReasonDebug());
            }
            j03 j03Var = j03.a;
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "om_session_start_failure", (Double) null, cc1.b(mapC), (Map) null, adObject2, (Integer) null, (ByteString) null, (MediationInfo) null, 234, (Object) null);
        }
        return j03.a;
    }
}
