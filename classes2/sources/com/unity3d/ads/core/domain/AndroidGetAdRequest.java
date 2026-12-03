package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource;
import com.unity3d.ads.core.data.model.LoadAdType;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.datastore.WebviewConfigurationStore;
import defpackage.eg1;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xz0;
import gatewayprotocol.v1.AdRequestKt;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import gatewayprotocol.v1.UniversalRequestKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidGetAdRequest implements GetAdRequest {
    private final CampaignRepository campaignRepository;
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final SessionRepository sessionRepository;
    private final TcfRepository tcfRepository;
    private final WebviewConfigurationDataSource webViewConfigurationDataSource;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidGetAdRequest", f = "AndroidGetAdRequest.kt", l = {37, 42, 73}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.AndroidGetAdRequest$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidGetAdRequest.this.invoke(null, null, null, null, this);
        }
    }

    public AndroidGetAdRequest(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, CampaignRepository campaignRepository, WebviewConfigurationDataSource webviewConfigurationDataSource, TcfRepository tcfRepository) {
        getUniversalRequestForPayLoad.getClass();
        sessionRepository.getClass();
        deviceInfoRepository.getClass();
        campaignRepository.getClass();
        webviewConfigurationDataSource.getClass();
        tcfRepository.getClass();
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.campaignRepository = campaignRepository;
        this.webViewConfigurationDataSource = webviewConfigurationDataSource;
        this.tcfRepository = tcfRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0181 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.GetAdRequest
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(String str, ByteString byteString, AdRequestOuterClass.BannerSize bannerSize, LoadConfigurationInternal loadConfigurationInternal, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        AdRequestKt.Dsl dsl_create;
        Object objStaticDeviceInfo;
        String str2;
        ByteString byteString2;
        AdRequestKt.Dsl dsl;
        final AdRequestKt.Dsl dsl2;
        AdRequestOuterClass.BannerSize bannerSize2;
        AdRequestKt.Dsl dsl3;
        AdRequestKt.Dsl dsl4;
        String tcfString;
        String userIdentifier;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object obj = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(obj);
            AdRequestKt.Dsl.Companion companion = AdRequestKt.Dsl.Companion;
            AdRequestOuterClass.AdRequest.Builder builderNewBuilder = AdRequestOuterClass.AdRequest.newBuilder();
            builderNewBuilder.getClass();
            dsl_create = companion._create(builderNewBuilder);
            dsl_create.setSessionCounters(this.sessionRepository.getSessionCounters());
            DeviceInfoRepository deviceInfoRepository = this.deviceInfoRepository;
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = byteString;
            anonymousClass1.L$2 = bannerSize;
            anonymousClass1.L$3 = loadConfigurationInternal;
            anonymousClass1.L$4 = dsl_create;
            anonymousClass1.L$5 = dsl_create;
            anonymousClass1.L$6 = dsl_create;
            anonymousClass1.label = 1;
            objStaticDeviceInfo = deviceInfoRepository.staticDeviceInfo(anonymousClass1);
            if (objStaticDeviceInfo != objF) {
                str2 = str;
                byteString2 = byteString;
                dsl = dsl_create;
                dsl2 = dsl;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(obj);
                    return obj;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dsl4 = (AdRequestKt.Dsl) anonymousClass1.L$4;
            dsl2 = (AdRequestKt.Dsl) anonymousClass1.L$3;
            dsl3 = (AdRequestKt.Dsl) anonymousClass1.L$2;
            loadConfigurationInternal = (LoadConfigurationInternal) anonymousClass1.L$1;
            bannerSize2 = (AdRequestOuterClass.BannerSize) anonymousClass1.L$0;
            n32.b(obj);
            dsl4.setWebviewVersion(((WebviewConfigurationStore.WebViewConfigurationStore) obj).getVersion());
            dsl2.setCampaignState(this.campaignRepository.getCampaignState());
            if (bannerSize2 == null) {
                dsl2.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_BANNER);
                dsl2.setBannerSize(bannerSize2);
            } else {
                if ((loadConfigurationInternal != null ? loadConfigurationInternal.getAdType() : null) == LoadAdType.REWARDED_OFFERS) {
                    dsl2.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_REWARDED_OFFERS);
                } else {
                    dsl2.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_FULLSCREEN);
                }
            }
            tcfString = this.tcfRepository.getTcfString();
            if (tcfString != null) {
                dsl2.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
            }
            if ((loadConfigurationInternal == null ? loadConfigurationInternal.getAdType() : null) == LoadAdType.REWARDED_OFFERS && (userIdentifier = UnityAds.getUserIdentifier()) != null) {
                dsl2.setExternalUserIdentifier(userIdentifier);
            }
            if (loadConfigurationInternal != null) {
                String mediationAdUnitId = loadConfigurationInternal.getMediationAdUnitId();
                if (mediationAdUnitId != null) {
                    new eg1(dsl2) { // from class: com.unity3d.ads.core.domain.AndroidGetAdRequest$invoke$request$1$3$2
                        @Override // defpackage.w61
                        public Object get() {
                            return ((AdRequestKt.Dsl) this.receiver).getMediationAdUnitId();
                        }

                        @Override // defpackage.t61
                        public void set(Object obj2) {
                            ((AdRequestKt.Dsl) this.receiver).setMediationAdUnitId((String) obj2);
                        }
                    }.set(mediationAdUnitId);
                }
                dsl2.putAllExtras(dsl2.getExtrasMap(), loadConfigurationInternal.getExtras());
            }
            AdRequestOuterClass.AdRequest adRequest_build = dsl3._build();
            UniversalRequestKt universalRequestKt = UniversalRequestKt.INSTANCE;
            UniversalRequestKt.PayloadKt.Dsl.Companion companion2 = UniversalRequestKt.PayloadKt.Dsl.Companion;
            UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder2 = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
            builderNewBuilder2.getClass();
            UniversalRequestKt.PayloadKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
            dsl_create2.setAdRequest(adRequest_build);
            UniversalRequestOuterClass.UniversalRequest.Payload payload_build = dsl_create2._build();
            GetUniversalRequestForPayLoad getUniversalRequestForPayLoad = this.getUniversalRequestForPayLoad;
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.label = 3;
            Object objInvoke = getUniversalRequestForPayLoad.invoke(payload_build, anonymousClass1);
            return objInvoke != objF ? objF : objInvoke;
        }
        dsl = (AdRequestKt.Dsl) anonymousClass1.L$6;
        dsl2 = (AdRequestKt.Dsl) anonymousClass1.L$5;
        AdRequestKt.Dsl dsl5 = (AdRequestKt.Dsl) anonymousClass1.L$4;
        loadConfigurationInternal = (LoadConfigurationInternal) anonymousClass1.L$3;
        AdRequestOuterClass.BannerSize bannerSize3 = (AdRequestOuterClass.BannerSize) anonymousClass1.L$2;
        byteString2 = (ByteString) anonymousClass1.L$1;
        str2 = (String) anonymousClass1.L$0;
        n32.b(obj);
        dsl_create = dsl5;
        bannerSize = bannerSize3;
        objStaticDeviceInfo = obj;
        dsl.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo);
        dsl2.setDynamicDeviceInfo(this.deviceInfoRepository.getDynamicDeviceInfo());
        dsl2.setImpressionOpportunityId(byteString2);
        dsl2.setPlacementId(str2);
        dsl2.setRequestImpressionConfiguration(true);
        WebviewConfigurationDataSource webviewConfigurationDataSource = this.webViewConfigurationDataSource;
        anonymousClass1.L$0 = bannerSize;
        anonymousClass1.L$1 = loadConfigurationInternal;
        anonymousClass1.L$2 = dsl_create;
        anonymousClass1.L$3 = dsl2;
        anonymousClass1.L$4 = dsl2;
        anonymousClass1.L$5 = null;
        anonymousClass1.L$6 = null;
        anonymousClass1.label = 2;
        Object obj2 = webviewConfigurationDataSource.get(anonymousClass1);
        if (obj2 != objF) {
            bannerSize2 = bannerSize;
            dsl3 = dsl_create;
            obj = obj2;
            dsl4 = dsl2;
            dsl4.setWebviewVersion(((WebviewConfigurationStore.WebViewConfigurationStore) obj).getVersion());
            dsl2.setCampaignState(this.campaignRepository.getCampaignState());
            if (bannerSize2 == null) {
            }
            tcfString = this.tcfRepository.getTcfString();
            if (tcfString != null) {
            }
            if ((loadConfigurationInternal == null ? loadConfigurationInternal.getAdType() : null) == LoadAdType.REWARDED_OFFERS) {
                dsl2.setExternalUserIdentifier(userIdentifier);
            }
            if (loadConfigurationInternal != null) {
            }
            AdRequestOuterClass.AdRequest adRequest_build2 = dsl3._build();
            UniversalRequestKt universalRequestKt2 = UniversalRequestKt.INSTANCE;
            UniversalRequestKt.PayloadKt.Dsl.Companion companion22 = UniversalRequestKt.PayloadKt.Dsl.Companion;
            UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder22 = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
            builderNewBuilder22.getClass();
            UniversalRequestKt.PayloadKt.Dsl dsl_create22 = companion22._create(builderNewBuilder22);
            dsl_create22.setAdRequest(adRequest_build2);
            UniversalRequestOuterClass.UniversalRequest.Payload payload_build2 = dsl_create22._build();
            GetUniversalRequestForPayLoad getUniversalRequestForPayLoad2 = this.getUniversalRequestForPayLoad;
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.label = 3;
            Object objInvoke2 = getUniversalRequestForPayLoad2.invoke(payload_build2, anonymousClass1);
            if (objInvoke2 != objF) {
            }
        }
    }
}
