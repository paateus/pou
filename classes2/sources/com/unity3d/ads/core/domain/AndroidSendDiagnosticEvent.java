package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import defpackage.dc1;
import defpackage.es2;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidSendDiagnosticEvent implements SendDiagnosticEvent {
    private final DiagnosticEventRepository diagnosticEventRepository;
    private final GetDiagnosticEventRequest getDiagnosticEventRequest;
    private final LifecycleDataSource lifecycleDataSource;
    private final MediationRepository mediationRepository;

    public AndroidSendDiagnosticEvent(DiagnosticEventRepository diagnosticEventRepository, GetDiagnosticEventRequest getDiagnosticEventRequest, LifecycleDataSource lifecycleDataSource, MediationRepository mediationRepository) {
        diagnosticEventRepository.getClass();
        getDiagnosticEventRequest.getClass();
        lifecycleDataSource.getClass();
        mediationRepository.getClass();
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.getDiagnosticEventRequest = getDiagnosticEventRequest;
        this.lifecycleDataSource = lifecycleDataSource;
        this.mediationRepository = mediationRepository;
    }

    private final void sendEvent(DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType, String str, Double d, Map<String, String> map, Map<String, Integer> map2, AdObject adObject, Integer num, ByteString byteString, MediationInfo mediationInfo) {
        Map<String, String> linkedHashMap;
        String name;
        String version;
        String adapterVersion;
        UnityAdsLoadOptions loadOptions;
        LoadConfigurationInternal loadConfigurationInternal;
        Boolean boolValueOf = adObject != null ? Boolean.valueOf(adObject.isHeaderBidding()) : null;
        ByteString opportunityId = adObject != null ? adObject.getOpportunityId() : null;
        String placementId = adObject != null ? adObject.getPlacementId() : null;
        DiagnosticEventRequestOuterClass.DiagnosticAdType adType = adObject != null ? adObject.getAdType() : null;
        if (map == null || (linkedHashMap = dc1.x(map)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        Map<String, String> map3 = linkedHashMap;
        if (adObject != null && adObject.isOfferwallAd()) {
            map3.put("offerwall", "true");
        }
        if ((adObject != null ? adObject.getWebViewLessLoadingRequiredData() : null) != null) {
            map3.put("webviewless", "true");
        }
        map3.put("app_active", String.valueOf(this.lifecycleDataSource.appIsForeground()));
        MediationInfo mediationInfo2 = mediationInfo == null ? (adObject == null || (loadOptions = adObject.getLoadOptions()) == null || (loadConfigurationInternal = loadOptions.loadConfiguration) == null) ? null : loadConfigurationInternal.getMediationInfo() : mediationInfo;
        if (mediationInfo2 == null || (name = mediationInfo2.getName()) == null) {
            name = this.mediationRepository.getName();
        }
        if (name != null) {
            if (es2.f0(name)) {
                name = null;
            }
            if (name != null) {
                map3.put("mediation_provider", name);
            }
        }
        if (mediationInfo2 == null || (version = mediationInfo2.getVersion()) == null) {
            version = this.mediationRepository.getVersion();
        }
        if (version != null) {
            if (es2.f0(version)) {
                version = null;
            }
            if (version != null) {
                map3.put("mediation_version", version);
            }
        }
        if (mediationInfo2 == null || (adapterVersion = mediationInfo2.getAdapterVersion()) == null) {
            adapterVersion = this.mediationRepository.getAdapterVersion();
        }
        if (adapterVersion != null) {
            String str2 = es2.f0(adapterVersion) ? null : adapterVersion;
            if (str2 != null) {
                map3.put("mediation_adapter_version", str2);
            }
        }
        this.diagnosticEventRepository.addDiagnosticEvent(this.getDiagnosticEventRequest.invoke(diagnosticEventType, str, map3, map2, d, boolValueOf, opportunityId, placementId, adType, num, byteString));
    }

    public static /* synthetic */ void sendEvent$default(AndroidSendDiagnosticEvent androidSendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType, String str, Double d, Map map, Map map2, AdObject adObject, Integer num, ByteString byteString, MediationInfo mediationInfo, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 256) != 0) {
            mediationInfo = null;
        }
        androidSendDiagnosticEvent.sendEvent(diagnosticEventType, str, d, map, map2, adObject, num, byteString, mediationInfo);
    }

    @Override // com.unity3d.ads.core.domain.SendDiagnosticEvent
    public void invoke(DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType, Double d, Map<String, String> map, Map<String, Integer> map2, AdObject adObject, Integer num, ByteString byteString, MediationInfo mediationInfo) {
        diagnosticEventType.getClass();
        sendEvent$default(this, diagnosticEventType, null, d, map, map2, adObject, num, byteString, mediationInfo, 2, null);
    }

    @Override // com.unity3d.ads.core.domain.SendDiagnosticEvent
    public void invoke(String str, Double d, Map<String, String> map, Map<String, Integer> map2, AdObject adObject, Integer num, ByteString byteString, MediationInfo mediationInfo) {
        str.getClass();
        sendEvent(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_CUSTOM, str, d, map, map2, adObject, num, byteString, mediationInfo);
    }
}
