package com.unity3d.ads.core.domain.adload;

import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AdRefresh;
import com.unity3d.ads.core.domain.CacheAssets;
import com.unity3d.ads.core.domain.CacheAssetsEvent;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import defpackage.es2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xz0;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.CampaignMetadataOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidWebViewLessLoadStrategy implements WebViewLessLoadStrategy {
    private final AdRefresh adRefresh;
    private final AdRepository adRepository;
    private final CacheAssets cacheAssets;
    private final CampaignRepository campaignRepository;
    private final SessionRepository sessionRepository;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.adload.AndroidWebViewLessLoadStrategy", f = "AndroidWebViewLessLoadStrategy.kt", l = {51, 58}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.adload.AndroidWebViewLessLoadStrategy$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewLessLoadStrategy.this.invoke(null, null, null, null, null, null, null, false, this);
        }
    }

    public AndroidWebViewLessLoadStrategy(AdRepository adRepository, CampaignRepository campaignRepository, CacheAssets cacheAssets, AdRefresh adRefresh, SessionRepository sessionRepository) {
        adRepository.getClass();
        campaignRepository.getClass();
        cacheAssets.getClass();
        adRefresh.getClass();
        sessionRepository.getClass();
        this.adRepository = adRepository;
        this.campaignRepository = campaignRepository;
        this.cacheAssets = cacheAssets;
        this.adRefresh = adRefresh;
        this.sessionRepository = sessionRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.unity3d.ads.core.domain.adload.WebViewLessLoadStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(o20 o20Var, String str, UnityAdsLoadOptions unityAdsLoadOptions, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, String str2, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, boolean z, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        String str3;
        UnityAdsLoadOptions unityAdsLoadOptions2;
        boolean z2;
        AdObject adObject;
        ByteString byteString2;
        String message;
        boolean z3;
        AdObject adObject2;
        UnityAdsLoadOptions unityAdsLoadOptions3;
        ByteString byteString3;
        String str4;
        String objectId;
        JSONObject data;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objInvoke = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(objInvoke);
            ByteString trackingToken = adResponse.getTrackingToken();
            trackingToken.getClass();
            str3 = str2;
            AdObject adObject3 = new AdObject(o20Var, byteString, str3, trackingToken, false, null, null, null, unityAdsLoadOptions, z, diagnosticAdType, null, null, null, null, null, new AdObject.WebViewLessLoadingRequiredData(str, adResponse, null, 4, null), 63728, null);
            CacheAssets cacheAssets = this.cacheAssets;
            List<CampaignMetadataOuterClass.CampaignAsset> assetsToCacheList = adResponse.getCampaignMetadata().getAssetsToCacheList();
            assetsToCacheList.getClass();
            unityAdsLoadOptions2 = unityAdsLoadOptions;
            anonymousClass1.L$0 = unityAdsLoadOptions2;
            anonymousClass1.L$1 = byteString;
            anonymousClass1.L$2 = str3;
            anonymousClass1.L$3 = adObject3;
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 1;
            objInvoke = cacheAssets.invoke(adObject3, assetsToCacheList, anonymousClass1);
            if (objInvoke != objF) {
                z2 = z;
                adObject = adObject3;
                byteString2 = byteString;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = anonymousClass1.Z$0;
            adObject2 = (AdObject) anonymousClass1.L$3;
            str4 = (String) anonymousClass1.L$2;
            byteString3 = (ByteString) anonymousClass1.L$1;
            unityAdsLoadOptions3 = (UnityAdsLoadOptions) anonymousClass1.L$0;
            n32.b(objInvoke);
            objectId = unityAdsLoadOptions3.getObjectId();
            if ((objectId != null || es2.f0(objectId)) && (data = unityAdsLoadOptions3.getData()) != null && !data.has(LegacyLoadUseCase.KEY_AD_MARKUP)) {
                this.adRepository.enqueueOpportunityForPlacement(str4, byteString3);
            }
            if (z3) {
                this.sessionRepository.incrementTokenWinsCount();
            }
            return new LoadResult.Success(adObject2);
        }
        z2 = anonymousClass1.Z$0;
        adObject = (AdObject) anonymousClass1.L$3;
        String str5 = (String) anonymousClass1.L$2;
        byteString2 = (ByteString) anonymousClass1.L$1;
        UnityAdsLoadOptions unityAdsLoadOptions4 = (UnityAdsLoadOptions) anonymousClass1.L$0;
        n32.b(objInvoke);
        str3 = str5;
        unityAdsLoadOptions2 = unityAdsLoadOptions4;
        CacheAssetsEvent cacheAssetsEvent = (CacheAssetsEvent) objInvoke;
        if (!(cacheAssetsEvent instanceof CacheAssetsEvent.Success)) {
            ErrorOuterClass.PublicErrorCode publicErrorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM;
            CacheAssetsEvent.Failure failure = cacheAssetsEvent instanceof CacheAssetsEvent.Failure ? (CacheAssetsEvent.Failure) cacheAssetsEvent : null;
            if (failure == null || (message = failure.getMessage()) == null) {
                message = "";
            }
            return new LoadResult.Failure(publicErrorCode, null, null, message, null, null, 54, null);
        }
        this.campaignRepository.setLoadTimestamp(byteString2);
        this.adRepository.addAd(byteString2, adObject);
        AdRefresh adRefresh = this.adRefresh;
        anonymousClass1.L$0 = unityAdsLoadOptions2;
        anonymousClass1.L$1 = byteString2;
        anonymousClass1.L$2 = str3;
        anonymousClass1.L$3 = adObject;
        anonymousClass1.Z$0 = z2;
        anonymousClass1.label = 2;
        if (adRefresh.invoke(adObject, anonymousClass1) != objF) {
            z3 = z2;
            adObject2 = adObject;
            unityAdsLoadOptions3 = unityAdsLoadOptions2;
            byteString3 = byteString2;
            str4 = str3;
            objectId = unityAdsLoadOptions3.getObjectId();
            if (objectId != null) {
                this.adRepository.enqueueOpportunityForPlacement(str4, byteString3);
            } else {
                this.adRepository.enqueueOpportunityForPlacement(str4, byteString3);
            }
            if (z3) {
            }
            return new LoadResult.Success(adObject2);
        }
        return objF;
    }
}
