package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AdPlayerScope;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.WebViewConfiguration;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy;
import com.unity3d.ads.core.domain.adload.WebViewLessLoadStrategy;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.bw2;
import defpackage.e12;
import defpackage.fn;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.s80;
import defpackage.xz0;
import defpackage.yv2;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.AllowedPiiOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.OperativeEventErrorDataKt;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidHandleGatewayAdResponse implements HandleGatewayAdResponse {
    private final AdPlayerScope adPlayerScope;
    private final AdRepository adRepository;
    private final CacheWebViewAssets cacheWebViewAssets;
    private final CampaignRepository campaignRepository;
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetAdPlayer getAdPlayer;
    private final HandleInvocationsFromAdViewer getHandleInvocationsFromAdViewer;
    private final GetLatestWebViewConfiguration getLatestWebViewConfiguration;
    private final GetOperativeEventApi getOperativeEventApi;
    private final GetWebViewBridgeUseCase getWebViewBridge;
    private final AndroidGetWebViewContainerUseCase getWebViewContainerUseCase;
    private final PreShowWebViewStrategy preShowStrategy;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final WebViewLessLoadStrategy webViewLessLoadStrategy;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", l = {371, 377}, m = "cleanup")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$cleanup$1, reason: invalid class name */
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
            return AndroidHandleGatewayAdResponse.this.cleanup(null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", l = {Sdk.SDKError.Reason.INVALID_CTA_URL_VALUE, Sdk.SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE, 152, 185, 229, 287, 288, 300, 331, 337}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00981 extends s10 {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C00981(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.invoke(null, null, null, null, null, null, false, false, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2", f = "AndroidHandleGatewayAdResponse.kt", l = {Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ o20 $adScope;
        final /* synthetic */ AdObject $eagerAdObject;
        final /* synthetic */ bn0 $loadWebView;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        final /* synthetic */ String $webViewUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, o20 o20Var, bn0 bn0Var, r10 r10Var) {
            super(2, r10Var);
            this.$eagerAdObject = adObject;
            this.$webViewUrl = str;
            this.$response = adResponse;
            this.$adScope = o20Var;
            this.$loadWebView = bn0Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass2(this.$eagerAdObject, this.$webViewUrl, this.$response, this.$adScope, this.$loadWebView, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                PreShowWebViewStrategy preShowWebViewStrategy = AndroidHandleGatewayAdResponse.this.preShowStrategy;
                AdObject adObject = this.$eagerAdObject;
                String str = this.$webViewUrl;
                AdResponseOuterClass.AdResponse adResponse = this.$response;
                o20 o20Var = this.$adScope;
                bn0 bn0Var = this.$loadWebView;
                this.label = 1;
                if (preShowWebViewStrategy.onLoadSuccess(adObject, str, adResponse, o20Var, bn0Var, this) == objF) {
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

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$3", f = "AndroidHandleGatewayAdResponse.kt", l = {295}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$3, reason: invalid class name */
    public static final class AnonymousClass3 extends lt2 implements bn0 {
        final /* synthetic */ e12 $adPlayer;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(e12 e12Var, r10 r10Var) {
            super(2, r10Var);
            this.$adPlayer = e12Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$adPlayer, r10Var);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // defpackage.bn0
        public final Object invoke(AllowedPiiOuterClass.AllowedPii allowedPii, r10 r10Var) {
            return ((AnonymousClass3) create(allowedPii, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                AllowedPiiOuterClass.AllowedPii allowedPii = (AllowedPiiOuterClass.AllowedPii) this.L$0;
                AdPlayer adPlayer = (AdPlayer) this.$adPlayer.a;
                byte[] byteArray = allowedPii.toByteArray();
                byteArray.getClass();
                this.label = 1;
                if (adPlayer.onAllowedPiiChange(byteArray, this) == objF) {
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

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$4", f = "AndroidHandleGatewayAdResponse.kt", l = {Sdk.SDKError.Reason.MRAID_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$4, reason: invalid class name */
    public static final class AnonymousClass4 extends lt2 implements bn0 {
        final /* synthetic */ e12 $adPlayer;
        final /* synthetic */ LoadEvent $loadEvent;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        final /* synthetic */ AdObject $tmpAdObject;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(AdObject adObject, LoadEvent loadEvent, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, e12 e12Var, r10 r10Var) {
            super(2, r10Var);
            this.$tmpAdObject = adObject;
            this.$loadEvent = loadEvent;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = e12Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass4(this.$tmpAdObject, this.$loadEvent, this.$opportunityId, this.$response, this.$adPlayer, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass4) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
        
            if (r3.cleanup(r4, r5, r6, r7, r9) == r0) goto L15;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                PreShowWebViewStrategy preShowWebViewStrategy = AndroidHandleGatewayAdResponse.this.preShowStrategy;
                AdObject adObject = this.$tmpAdObject;
                this.label = 1;
                if (preShowWebViewStrategy.onShowComplete(adObject, this) != objF) {
                }
                return objF;
            }
            if (i != 1) {
                if (i == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = AndroidHandleGatewayAdResponse.this;
            Error error = new Error(((LoadEvent.Error) this.$loadEvent).getMessage());
            ByteString byteString = this.$opportunityId;
            AdResponseOuterClass.AdResponse adResponse = this.$response;
            AdPlayer adPlayer = (AdPlayer) this.$adPlayer.a;
            this.label = 2;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$5", f = "AndroidHandleGatewayAdResponse.kt", l = {Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$5, reason: invalid class name */
    public static final class AnonymousClass5 extends lt2 implements bn0 {
        final /* synthetic */ WebViewConfiguration $webviewConfiguration;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(WebViewConfiguration webViewConfiguration, r10 r10Var) {
            super(2, r10Var);
            this.$webviewConfiguration = webViewConfiguration;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass5(this.$webviewConfiguration, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass5) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                CacheWebViewAssets cacheWebViewAssets = AndroidHandleGatewayAdResponse.this.cacheWebViewAssets;
                WebViewConfiguration webViewConfiguration = this.$webviewConfiguration;
                this.label = 1;
                if (cacheWebViewAssets.invoke(webViewConfiguration, true, this) == objF) {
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

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$6", f = "AndroidHandleGatewayAdResponse.kt", l = {332, 333}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$6, reason: invalid class name */
    public static final class AnonymousClass6 extends lt2 implements bn0 {
        final /* synthetic */ e12 $adPlayer;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ e12 $preShowAdObject;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        final /* synthetic */ CancellationException $t;
        int label;
        final /* synthetic */ AndroidHandleGatewayAdResponse this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(e12 e12Var, AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse, CancellationException cancellationException, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, e12 e12Var2, r10 r10Var) {
            super(2, r10Var);
            this.$preShowAdObject = e12Var;
            this.this$0 = androidHandleGatewayAdResponse;
            this.$t = cancellationException;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = e12Var2;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass6(this.$preShowAdObject, this.this$0, this.$t, this.$opportunityId, this.$response, this.$adPlayer, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass6) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
        
            if (r3.cleanup(r4, r5, r6, r7, r9) == r0) goto L17;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                AdObject adObject = (AdObject) this.$preShowAdObject.a;
                if (adObject != null) {
                    PreShowWebViewStrategy preShowWebViewStrategy = this.this$0.preShowStrategy;
                    this.label = 1;
                    if (preShowWebViewStrategy.onShowComplete(adObject, this) != objF) {
                    }
                    return objF;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = this.this$0;
            CancellationException cancellationException = this.$t;
            ByteString byteString = this.$opportunityId;
            AdResponseOuterClass.AdResponse adResponse = this.$response;
            AdPlayer adPlayer = (AdPlayer) this.$adPlayer.a;
            this.label = 2;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$7", f = "AndroidHandleGatewayAdResponse.kt", l = {338, 339}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$7, reason: invalid class name */
    public static final class AnonymousClass7 extends lt2 implements bn0 {
        final /* synthetic */ e12 $adPlayer;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ e12 $preShowAdObject;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        final /* synthetic */ Throwable $t;
        int label;
        final /* synthetic */ AndroidHandleGatewayAdResponse this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(e12 e12Var, AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse, Throwable th, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, e12 e12Var2, r10 r10Var) {
            super(2, r10Var);
            this.$preShowAdObject = e12Var;
            this.this$0 = androidHandleGatewayAdResponse;
            this.$t = th;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = e12Var2;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass7(this.$preShowAdObject, this.this$0, this.$t, this.$opportunityId, this.$response, this.$adPlayer, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass7) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
        
            if (r3.cleanup(r4, r5, r6, r7, r9) == r0) goto L17;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                AdObject adObject = (AdObject) this.$preShowAdObject.a;
                if (adObject != null) {
                    PreShowWebViewStrategy preShowWebViewStrategy = this.this$0.preShowStrategy;
                    this.label = 1;
                    if (preShowWebViewStrategy.onShowComplete(adObject, this) != objF) {
                    }
                    return objF;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = this.this$0;
            Throwable th = this.$t;
            ByteString byteString = this.$opportunityId;
            AdResponseOuterClass.AdResponse adResponse = this.$response;
            AdPlayer adPlayer = (AdPlayer) this.$adPlayer.a;
            this.label = 2;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", l = {347}, m = "loadUrl")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$loadUrl$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00991 extends s10 {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00991(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.loadUrl(null, null, null, this);
        }
    }

    public AndroidHandleGatewayAdResponse(AdRepository adRepository, AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase, GetWebViewBridgeUseCase getWebViewBridgeUseCase, DeviceInfoRepository deviceInfoRepository, HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, CampaignRepository campaignRepository, SendDiagnosticEvent sendDiagnosticEvent, GetOperativeEventApi getOperativeEventApi, GetLatestWebViewConfiguration getLatestWebViewConfiguration, AdPlayerScope adPlayerScope, GetAdPlayer getAdPlayer, CacheWebViewAssets cacheWebViewAssets, WebViewLessLoadStrategy webViewLessLoadStrategy, SessionRepository sessionRepository, PreShowWebViewStrategy preShowWebViewStrategy) {
        adRepository.getClass();
        androidGetWebViewContainerUseCase.getClass();
        getWebViewBridgeUseCase.getClass();
        deviceInfoRepository.getClass();
        handleInvocationsFromAdViewer.getClass();
        campaignRepository.getClass();
        sendDiagnosticEvent.getClass();
        getOperativeEventApi.getClass();
        getLatestWebViewConfiguration.getClass();
        adPlayerScope.getClass();
        getAdPlayer.getClass();
        cacheWebViewAssets.getClass();
        webViewLessLoadStrategy.getClass();
        sessionRepository.getClass();
        preShowWebViewStrategy.getClass();
        this.adRepository = adRepository;
        this.getWebViewContainerUseCase = androidGetWebViewContainerUseCase;
        this.getWebViewBridge = getWebViewBridgeUseCase;
        this.deviceInfoRepository = deviceInfoRepository;
        this.getHandleInvocationsFromAdViewer = handleInvocationsFromAdViewer;
        this.campaignRepository = campaignRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getOperativeEventApi = getOperativeEventApi;
        this.getLatestWebViewConfiguration = getLatestWebViewConfiguration;
        this.adPlayerScope = adPlayerScope;
        this.getAdPlayer = getAdPlayer;
        this.cacheWebViewAssets = cacheWebViewAssets;
        this.webViewLessLoadStrategy = webViewLessLoadStrategy;
        this.sessionRepository = sessionRepository;
        this.preShowStrategy = preShowWebViewStrategy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a2, code lost:
    
        if (r14.destroy(r9) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object cleanup(Throwable th, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, AdPlayer adPlayer, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        String message;
        AdPlayer adPlayer2;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object obj = anonymousClass12.result;
        Object objF = xz0.f();
        int i2 = anonymousClass12.label;
        if (i2 == 0) {
            n32.b(obj);
            OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.Companion;
            OperativeEventRequestOuterClass.OperativeEventErrorData.Builder builderNewBuilder = OperativeEventRequestOuterClass.OperativeEventErrorData.newBuilder();
            builderNewBuilder.getClass();
            OperativeEventErrorDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
            dsl_create.setErrorType(OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_UNSPECIFIED);
            Throwable cause = th.getCause();
            if ((cause == null || (message = cause.getMessage()) == null) && (message = th.getMessage()) == null) {
                message = "";
            }
            dsl_create.setMessage(message);
            OperativeEventRequestOuterClass.OperativeEventErrorData operativeEventErrorData_build = dsl_create._build();
            GetOperativeEventApi getOperativeEventApi = this.getOperativeEventApi;
            OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_LOAD_ERROR;
            ByteString trackingToken = adResponse.getTrackingToken();
            trackingToken.getClass();
            ByteString byteString2 = operativeEventErrorData_build.toByteString();
            byteString2.getClass();
            anonymousClass12.L$0 = adPlayer;
            anonymousClass12.label = 1;
            if (GetOperativeEventApi.invoke$default(getOperativeEventApi, operativeEventType, byteString, trackingToken, byteString2, null, null, anonymousClass12, 48, null) != objF) {
                adPlayer2 = adPlayer;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        adPlayer2 = (AdPlayer) anonymousClass12.L$0;
        n32.b(obj);
        if (adPlayer2 == null) {
            return j03.a;
        }
        anonymousClass12.L$0 = null;
        anonymousClass12.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadUrl(AdObject adObject, String str, WebViewContainer webViewContainer, r10 r10Var) throws Throwable {
        C00991 c00991;
        long jB;
        AdObject adObject2;
        AdObject adObject3;
        long j;
        Object objB;
        AdObject adObject4;
        if (r10Var instanceof C00991) {
            c00991 = (C00991) r10Var;
            int i = c00991.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00991.label = i - Integer.MIN_VALUE;
            } else {
                c00991 = new C00991(r10Var);
            }
        }
        Object obj = c00991.result;
        Object objF = xz0.f();
        int i2 = c00991.label;
        if (i2 == 0) {
            n32.b(obj);
            jB = yv2.a.b();
            try {
                l32.a aVar = l32.b;
                adObject2 = adObject;
                try {
                    c00991.L$0 = adObject2;
                    c00991.J$0 = jB;
                    c00991.label = 1;
                    if (webViewContainer.loadUrl(str, c00991) == objF) {
                        return objF;
                    }
                    adObject3 = adObject2;
                    j = jB;
                } catch (Throwable th) {
                    th = th;
                    l32.a aVar2 = l32.b;
                    objB = l32.b(n32.a(th));
                    adObject4 = adObject2;
                    j = jB;
                    bw2 bw2Var = new bw2(l32.a(objB), yv2.a.f(j), null);
                    Object objJ = ((l32) bw2Var.a()).j();
                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, l32.h(objJ) ? DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FILE_SUCCESS_TIME : DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FILE_FAILURE_TIME, fn.b(s80.R(bw2Var.b(), w80.d)), (Map) null, (Map) null, adObject4, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
                    n32.b(objJ);
                    return j03.a;
                }
            } catch (Throwable th2) {
                th = th2;
                adObject2 = adObject;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = c00991.J$0;
            adObject3 = (AdObject) c00991.L$0;
            try {
                n32.b(obj);
            } catch (Throwable th3) {
                th = th3;
                jB = j;
                adObject2 = adObject3;
                l32.a aVar22 = l32.b;
                objB = l32.b(n32.a(th));
                adObject4 = adObject2;
                j = jB;
                bw2 bw2Var2 = new bw2(l32.a(objB), yv2.a.f(j), null);
                Object objJ2 = ((l32) bw2Var2.a()).j();
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, l32.h(objJ2) ? DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FILE_SUCCESS_TIME : DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FILE_FAILURE_TIME, fn.b(s80.R(bw2Var2.b(), w80.d)), (Map) null, (Map) null, adObject4, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
                n32.b(objJ2);
                return j03.a;
            }
        }
        objB = l32.b(j03.a);
        adObject4 = adObject3;
        bw2 bw2Var22 = new bw2(l32.a(objB), yv2.a.f(j), null);
        Object objJ22 = ((l32) bw2Var22.a()).j();
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, l32.h(objJ22) ? DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FILE_SUCCESS_TIME : DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FILE_FAILURE_TIME, fn.b(s80.R(bw2Var22.b(), w80.d)), (Map) null, (Map) null, adObject4, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
        n32.b(objJ22);
        return j03.a;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00b9: MOVE (r5 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:28:0x00b6 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00c2: MOVE (r5 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:31:0x00c0 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00ba: MOVE (r9 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:28:0x00b6 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00c3: MOVE (r9 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:31:0x00c0 */
    @Override // com.unity3d.ads.core.domain.HandleGatewayAdResponse
    public java.lang.Object invoke(com.unity3d.ads.UnityAdsLoadOptions r48, com.google.protobuf.ByteString r49, gatewayprotocol.v1.AdResponseOuterClass.AdResponse r50, android.content.Context r51, java.lang.String r52, gatewayprotocol.v1.DiagnosticEventRequestOuterClass.DiagnosticAdType r53, boolean r54, boolean r55, defpackage.r10 r56) {
        /*
            Method dump skipped, instructions count: 3480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.invoke(com.unity3d.ads.UnityAdsLoadOptions, com.google.protobuf.ByteString, gatewayprotocol.v1.AdResponseOuterClass$AdResponse, android.content.Context, java.lang.String, gatewayprotocol.v1.DiagnosticEventRequestOuterClass$DiagnosticAdType, boolean, boolean, r10):java.lang.Object");
    }
}
