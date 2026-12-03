package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.adplayer.ExposedFunctionLocation;
import com.unity3d.ads.core.data.model.AdData;
import com.unity3d.ads.core.data.model.AdDataRefreshToken;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.ImpressionConfig;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt;
import com.unity3d.ads.core.domain.offerwall.GetIsOfferwallAdReady;
import com.unity3d.ads.core.domain.offerwall.LoadOfferwallAd;
import com.unity3d.ads.core.domain.om.AndroidOmInteraction;
import com.unity3d.ads.core.domain.om.GetOmData;
import com.unity3d.ads.core.domain.om.IsOMActivated;
import com.unity3d.ads.core.domain.om.OmFinishSession;
import com.unity3d.ads.core.domain.om.OmImpressionOccurred;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.network.model.RequestType;
import defpackage.d50;
import defpackage.dc1;
import defpackage.g12;
import defpackage.lm0;
import defpackage.xx2;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HandleInvocationsFromAdViewer implements IServiceComponent {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_ACTION = "action";
    public static final String KEY_AD_DATA = "adData";
    public static final String KEY_AD_DATA_REFRESH_TOKEN = "adDataRefreshToken";
    public static final String KEY_AD_REFRESH_INVALIDATION_REASON = "invalidationReason";
    public static final String KEY_AD_STRING = "adString";
    public static final String KEY_AD_TYPE = "type";
    public static final String KEY_AD_UNIT_ID = "adUnitId";
    public static final String KEY_DOWNLOAD_PRIORITY = "priority";
    public static final String KEY_DOWNLOAD_URL = "url";
    public static final String KEY_EXTRAS = "extras";
    public static final String KEY_IMPRESSION_CONFIG = "impressionConfig";
    public static final String KEY_IMPRESSION_OPPORTUNITY_ID = "impressionOpportunityId";
    public static final String KEY_IS_HEADER_BIDDING = "isHeaderBidding";
    public static final String KEY_LOAD_OPTIONS = "loadOptions";
    public static final String KEY_NATIVE_CONTEXT = "nativeContext";
    public static final String KEY_OMID = "openMeasurement";
    public static final String KEY_OMJS_SERVICE = "serviceFilePath";
    public static final String KEY_OMJS_SESSION = "sessionFilePath";
    public static final String KEY_OM_PARTNER = "partnerName";
    public static final String KEY_OM_PARTNER_VERSION = "partnerVersion";
    public static final String KEY_OM_VERSION = "version";
    public static final String KEY_PACKAGE_NAME = "packageName";
    public static final String KEY_PAYLOAD = "payload";
    public static final String KEY_PAYLOAD_VERSION = "payloadVersion";
    public static final String KEY_PLACEMENT_ID = "placementId";
    public static final String KEY_PLACEMENT_NAME = "placementName";
    public static final String KEY_PRIVACY_UPDATE_CONTENT = "content";
    public static final String KEY_PRIVACY_UPDATE_VERSION = "version";
    public static final String KEY_QUERY_ID = "queryId";
    public static final String KEY_TRACKING_TOKEN = "trackingToken";
    public static final String KEY_USE_ACTIVITY_FOR_RESULT = "useActivityForResult";
    public static final String KEY_VIDEO_LENGTH = "videoLength";

    public static ExposedFunction A(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getSessionToken((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SessionRepository.class)));
    }

    public static ExposedFunction B(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getScreenWidth((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(DeviceInfoRepository.class)));
    }

    public static ExposedFunction C(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getConnectionType((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(DeviceInfoRepository.class)));
    }

    public static ExposedFunction D(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.hbTokenReset((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SessionRepository.class)));
    }

    public static ExposedFunction E(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.isAttributionAvailable((AndroidAttribution) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(AndroidAttribution.class)));
    }

    public static ExposedFunction F(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.getBlackPixelPercentage((WebViewScreenCapture) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(WebViewScreenCapture.class)), adObject);
    }

    public static ExposedFunction G(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.request(RequestType.GET, (ExecuteAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(ExecuteAdViewerRequest.class)));
    }

    public static ExposedFunction H() {
        return CommonAdViewerExposedFunctionsKt.writeStorage();
    }

    public static ExposedFunction I(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.isOfferwallAdReady((GetIsOfferwallAdReady) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(GetIsOfferwallAdReady.class)));
    }

    public static ExposedFunction J(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getDeviceMaxVolume((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(DeviceInfoRepository.class)));
    }

    public static ExposedFunction K(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.hbTokenIncrementWins((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SessionRepository.class)), adObject);
    }

    public static ExposedFunction L(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.isFileCached((GetIsFileCache) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(GetIsFileCache.class)));
    }

    public static ExposedFunction M(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.hbTokenIncrementStarts((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SessionRepository.class)));
    }

    public static ExposedFunction N() {
        return CommonAdViewerExposedFunctionsKt.getKeysStorage();
    }

    public static ExposedFunction O(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.setAllowedPii((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(DeviceInfoRepository.class)));
    }

    public static ExposedFunction P(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.incrementBannerImpressionCount((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SessionRepository.class)));
    }

    public static ExposedFunction Q(AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.setOrientation(adObject);
    }

    public static ExposedFunction R(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getAllowedPii((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(DeviceInfoRepository.class)));
    }

    public static ExposedFunction S(AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.setOpportunityTTL(adObject);
    }

    public static ExposedFunction T(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.setPrivacyFsm((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SessionRepository.class)));
    }

    public static ExposedFunction U(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.omImpression((OmImpressionOccurred) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(OmImpressionOccurred.class)), adObject);
    }

    public static ExposedFunction V(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getDeviceVolume((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(DeviceInfoRepository.class)));
    }

    public static ExposedFunction W(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.captureScreenshot((WebViewScreenCapture) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(WebViewScreenCapture.class)), adObject);
    }

    public static ExposedFunction X(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.attributionRegisterClick((AndroidAttribution) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(AndroidAttribution.class)), adObject);
    }

    public static ExposedFunction Y(AdObject adObject, HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.openUrl(adObject, (HandleOpenUrl) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(HandleOpenUrl.class)));
    }

    public static ExposedFunction Z(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.omStartSession((AndroidOmInteraction) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(AndroidOmInteraction.class)), adObject);
    }

    public static ExposedFunction a(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.loadOfferwallAd((LoadOfferwallAd) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(LoadOfferwallAd.class)), adObject);
    }

    public static ExposedFunction a0(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.sendPrivacyUpdateRequest((SendPrivacyUpdateRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SendPrivacyUpdateRequest.class)));
    }

    public static ExposedFunction b(AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.updateTrackingToken(adObject);
    }

    public static ExposedFunction b0(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.refreshAdData((Refresh) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(Refresh.class)), adObject);
    }

    public static ExposedFunction c(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.getExtra((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SessionRepository.class)), adObject);
    }

    public static ExposedFunction d(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.download((CacheFile) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(CacheFile.class)), adObject, (SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SessionRepository.class)));
    }

    public static ExposedFunction e(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.omGetData((GetOmData) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(GetOmData.class)));
    }

    public static ExposedFunction f(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.sendOperativeEvent((GetOperativeEventApi) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(GetOperativeEventApi.class)), adObject);
    }

    public static ExposedFunction g() {
        return CommonAdViewerExposedFunctionsKt.clearStorage();
    }

    public static ExposedFunction h(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getPrivacy((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SessionRepository.class)));
    }

    public static ExposedFunction i(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.downloadWithProgress((CacheFile) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(CacheFile.class)), adObject);
    }

    public static ExposedFunction j() {
        return CommonAdViewerExposedFunctionsKt.showOfferwallAd();
    }

    public static ExposedFunction k(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.markCampaignStateShown((CampaignRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(CampaignRepository.class)), adObject);
    }

    public static ExposedFunction l(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.updateCampaignState((CampaignRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(CampaignRepository.class)), adObject);
    }

    public static ExposedFunction m() {
        return CommonAdViewerExposedFunctionsKt.readStorage();
    }

    public static ExposedFunction n(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.omFinishSession((OmFinishSession) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(OmFinishSession.class)), adObject);
    }

    public static ExposedFunction o(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getPrivacyFsm((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SessionRepository.class)));
    }

    public static ExposedFunction p() {
        return CommonAdViewerExposedFunctionsKt.deleteStorage();
    }

    public static ExposedFunction q(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.sendAdViewerRequest((SendAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SendAdViewerRequest.class)), adObject);
    }

    public static ExposedFunction r() {
        return CommonAdViewerExposedFunctionsKt.setStorage();
    }

    public static ExposedFunction s(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getScreenHeight((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(DeviceInfoRepository.class)));
    }

    public static ExposedFunction t(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.sendDiagnosticEvent((SendDiagnosticEvent) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SendDiagnosticEvent.class)), adObject);
    }

    public static ExposedFunction u(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.attributionRegisterView((AndroidAttribution) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(AndroidAttribution.class)), adObject);
    }

    public static ExposedFunction v(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, String str, String str2, String str3, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.m62getAdContextyLuu4LI((AndroidGetAdPlayerContext) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(AndroidGetAdPlayerContext.class)), str, str2, str3, (IsOMActivated) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(IsOMActivated.class)), adObject);
    }

    public static ExposedFunction w(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.request(RequestType.HEAD, (ExecuteAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(ExecuteAdViewerRequest.class)));
    }

    public static ExposedFunction x(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.setPrivacy((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(SessionRepository.class)));
    }

    public static ExposedFunction y() {
        return CommonAdViewerExposedFunctionsKt.getStorage();
    }

    public static ExposedFunction z(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.request(RequestType.POST, (ExecuteAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", g12.b(ExecuteAdViewerRequest.class)));
    }

    @Override // com.unity3d.services.core.di.IServiceComponent
    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }

    public final Map<String, lm0> invoke(String str, String str2, String str3, final AdObject adObject) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        adObject.getClass();
        final String strM30constructorimpl = AdData.m30constructorimpl(str);
        final String strM52constructorimpl = ImpressionConfig.m52constructorimpl(str3);
        final String strM37constructorimpl = AdDataRefreshToken.m37constructorimpl(str2);
        return dc1.l(xx2.a(ExposedFunctionLocation.GET_AD_CONTEXT, new lm0() { // from class: yq0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.v(this.a, strM30constructorimpl, strM52constructorimpl, strM37constructorimpl, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.GET_CONNECTION_TYPE, new lm0() { // from class: ar0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.C(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.GET_DEVICE_VOLUME, new lm0() { // from class: mr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.V(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.GET_DEVICE_MAX_VOLUME, new lm0() { // from class: yr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.J(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.GET_SCREEN_HEIGHT, new lm0() { // from class: ks0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.s(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.GET_SCREEN_WIDTH, new lm0() { // from class: ps0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.B(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.GET_BLACK_PIXEL_PERCENTAGE, new lm0() { // from class: rs0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.F(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.CAPTURE_SCREENSHOT, new lm0() { // from class: ss0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.W(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.OPEN_URL, new lm0() { // from class: ts0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.Y(adObject, this);
            }
        }), xx2.a(ExposedFunctionLocation.SET_ORIENTATION, new lm0() { // from class: us0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.Q(adObject);
            }
        }), xx2.a(ExposedFunctionLocation.SEND_OPERATIVE_EVENT, new lm0() { // from class: jr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.f(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.STORAGE_WRITE, new lm0() { // from class: ur0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.H();
            }
        }), xx2.a(ExposedFunctionLocation.STORAGE_READ, new lm0() { // from class: fs0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.m();
            }
        }), xx2.a(ExposedFunctionLocation.STORAGE_DELETE, new lm0() { // from class: qs0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.p();
            }
        }), xx2.a(ExposedFunctionLocation.STORAGE_CLEAR, new lm0() { // from class: vs0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.g();
            }
        }), xx2.a(ExposedFunctionLocation.STORAGE_GET_KEYS, new lm0() { // from class: ws0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.N();
            }
        }), xx2.a(ExposedFunctionLocation.STORAGE_GET, new lm0() { // from class: xs0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.y();
            }
        }), xx2.a(ExposedFunctionLocation.STORAGE_SET, new lm0() { // from class: ys0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.r();
            }
        }), xx2.a(ExposedFunctionLocation.GET_PRIVACY_FSM, new lm0() { // from class: zs0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.o(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.SET_PRIVACY_FSM, new lm0() { // from class: zq0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.T(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.GET_PRIVACY, new lm0() { // from class: br0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.h(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.SET_PRIVACY, new lm0() { // from class: cr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.x(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.GET_ALLOWED_PII, new lm0() { // from class: dr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.R(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.SET_ALLOWED_PII, new lm0() { // from class: er0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.O(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.GET_SESSION_TOKEN, new lm0() { // from class: fr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.A(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.MARK_CAMPAIGN_STATE_SHOWN, new lm0() { // from class: gr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.k(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.REFRESH_AD_DATA, new lm0() { // from class: hr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.b0(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.SEND_AD_VIEWER_REQUEST, new lm0() { // from class: ir0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.q(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.UPDATE_CAMPAIGN_STATE, new lm0() { // from class: kr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.l(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.UPDATE_TRACKING_TOKEN, new lm0() { // from class: lr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.b(adObject);
            }
        }), xx2.a(ExposedFunctionLocation.SEND_PRIVACY_UPDATE_REQUEST, new lm0() { // from class: nr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.a0(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.SEND_DIAGNOSTIC_EVENT, new lm0() { // from class: or0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.t(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.INCREMENT_BANNER_IMPRESSION_COUNT, new lm0() { // from class: pr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.P(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.DOWNLOAD, new lm0() { // from class: qr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.d(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.DOWNLOAD_WITH_PROGRESS, new lm0() { // from class: rr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.i(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.IS_FILE_CACHED, new lm0() { // from class: sr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.L(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.OM_START_SESSION, new lm0() { // from class: tr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.Z(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.OM_FINISH_SESSION, new lm0() { // from class: vr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.n(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.OM_IMPRESSION, new lm0() { // from class: wr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.U(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.OM_GET_DATA, new lm0() { // from class: xr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.e(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.IS_ATTRIBUTION_AVAILABLE, new lm0() { // from class: zr0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.E(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.ATTRIBUTION_REGISTER_VIEW, new lm0() { // from class: as0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.u(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.ATTRIBUTION_REGISTER_CLICK, new lm0() { // from class: bs0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.X(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_INCREMENT_WINS, new lm0() { // from class: cs0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.K(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_INCREMENT_STARTS, new lm0() { // from class: ds0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.M(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_RESET, new lm0() { // from class: es0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.D(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.LOAD_OFFERWALL_AD, new lm0() { // from class: gs0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.a(this.a, adObject);
            }
        }), xx2.a(ExposedFunctionLocation.SHOW_OFFERWALL_AD, new lm0() { // from class: hs0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.j();
            }
        }), xx2.a(ExposedFunctionLocation.IS_OFFERWALL_AD_READY, new lm0() { // from class: is0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.I(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.REQUEST_GET, new lm0() { // from class: js0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.G(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.REQUEST_POST, new lm0() { // from class: ls0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.z(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.REQUEST_HEAD, new lm0() { // from class: ms0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.w(this.a);
            }
        }), xx2.a(ExposedFunctionLocation.SET_OPPORTUNITY_TTL, new lm0() { // from class: ns0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.S(adObject);
            }
        }), xx2.a(ExposedFunctionLocation.GET_EXTRA, new lm0() { // from class: os0
            @Override // defpackage.lm0
            public final Object invoke() {
                return HandleInvocationsFromAdViewer.c(this.a, adObject);
            }
        }));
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
