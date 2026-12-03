package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.google.protobuf.kotlin.DslList;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.configuration.MediationInitBlobMetadataReader;
import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import com.unity3d.ads.core.data.datasource.GoogleAppIdDataSource;
import com.unity3d.ads.core.data.datasource.InstallReferrerDataSource;
import com.unity3d.ads.core.data.datasource.ModuleInitParamsDataSource;
import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.LegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.domain.capability.GatherQuickCapabilities;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bw;
import defpackage.d50;
import defpackage.dc1;
import defpackage.eg1;
import defpackage.fn;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.vz0;
import defpackage.xz0;
import gatewayprotocol.v1.ClientInfoOuterClass;
import gatewayprotocol.v1.InitializationDeviceInfoKt;
import gatewayprotocol.v1.InitializationRequestKt;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import gatewayprotocol.v1.QuickCapabilitiesKt;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidGetInitializationRequestPayload implements GetInitializationRequestPayload {
    private static final String BLOB_EXTRA_KEY = "uads_init_blob";
    public static final Companion Companion = new Companion(null);
    private final DeviceInfoRepository deviceInfoRepository;
    private final GatherQuickCapabilities gatherQuickCapabilities;
    private final GetClientInfo getClientInfo;
    private final GoogleAppIdDataSource googleAppIdDataSource;
    private final InstallReferrerDataSource installReferrerDataSource;
    private final LegacyUserConsentRepository legacyUserConsentRepository;
    private final MediationInitBlobMetadataReader mediationInitBlobMetadataReader;
    private final MediationTraitsMetadataReader mediationTraitsMetadataReader;
    private final ModuleInitParamsDataSource moduleInitParamsDataSource;
    private final SessionRepository sessionRepository;
    private final TcfRepository tcfRepository;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload", f = "AndroidGetInitializationRequestPayload.kt", l = {39, 40, 61, 66, 71, Sdk.SDKMetric.SDKMetricType.DNS_OVER_HTTP_FLOW_VALUE, 91, 107, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidGetInitializationRequestPayload.this.invoke(this);
        }
    }

    public AndroidGetInitializationRequestPayload(GetClientInfo getClientInfo, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, LegacyUserConsentRepository legacyUserConsentRepository, MediationInitBlobMetadataReader mediationInitBlobMetadataReader, InstallReferrerDataSource installReferrerDataSource, GoogleAppIdDataSource googleAppIdDataSource, ModuleInitParamsDataSource moduleInitParamsDataSource, MediationTraitsMetadataReader mediationTraitsMetadataReader, GatherQuickCapabilities gatherQuickCapabilities, TcfRepository tcfRepository) {
        getClientInfo.getClass();
        sessionRepository.getClass();
        deviceInfoRepository.getClass();
        legacyUserConsentRepository.getClass();
        mediationInitBlobMetadataReader.getClass();
        installReferrerDataSource.getClass();
        googleAppIdDataSource.getClass();
        moduleInitParamsDataSource.getClass();
        mediationTraitsMetadataReader.getClass();
        gatherQuickCapabilities.getClass();
        tcfRepository.getClass();
        this.getClientInfo = getClientInfo;
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.legacyUserConsentRepository = legacyUserConsentRepository;
        this.mediationInitBlobMetadataReader = mediationInitBlobMetadataReader;
        this.installReferrerDataSource = installReferrerDataSource;
        this.googleAppIdDataSource = googleAppIdDataSource;
        this.moduleInitParamsDataSource = moduleInitParamsDataSource;
        this.mediationTraitsMetadataReader = mediationTraitsMetadataReader;
        this.gatherQuickCapabilities = gatherQuickCapabilities;
        this.tcfRepository = tcfRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0218 A[PHI: r1 r4 r8
      0x0218: PHI (r1v37 java.lang.Object) = (r1v36 java.lang.Object), (r1v1 java.lang.Object) binds: [B:52:0x0214, B:17:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0218: PHI (r4v44 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r4v41 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r4v46 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:52:0x0214, B:17:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0218: PHI (r8v14 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r8v11 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r8v16 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:52:0x0214, B:17:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0237 A[PHI: r1 r4 r8
      0x0237: PHI (r1v41 java.lang.Object) = (r1v40 java.lang.Object), (r1v1 java.lang.Object) binds: [B:61:0x0233, B:16:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0237: PHI (r4v47 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r4v44 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r4v49 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:61:0x0233, B:16:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0237: PHI (r8v17 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r8v14 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r8v19 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:61:0x0233, B:16:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0253 A[PHI: r1 r4 r8
      0x0253: PHI (r1v45 java.lang.Object) = (r1v44 java.lang.Object), (r1v1 java.lang.Object) binds: [B:67:0x024f, B:15:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0253: PHI (r4v50 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r4v47 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r4v52 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:67:0x024f, B:15:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0253: PHI (r8v20 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r8v17 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r8v22 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:67:0x024f, B:15:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0298 A[PHI: r1 r4 r8
      0x0298: PHI (r1v57 java.lang.Object) = (r1v54 java.lang.Object), (r1v1 java.lang.Object) binds: [B:82:0x0294, B:14:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0298: PHI (r4v53 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r4v50 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r4v55 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:82:0x0294, B:14:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0298: PHI (r8v23 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r8v20 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r8v25 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:82:0x0294, B:14:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02ac  */
    @Override // com.unity3d.ads.core.domain.GetInitializationRequestPayload
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        InitializationRequestKt.Dsl dsl_create;
        InitializationRequestKt.Dsl dsl;
        InitializationRequestKt.Dsl dsl2;
        InitializationRequestKt.Dsl dsl3;
        String analyticsUserId;
        final InitializationRequestKt.Dsl dsl4;
        InitializationRequestKt.Dsl dsl5;
        ByteString byteString;
        String str;
        ByteString byteString2;
        ByteString byteString3;
        String legacyFlowUserConsent;
        String unityInstallationId;
        String unityMegaSessionId;
        String str2;
        String str3;
        InitializationConfigurationInternal initializationConfiguration;
        Object objInvoke;
        DslList dslList;
        InitializationRequestKt.Dsl dsl6;
        Map<String, String> extras;
        Map mapX;
        String str4;
        ByteString byteStringUtf8;
        InitializationRequestKt.Dsl dsl7;
        InitializationRequestKt.Dsl dsl8;
        String str5;
        ByteString byteStringUtf82;
        String userIdentifier;
        String str6;
        String tcfString;
        String googleAppId;
        InitializationRequestOuterClass.InstallReferrer installReferrer;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objInvoke2 = anonymousClass1.result;
        Object objF = xz0.f();
        switch (anonymousClass1.label) {
            case 0:
                n32.b(objInvoke2);
                InitializationRequestKt.Dsl.Companion companion = InitializationRequestKt.Dsl.Companion;
                InitializationRequestOuterClass.InitializationRequest.Builder builderNewBuilder = InitializationRequestOuterClass.InitializationRequest.newBuilder();
                builderNewBuilder.getClass();
                dsl_create = companion._create(builderNewBuilder);
                Storage storage = StorageManager.getStorage(StorageManager.StorageType.PRIVATE);
                if (storage.readStorage()) {
                    Object obj = storage.get("configuration.hasInitialized");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    boolean z = bool != null ? bool.booleanValue() : false;
                    dsl_create.setIsFirstInit(!z);
                    GetClientInfo getClientInfo = this.getClientInfo;
                    anonymousClass1.L$0 = dsl_create;
                    anonymousClass1.L$1 = dsl_create;
                    anonymousClass1.L$2 = dsl_create;
                    anonymousClass1.label = 1;
                    objInvoke2 = getClientInfo.invoke(anonymousClass1);
                    if (objInvoke2 != objF) {
                        dsl = dsl_create;
                        dsl2 = dsl;
                        dsl_create.setClientInfo((ClientInfoOuterClass.ClientInfo) objInvoke2);
                        DeviceInfoRepository deviceInfoRepository = this.deviceInfoRepository;
                        anonymousClass1.L$0 = dsl2;
                        anonymousClass1.L$1 = dsl;
                        anonymousClass1.L$2 = dsl;
                        anonymousClass1.label = 2;
                        objInvoke2 = deviceInfoRepository.getIdfi(anonymousClass1);
                        if (objInvoke2 != objF) {
                            dsl3 = dsl;
                            dsl3.setIdfi((String) objInvoke2);
                            analyticsUserId = this.deviceInfoRepository.getAnalyticsUserId();
                            if (analyticsUserId != null) {
                                dsl.setAnalyticsUserId(analyticsUserId);
                            }
                            dsl.setSessionId(this.sessionRepository.getSessionId());
                            InitializationDeviceInfoKt.Dsl.Companion companion2 = InitializationDeviceInfoKt.Dsl.Companion;
                            InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder2 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                            builderNewBuilder2.getClass();
                            InitializationDeviceInfoKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
                            dsl_create2.setBundleId(this.deviceInfoRepository.getAppName());
                            dsl_create2.setDeviceModel(this.deviceInfoRepository.getModel());
                            dsl_create2.setDeviceMake(this.deviceInfoRepository.getManufacturer());
                            dsl_create2.setOsVersion(this.deviceInfoRepository.getOsVersion());
                            dsl_create2.setTotalDiskSpace(this.deviceInfoRepository.getTotalDiskSpace());
                            dsl_create2.setTotalRamMemory(this.deviceInfoRepository.getTotalRamMemory());
                            dsl_create2.setCurrentUiTheme(this.deviceInfoRepository.getCurrentUiTheme());
                            dsl_create2.setNetworkOperator(this.deviceInfoRepository.getNetworkOperator());
                            dsl_create2.setBatteryLevel(this.deviceInfoRepository.getBatteryLevel());
                            dsl_create2.setBatteryStatus(this.deviceInfoRepository.getBatteryStatus());
                            dsl_create2.setSystemBootTime(this.deviceInfoRepository.getSystemBootTime());
                            dsl_create2.setLanguage(this.deviceInfoRepository.getLanguage());
                            dsl_create2.setLocalList(bw.c0(this.deviceInfoRepository.getLocaleList(), ",", null, null, 0, null, null, 62, null));
                            dsl_create2.setConnectionType(this.deviceInfoRepository.getConnectionTypeStr());
                            dsl_create2.setBundleVersion(this.deviceInfoRepository.getBundleVersion());
                            dsl.setDeviceInfo(dsl_create2._build());
                            DeviceInfoRepository deviceInfoRepository2 = this.deviceInfoRepository;
                            anonymousClass1.L$0 = dsl2;
                            anonymousClass1.L$1 = dsl;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 3;
                            objInvoke2 = deviceInfoRepository2.getAuidByteString(anonymousClass1);
                            if (objInvoke2 != objF) {
                                dsl4 = dsl;
                                dsl5 = dsl2;
                                byteString = (ByteString) objInvoke2;
                                if (byteString != null) {
                                    dsl4.setAuid(byteString);
                                }
                                DeviceInfoRepository deviceInfoRepository3 = this.deviceInfoRepository;
                                anonymousClass1.L$0 = dsl5;
                                anonymousClass1.L$1 = dsl4;
                                anonymousClass1.label = 4;
                                objInvoke2 = deviceInfoRepository3.getAuidString(anonymousClass1);
                                if (objInvoke2 != objF) {
                                    str = (String) objInvoke2;
                                    if (str != null && str.length() != 0) {
                                        dsl4.setAuidString(str);
                                    }
                                    SessionRepository sessionRepository = this.sessionRepository;
                                    anonymousClass1.L$0 = dsl5;
                                    anonymousClass1.L$1 = dsl4;
                                    anonymousClass1.label = 5;
                                    objInvoke2 = sessionRepository.getPrivacy(anonymousClass1);
                                    if (objInvoke2 != objF) {
                                        byteString2 = (ByteString) objInvoke2;
                                        if (!byteString2.isEmpty()) {
                                            dsl4.setPrivacy(byteString2);
                                        }
                                        SessionRepository sessionRepository2 = this.sessionRepository;
                                        anonymousClass1.L$0 = dsl5;
                                        anonymousClass1.L$1 = dsl4;
                                        anonymousClass1.label = 6;
                                        objInvoke2 = sessionRepository2.getGatewayCache(anonymousClass1);
                                        if (objInvoke2 != objF) {
                                            byteString3 = (ByteString) objInvoke2;
                                            if (!byteString3.isEmpty()) {
                                                dsl4.setCache(byteString3);
                                            }
                                            legacyFlowUserConsent = this.legacyUserConsentRepository.getLegacyFlowUserConsent();
                                            if (legacyFlowUserConsent != null) {
                                                dsl4.setLegacyFlowUserConsent(legacyFlowUserConsent);
                                            }
                                            unityInstallationId = this.sessionRepository.getUnityInstallationId();
                                            if (unityInstallationId != null) {
                                                dsl4.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                                            }
                                            unityMegaSessionId = this.sessionRepository.getUnityMegaSessionId();
                                            if (unityMegaSessionId != null) {
                                                dsl4.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                                            }
                                            DeviceInfoRepository deviceInfoRepository4 = this.deviceInfoRepository;
                                            anonymousClass1.L$0 = dsl5;
                                            anonymousClass1.L$1 = dsl4;
                                            anonymousClass1.label = 7;
                                            objInvoke2 = deviceInfoRepository4.getUnityBuildGuid(anonymousClass1);
                                            if (objInvoke2 != objF) {
                                                str2 = (String) objInvoke2;
                                                if (str2 != null || str2.length() == 0) {
                                                    objInvoke2 = null;
                                                }
                                                str3 = (String) objInvoke2;
                                                if (str3 != null) {
                                                    dsl4.setUnityBuildGuid(str3);
                                                }
                                                initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
                                                if (initializationConfiguration != null && (extras = initializationConfiguration.getExtras()) != null && (mapX = dc1.x(extras)) != null) {
                                                    str4 = (String) mapX.remove(BLOB_EXTRA_KEY);
                                                    if (str4 != null && (byteStringUtf8 = ByteStringsKt.toByteStringUtf8(str4)) != null) {
                                                        new eg1(dsl4) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                                                            @Override // defpackage.w61
                                                            public Object get() {
                                                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                                            }

                                                            @Override // defpackage.t61
                                                            public void set(Object obj2) {
                                                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj2);
                                                            }
                                                        }.set(byteStringUtf8);
                                                    }
                                                    dsl4.putAllExtras(dsl4.getExtrasMap(), mapX);
                                                }
                                                DslList moduleInitParams = dsl4.getModuleInitParams();
                                                ModuleInitParamsDataSource moduleInitParamsDataSource = this.moduleInitParamsDataSource;
                                                anonymousClass1.L$0 = dsl5;
                                                anonymousClass1.L$1 = dsl4;
                                                anonymousClass1.L$2 = dsl4;
                                                anonymousClass1.L$3 = moduleInitParams;
                                                anonymousClass1.label = 8;
                                                objInvoke = moduleInitParamsDataSource.invoke(anonymousClass1);
                                                if (objInvoke != objF) {
                                                    dslList = moduleInitParams;
                                                    objInvoke2 = objInvoke;
                                                    dsl6 = dsl4;
                                                    dsl6.addAllModuleInitParams(dslList, (Iterable) objInvoke2);
                                                    if (!dsl4.hasUadsInitBlob()) {
                                                        MediationInitBlobMetadataReader mediationInitBlobMetadataReader = this.mediationInitBlobMetadataReader;
                                                        Object obj2 = mediationInitBlobMetadataReader.getJsonStorage().get(mediationInitBlobMetadataReader.getKey());
                                                        if (obj2 == null) {
                                                            obj2 = null;
                                                            str5 = (String) obj2;
                                                            if (str5 != null && (byteStringUtf82 = ByteStringsKt.toByteStringUtf8(str5)) != null) {
                                                                new eg1(dsl4) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                                                                    @Override // defpackage.w61
                                                                    public Object get() {
                                                                        return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                                                    }

                                                                    @Override // defpackage.t61
                                                                    public void set(Object obj3) {
                                                                        ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                                                    }
                                                                }.set(byteStringUtf82);
                                                            }
                                                        } else {
                                                            if (!(obj2 instanceof String)) {
                                                                obj2 = null;
                                                            }
                                                            if (obj2 == null) {
                                                            }
                                                            str5 = (String) obj2;
                                                            if (str5 != null) {
                                                                new eg1(dsl4) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                                                                    @Override // defpackage.w61
                                                                    public Object get() {
                                                                        return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                                                    }

                                                                    @Override // defpackage.t61
                                                                    public void set(Object obj3) {
                                                                        ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                                                    }
                                                                }.set(byteStringUtf82);
                                                            }
                                                        }
                                                    }
                                                    if (dsl4.getIsFirstInit()) {
                                                        InstallReferrerDataSource installReferrerDataSource = this.installReferrerDataSource;
                                                        anonymousClass1.L$0 = dsl5;
                                                        anonymousClass1.L$1 = dsl4;
                                                        anonymousClass1.L$2 = null;
                                                        anonymousClass1.L$3 = null;
                                                        anonymousClass1.label = 9;
                                                        objInvoke2 = installReferrerDataSource.invoke(anonymousClass1);
                                                        if (objInvoke2 != objF) {
                                                            dsl7 = dsl4;
                                                            dsl8 = dsl5;
                                                            installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke2;
                                                            if (installReferrer != null) {
                                                                dsl7.setInstallReferrer(installReferrer);
                                                            }
                                                            dsl5 = dsl8;
                                                            dsl4 = dsl7;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return objF;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl4.setExternalUserIdentifier(userIdentifier);
                }
                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId() && (googleAppId = this.googleAppIdDataSource.getGoogleAppId()) != null) {
                    dsl4.setGoogleAppId(googleAppId);
                }
                if (vz0.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), fn.a(true))) {
                    QuickCapabilitiesKt.Dsl.Companion companion3 = QuickCapabilitiesKt.Dsl.Companion;
                    InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder3 = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
                    builderNewBuilder3.getClass();
                    QuickCapabilitiesKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
                    dsl_create3.setAndroid(this.gatherQuickCapabilities.invoke());
                    dsl4.setQuickCapabilities(dsl_create3._build());
                }
                String installSource = this.deviceInfoRepository.getInstallSource();
                str6 = installSource.length() > 0 ? installSource : null;
                if (str6 != null) {
                    dsl4.setInstallSource(str6);
                }
                tcfString = this.tcfRepository.getTcfString();
                if (tcfString != null) {
                    dsl4.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
                }
                return dsl5._build();
            case 1:
                dsl_create = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl2 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n32.b(objInvoke2);
                dsl_create.setClientInfo((ClientInfoOuterClass.ClientInfo) objInvoke2);
                DeviceInfoRepository deviceInfoRepository5 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl2;
                anonymousClass1.L$1 = dsl;
                anonymousClass1.L$2 = dsl;
                anonymousClass1.label = 2;
                objInvoke2 = deviceInfoRepository5.getIdfi(anonymousClass1);
                if (objInvoke2 != objF) {
                }
                return objF;
            case 2:
                dsl3 = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl2 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n32.b(objInvoke2);
                dsl3.setIdfi((String) objInvoke2);
                analyticsUserId = this.deviceInfoRepository.getAnalyticsUserId();
                if (analyticsUserId != null) {
                }
                dsl.setSessionId(this.sessionRepository.getSessionId());
                InitializationDeviceInfoKt.Dsl.Companion companion22 = InitializationDeviceInfoKt.Dsl.Companion;
                InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder22 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                builderNewBuilder22.getClass();
                InitializationDeviceInfoKt.Dsl dsl_create22 = companion22._create(builderNewBuilder22);
                dsl_create22.setBundleId(this.deviceInfoRepository.getAppName());
                dsl_create22.setDeviceModel(this.deviceInfoRepository.getModel());
                dsl_create22.setDeviceMake(this.deviceInfoRepository.getManufacturer());
                dsl_create22.setOsVersion(this.deviceInfoRepository.getOsVersion());
                dsl_create22.setTotalDiskSpace(this.deviceInfoRepository.getTotalDiskSpace());
                dsl_create22.setTotalRamMemory(this.deviceInfoRepository.getTotalRamMemory());
                dsl_create22.setCurrentUiTheme(this.deviceInfoRepository.getCurrentUiTheme());
                dsl_create22.setNetworkOperator(this.deviceInfoRepository.getNetworkOperator());
                dsl_create22.setBatteryLevel(this.deviceInfoRepository.getBatteryLevel());
                dsl_create22.setBatteryStatus(this.deviceInfoRepository.getBatteryStatus());
                dsl_create22.setSystemBootTime(this.deviceInfoRepository.getSystemBootTime());
                dsl_create22.setLanguage(this.deviceInfoRepository.getLanguage());
                dsl_create22.setLocalList(bw.c0(this.deviceInfoRepository.getLocaleList(), ",", null, null, 0, null, null, 62, null));
                dsl_create22.setConnectionType(this.deviceInfoRepository.getConnectionTypeStr());
                dsl_create22.setBundleVersion(this.deviceInfoRepository.getBundleVersion());
                dsl.setDeviceInfo(dsl_create22._build());
                DeviceInfoRepository deviceInfoRepository22 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl2;
                anonymousClass1.L$1 = dsl;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 3;
                objInvoke2 = deviceInfoRepository22.getAuidByteString(anonymousClass1);
                if (objInvoke2 != objF) {
                }
                return objF;
            case 3:
                dsl4 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n32.b(objInvoke2);
                byteString = (ByteString) objInvoke2;
                if (byteString != null) {
                }
                DeviceInfoRepository deviceInfoRepository32 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl5;
                anonymousClass1.L$1 = dsl4;
                anonymousClass1.label = 4;
                objInvoke2 = deviceInfoRepository32.getAuidString(anonymousClass1);
                if (objInvoke2 != objF) {
                }
                return objF;
            case 4:
                dsl4 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n32.b(objInvoke2);
                str = (String) objInvoke2;
                if (str != null) {
                    dsl4.setAuidString(str);
                    break;
                }
                SessionRepository sessionRepository3 = this.sessionRepository;
                anonymousClass1.L$0 = dsl5;
                anonymousClass1.L$1 = dsl4;
                anonymousClass1.label = 5;
                objInvoke2 = sessionRepository3.getPrivacy(anonymousClass1);
                if (objInvoke2 != objF) {
                }
                return objF;
            case 5:
                dsl4 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n32.b(objInvoke2);
                byteString2 = (ByteString) objInvoke2;
                if (!byteString2.isEmpty()) {
                }
                SessionRepository sessionRepository22 = this.sessionRepository;
                anonymousClass1.L$0 = dsl5;
                anonymousClass1.L$1 = dsl4;
                anonymousClass1.label = 6;
                objInvoke2 = sessionRepository22.getGatewayCache(anonymousClass1);
                if (objInvoke2 != objF) {
                }
                return objF;
            case 6:
                dsl4 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n32.b(objInvoke2);
                byteString3 = (ByteString) objInvoke2;
                if (!byteString3.isEmpty()) {
                }
                legacyFlowUserConsent = this.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                }
                unityInstallationId = this.sessionRepository.getUnityInstallationId();
                if (unityInstallationId != null) {
                }
                unityMegaSessionId = this.sessionRepository.getUnityMegaSessionId();
                if (unityMegaSessionId != null) {
                }
                DeviceInfoRepository deviceInfoRepository42 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl5;
                anonymousClass1.L$1 = dsl4;
                anonymousClass1.label = 7;
                objInvoke2 = deviceInfoRepository42.getUnityBuildGuid(anonymousClass1);
                if (objInvoke2 != objF) {
                }
                return objF;
            case 7:
                dsl4 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n32.b(objInvoke2);
                str2 = (String) objInvoke2;
                if (str2 != null) {
                    if (str2 != null || str2.length() == 0) {
                    }
                    str3 = (String) objInvoke2;
                    if (str3 != null) {
                    }
                    initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
                    if (initializationConfiguration != null) {
                        str4 = (String) mapX.remove(BLOB_EXTRA_KEY);
                        if (str4 != null) {
                            new eg1(dsl4) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                                @Override // defpackage.w61
                                public Object get() {
                                    return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                }

                                @Override // defpackage.t61
                                public void set(Object obj22) {
                                    ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj22);
                                }
                            }.set(byteStringUtf8);
                            break;
                        }
                        dsl4.putAllExtras(dsl4.getExtrasMap(), mapX);
                        break;
                    }
                    DslList moduleInitParams2 = dsl4.getModuleInitParams();
                    ModuleInitParamsDataSource moduleInitParamsDataSource2 = this.moduleInitParamsDataSource;
                    anonymousClass1.L$0 = dsl5;
                    anonymousClass1.L$1 = dsl4;
                    anonymousClass1.L$2 = dsl4;
                    anonymousClass1.L$3 = moduleInitParams2;
                    anonymousClass1.label = 8;
                    objInvoke = moduleInitParamsDataSource2.invoke(anonymousClass1);
                    if (objInvoke != objF) {
                    }
                    return objF;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                }
                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                    dsl4.setGoogleAppId(googleAppId);
                    break;
                }
                if (vz0.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), fn.a(true))) {
                }
                String installSource2 = this.deviceInfoRepository.getInstallSource();
                if (installSource2.length() > 0) {
                }
                if (str6 != null) {
                }
                tcfString = this.tcfRepository.getTcfString();
                if (tcfString != null) {
                }
                return dsl5._build();
            case 8:
                DslList dslList2 = (DslList) anonymousClass1.L$3;
                InitializationRequestKt.Dsl dsl9 = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                InitializationRequestKt.Dsl dsl10 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                InitializationRequestKt.Dsl dsl11 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n32.b(objInvoke2);
                dslList = dslList2;
                dsl4 = dsl10;
                dsl5 = dsl11;
                dsl6 = dsl9;
                dsl6.addAllModuleInitParams(dslList, (Iterable) objInvoke2);
                if (!dsl4.hasUadsInitBlob()) {
                }
                if (dsl4.getIsFirstInit()) {
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                }
                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                }
                if (vz0.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), fn.a(true))) {
                }
                String installSource22 = this.deviceInfoRepository.getInstallSource();
                if (installSource22.length() > 0) {
                }
                if (str6 != null) {
                }
                tcfString = this.tcfRepository.getTcfString();
                if (tcfString != null) {
                }
                return dsl5._build();
            case 9:
                dsl7 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl8 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n32.b(objInvoke2);
                installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke2;
                if (installReferrer != null) {
                }
                dsl5 = dsl8;
                dsl4 = dsl7;
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                }
                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                }
                if (vz0.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), fn.a(true))) {
                }
                String installSource222 = this.deviceInfoRepository.getInstallSource();
                if (installSource222.length() > 0) {
                }
                if (str6 != null) {
                }
                tcfString = this.tcfRepository.getTcfString();
                if (tcfString != null) {
                }
                return dsl5._build();
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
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
