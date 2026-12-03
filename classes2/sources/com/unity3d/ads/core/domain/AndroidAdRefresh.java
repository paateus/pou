package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.data.model.AdRefreshState;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.domain.CacheAssetsEvent;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.bo;
import defpackage.d50;
import defpackage.f82;
import defpackage.j03;
import defpackage.kg1;
import defpackage.lt2;
import defpackage.m20;
import defpackage.mh0;
import defpackage.n32;
import defpackage.nh0;
import defpackage.o20;
import defpackage.o50;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.s10;
import defpackage.s80;
import defpackage.t50;
import defpackage.u80;
import defpackage.vj2;
import defpackage.xz0;
import gatewayprotocol.v1.AdDataRefreshResponseOuterClass;
import gatewayprotocol.v1.AdResponseKt;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.CampaignMetadataOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidAdRefresh implements AdRefresh {
    private static final Companion Companion = new Companion(null);
    private static final Set<AdObjectState> NON_UPDATABLE_STATES = vj2.g(AdObjectState.SHOWING, AdObjectState.COMPLETED, AdObjectState.EXPIRED);
    private final AdRepository adRepository;
    private final CacheAssets cacheAssets;
    private final Refresh refresh;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3", f = "AndroidAdRefresh.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3, reason: invalid class name */
    public static final class AnonymousClass3 extends lt2 implements bn0 {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ o20 $refreshScope;
        int label;
        final /* synthetic */ AndroidAdRefresh this$0;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @r40(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3$1", f = "AndroidAdRefresh.kt", l = {Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends lt2 implements bn0 {
            final /* synthetic */ AdObject $adObject;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AndroidAdRefresh this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AdObject adObject, AndroidAdRefresh androidAdRefresh, r10 r10Var) {
                super(2, r10Var);
                this.$adObject = adObject;
                this.this$0 = androidAdRefresh;
            }

            @Override // defpackage.ok
            public final r10 create(Object obj, r10 r10Var) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$adObject, this.this$0, r10Var);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // defpackage.bn0
            public final Object invoke(o20 o20Var, r10 r10Var) {
                return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objF = xz0.f();
                int i = this.label;
                if (i == 0) {
                    n32.b(obj);
                    o20 o20Var = (o20) this.L$0;
                    o50 o50VarB = bo.b(o20Var, null, null, new AndroidAdRefresh$invoke$3$1$showing$1(this.$adObject, null), 3, null);
                    o50 o50VarB2 = bo.b(o20Var, null, null, new AndroidAdRefresh$invoke$3$1$refreshTask$1(this.this$0, this.$adObject, null), 3, null);
                    AdObject adObject = this.$adObject;
                    f82 f82Var = new f82(getContext());
                    f82Var.e(o50VarB.g(), new AndroidAdRefresh$invoke$3$1$1$1(o50VarB2, adObject, null));
                    f82Var.e(o50VarB2.g(), new AndroidAdRefresh$invoke$3$1$1$2(o50VarB, null));
                    this.label = 1;
                    if (f82Var.o(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj);
                }
                return j03.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(o20 o20Var, AdObject adObject, AndroidAdRefresh androidAdRefresh, r10 r10Var) {
            super(2, r10Var);
            this.$refreshScope = o20Var;
            this.$adObject = adObject;
            this.this$0 = androidAdRefresh;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass3(this.$refreshScope, this.$adObject, this.this$0, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(String str, r10 r10Var) {
            return ((AnonymousClass3) create(str, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            bo.d(this.$refreshScope, null, null, new AnonymousClass1(this.$adObject, this.this$0, null), 3, null);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidAdRefresh", f = "AndroidAdRefresh.kt", l = {Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED_VALUE, 79, 95}, m = "performRefresh")
    /* renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$performRefresh$1, reason: invalid class name */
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
            return AndroidAdRefresh.this.performRefresh(null, this);
        }
    }

    public AndroidAdRefresh(AdRepository adRepository, CacheAssets cacheAssets, Refresh refresh) {
        adRepository.getClass();
        cacheAssets.getClass();
        refresh.getClass();
        this.adRepository = adRepository;
        this.cacheAssets = cacheAssets;
        this.refresh = refresh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canUpdateRefreshData(AdObjectState adObjectState) {
        return !NON_UPDATABLE_STATES.contains(adObjectState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object performRefresh(ByteString byteString, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData;
        AdResponseOuterClass.AdResponse adResponse;
        ByteString adDataRefreshToken;
        AdObject adObject;
        AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData2;
        AdObject adObject2;
        AdDataRefreshResponseOuterClass.AdDataRefreshResponse adDataRefreshResponse;
        AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData3;
        AdDataRefreshResponseOuterClass.AdDataRefreshResponse adDataRefreshResponse2;
        AdObject adObject3;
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
            AdObject ad = this.adRepository.getAd(byteString);
            if (ad == null) {
                i62.a("No adObject for opportunityId: ", byteString);
                return null;
            }
            webViewLessLoadingRequiredData = ad.getWebViewLessLoadingRequiredData();
            if (webViewLessLoadingRequiredData == null || (adResponse = webViewLessLoadingRequiredData.getAdResponse()) == null) {
                return j03.a;
            }
            adDataRefreshToken = adResponse.getAdDataRefreshToken();
            if (adDataRefreshToken == null) {
                return j03.a;
            }
            if (adDataRefreshToken.isEmpty()) {
                return j03.a;
            }
            s80.a aVar = s80.b;
            long jS = u80.s(adResponse.getCampaignMetadata().getAdDataRefreshDelayMs(), w80.d);
            anonymousClass1.L$0 = byteString;
            anonymousClass1.L$1 = ad;
            anonymousClass1.L$2 = webViewLessLoadingRequiredData;
            anonymousClass1.L$3 = adDataRefreshToken;
            anonymousClass1.label = 1;
            if (t50.b(jS, anonymousClass1) != objF) {
                adObject = ad;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                webViewLessLoadingRequiredData2 = (AdObject.WebViewLessLoadingRequiredData) anonymousClass1.L$1;
                adObject2 = (AdObject) anonymousClass1.L$0;
                n32.b(objInvoke);
                adDataRefreshResponse = (AdDataRefreshResponseOuterClass.AdDataRefreshResponse) objInvoke;
                if (!adDataRefreshResponse.hasError()) {
                    webViewLessLoadingRequiredData2.setAdRefreshState(adDataRefreshResponse.getError().getErrorCode() == ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NO_FILL ? AdRefreshState.REUSE_NO_FILL : AdRefreshState.REUSE_ERROR);
                    return j03.a;
                }
                if (!adDataRefreshResponse.hasCampaignMetadata() || adDataRefreshResponse.getCampaignMetadata().getAssetsToCacheList().isEmpty()) {
                    webViewLessLoadingRequiredData2.setAdRefreshState(AdRefreshState.REUSE_NO_FILL);
                    return j03.a;
                }
                CacheAssets cacheAssets = this.cacheAssets;
                List<CampaignMetadataOuterClass.CampaignAsset> assetsToCacheList = adDataRefreshResponse.getCampaignMetadata().getAssetsToCacheList();
                assetsToCacheList.getClass();
                anonymousClass1.L$0 = adObject2;
                anonymousClass1.L$1 = webViewLessLoadingRequiredData2;
                anonymousClass1.L$2 = adDataRefreshResponse;
                anonymousClass1.label = 3;
                Object objInvoke2 = cacheAssets.invoke(adObject2, assetsToCacheList, anonymousClass1);
                if (objInvoke2 != objF) {
                    webViewLessLoadingRequiredData3 = webViewLessLoadingRequiredData2;
                    adDataRefreshResponse2 = adDataRefreshResponse;
                    objInvoke = objInvoke2;
                    adObject3 = adObject2;
                    if (((CacheAssetsEvent) objInvoke) instanceof CacheAssetsEvent.Success) {
                    }
                    return j03.a;
                }
                return objF;
            }
            if (i2 != 3) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            adDataRefreshResponse2 = (AdDataRefreshResponseOuterClass.AdDataRefreshResponse) anonymousClass1.L$2;
            webViewLessLoadingRequiredData3 = (AdObject.WebViewLessLoadingRequiredData) anonymousClass1.L$1;
            adObject3 = (AdObject) anonymousClass1.L$0;
            n32.b(objInvoke);
            if (((CacheAssetsEvent) objInvoke) instanceof CacheAssetsEvent.Success) {
                AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData4 = adObject3.getWebViewLessLoadingRequiredData();
                if (webViewLessLoadingRequiredData4 != null) {
                    webViewLessLoadingRequiredData4.setAdRefreshState(AdRefreshState.REUSE_ERROR);
                }
            } else if (canUpdateRefreshData((AdObjectState) adObject3.getState().getValue())) {
                webViewLessLoadingRequiredData3.setAdRefreshState(AdRefreshState.REUSE_RELOADED);
                ByteString trackingToken = adDataRefreshResponse2.getTrackingToken();
                trackingToken.getClass();
                adObject3.setTrackingToken(trackingToken);
                AdResponseOuterClass.AdResponse adResponse2 = webViewLessLoadingRequiredData3.getAdResponse();
                AdResponseKt.Dsl.Companion companion = AdResponseKt.Dsl.Companion;
                AdResponseOuterClass.AdResponse.Builder builder = adResponse2.toBuilder();
                builder.getClass();
                AdResponseKt.Dsl dsl_create = companion._create(builder);
                ByteString adData = adDataRefreshResponse2.getAdData();
                adData.getClass();
                dsl_create.setAdData(adData);
                ByteString adDataRefreshToken2 = adDataRefreshResponse2.getAdDataRefreshToken();
                adDataRefreshToken2.getClass();
                dsl_create.setAdDataRefreshToken(adDataRefreshToken2);
                ByteString trackingToken2 = adDataRefreshResponse2.getTrackingToken();
                trackingToken2.getClass();
                dsl_create.setTrackingToken(trackingToken2);
                CampaignMetadataOuterClass.CampaignMetadata campaignMetadata = adDataRefreshResponse2.getCampaignMetadata();
                campaignMetadata.getClass();
                dsl_create.setCampaignMetadata(campaignMetadata);
                webViewLessLoadingRequiredData3.setAdResponse(dsl_create._build());
            }
            return j03.a;
        }
        ByteString byteString2 = (ByteString) anonymousClass1.L$3;
        webViewLessLoadingRequiredData = (AdObject.WebViewLessLoadingRequiredData) anonymousClass1.L$2;
        adObject = (AdObject) anonymousClass1.L$1;
        ByteString byteString3 = (ByteString) anonymousClass1.L$0;
        n32.b(objInvoke);
        adDataRefreshToken = byteString2;
        byteString = byteString3;
        if (!canUpdateRefreshData((AdObjectState) adObject.getState().getValue())) {
            return j03.a;
        }
        Refresh refresh = this.refresh;
        anonymousClass1.L$0 = adObject;
        anonymousClass1.L$1 = webViewLessLoadingRequiredData;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.label = 2;
        objInvoke = refresh.invoke(byteString, adDataRefreshToken, anonymousClass1);
        if (objInvoke != objF) {
            webViewLessLoadingRequiredData2 = webViewLessLoadingRequiredData;
            adObject2 = adObject;
            adDataRefreshResponse = (AdDataRefreshResponseOuterClass.AdDataRefreshResponse) objInvoke;
            if (!adDataRefreshResponse.hasError()) {
            }
        }
        return objF;
    }

    @Override // com.unity3d.ads.core.domain.AdRefresh
    public Object invoke(AdObject adObject, r10 r10Var) {
        o20 o20VarA = p20.a(adObject.getAdScope().getCoroutineContext().plus(new m20("Ad_Refresh")));
        final kg1 broadcastEventChannel = AdPlayer.Companion.getBroadcastEventChannel();
        final String str = "AD_REFRESH";
        rh0.x(rh0.C(new mh0() { // from class: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$$inlined$filter$1

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements nh0 {
                final /* synthetic */ nh0 $this_unsafeFlow;
                final /* synthetic */ String receiver$inlined;

                @r40(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$$inlined$filter$1$2", f = "AndroidAdRefresh.kt", l = {50}, m = "emit")
                /* renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends s10 {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(r10 r10Var) {
                        super(r10Var);
                    }

                    @Override // defpackage.ok
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(nh0 nh0Var, String str) {
                    this.$this_unsafeFlow = nh0Var;
                    this.receiver$inlined = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.nh0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, r10 r10Var) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (r10Var instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) r10Var;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(r10Var);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = xz0.f();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        n32.b(obj2);
                        nh0 nh0Var = this.$this_unsafeFlow;
                        if (this.receiver$inlined.equals(obj)) {
                            anonymousClass1.label = 1;
                            if (nh0Var.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        n32.b(obj2);
                    }
                    return j03.a;
                }
            }

            @Override // defpackage.mh0
            public Object collect(nh0 nh0Var, r10 r10Var2) {
                Object objCollect = broadcastEventChannel.collect(new AnonymousClass2(nh0Var, str), r10Var2);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        }, new AnonymousClass3(o20VarA, adObject, this, null)), o20VarA);
        return j03.a;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final Set<AdObjectState> getNON_UPDATABLE_STATES() {
            return AndroidAdRefresh.NON_UPDATABLE_STATES;
        }

        private Companion() {
        }
    }
}
