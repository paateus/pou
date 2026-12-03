package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidShowOptions;
import com.unity3d.ads.core.configuration.GameServerIdReader;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.ShowConfigurationInternal;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.AccelerometerRepository;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy;
import com.unity3d.ads.core.extensions.JSONObjectExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.bq2;
import defpackage.cn0;
import defpackage.e12;
import defpackage.fn;
import defpackage.j03;
import defpackage.lt2;
import defpackage.mh0;
import defpackage.n32;
import defpackage.nh0;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.s10;
import defpackage.xz0;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidShow implements Show {
    private final AccelerometerRepository accelerometerRepository;
    private final AdRepository adRepository;
    private final Context context;
    private final GameServerIdReader gameServerIdReader;
    private final HandleGatewayAdResponse handleGatewayAdResponse;
    private final PreShowWebViewStrategy preShowStrategy;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final ValidateExtrasSize validateExtrasSize;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1", f = "AndroidShow.kt", l = {53, 107}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ UnityAdsShowOptions $showOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ AndroidShow this$0;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @r40(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$4", f = "AndroidShow.kt", l = {}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$4, reason: invalid class name */
        public static final class AnonymousClass4 extends lt2 implements bn0 {
            final /* synthetic */ e12 $ad;
            final /* synthetic */ AdObject $adObject;
            final /* synthetic */ AdPlayer $adPlayer;
            final /* synthetic */ boolean $isFullscreenShow;
            final /* synthetic */ UnityAdsShowOptions $showOptions;
            int label;
            final /* synthetic */ AndroidShow this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(AdPlayer adPlayer, e12 e12Var, AndroidShow androidShow, AdObject adObject, boolean z, UnityAdsShowOptions unityAdsShowOptions, r10 r10Var) {
                super(2, r10Var);
                this.$adPlayer = adPlayer;
                this.$ad = e12Var;
                this.this$0 = androidShow;
                this.$adObject = adObject;
                this.$isFullscreenShow = z;
                this.$showOptions = unityAdsShowOptions;
            }

            @Override // defpackage.ok
            public final r10 create(Object obj, r10 r10Var) {
                return new AnonymousClass4(this.$adPlayer, this.$ad, this.this$0, this.$adObject, this.$isFullscreenShow, this.$showOptions, r10Var);
            }

            @Override // defpackage.bn0
            public final Object invoke(nh0 nh0Var, r10 r10Var) {
                return ((AnonymousClass4) create(nh0Var, r10Var)).invokeSuspend(j03.a);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                JSONObject data;
                xz0.f();
                Map<String, Object> builtInMap = null;
                if (this.label != 0) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                if (!((Boolean) this.$adPlayer.getWebViewContainer().isRenderProcessGone().getValue()).booleanValue()) {
                    AdObject adObject = (AdObject) this.$ad.a;
                    GameServerIdReader gameServerIdReader = this.this$0.gameServerIdReader;
                    Object playerServerId = ((AdObject) this.$ad.a).getPlayerServerId();
                    Object obj2 = gameServerIdReader.getJsonStorage().get(gameServerIdReader.getKey());
                    if (obj2 != null) {
                        boolean z = obj2 instanceof String;
                        Object obj3 = obj2;
                        if (!z) {
                            obj3 = playerServerId;
                        }
                        if (obj3 != null) {
                            playerServerId = obj3;
                        }
                    }
                    if (gameServerIdReader.getJsonStorage().get(gameServerIdReader.getKey()) != null) {
                        gameServerIdReader.getJsonStorage().delete(gameServerIdReader.getKey());
                    }
                    adObject.setPlayerServerId((String) playerServerId);
                    this.$adObject.getState().setValue(AdObjectState.SHOWING);
                    if (this.$isFullscreenShow) {
                        this.this$0.accelerometerRepository.start();
                    }
                    AdPlayer adPlayer = this.$adPlayer;
                    UnityAdsShowOptions unityAdsShowOptions = this.$showOptions;
                    if (unityAdsShowOptions != null && (data = unityAdsShowOptions.getData()) != null) {
                        builtInMap = JSONObjectExtensionsKt.toBuiltInMap(data);
                    }
                    adPlayer.show(new AndroidShowOptions(builtInMap, ((AdObject) this.$ad.a).getPlacementId(), ((AdObject) this.$ad.a).isOfferwallAd(), ((AdObject) this.$ad.a).getOfferwallPlacementName()));
                }
                return j03.a;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @r40(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$5", f = "AndroidShow.kt", l = {101}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$5, reason: invalid class name */
        public static final class AnonymousClass5 extends lt2 implements cn0 {
            final /* synthetic */ e12 $ad;
            final /* synthetic */ AdObject $adObject;
            final /* synthetic */ boolean $isFullscreenShow;
            final /* synthetic */ ByteString $opportunityId;
            int label;
            final /* synthetic */ AndroidShow this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(boolean z, AndroidShow androidShow, AdObject adObject, ByteString byteString, e12 e12Var, r10 r10Var) {
                super(3, r10Var);
                this.$isFullscreenShow = z;
                this.this$0 = androidShow;
                this.$adObject = adObject;
                this.$opportunityId = byteString;
                this.$ad = e12Var;
            }

            @Override // defpackage.cn0
            public final Object invoke(nh0 nh0Var, Throwable th, r10 r10Var) {
                return new AnonymousClass5(this.$isFullscreenShow, this.this$0, this.$adObject, this.$opportunityId, this.$ad, r10Var).invokeSuspend(j03.a);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objF = xz0.f();
                int i = this.label;
                if (i == 0) {
                    n32.b(obj);
                    if (this.$isFullscreenShow) {
                        this.this$0.accelerometerRepository.stop();
                    }
                    this.$adObject.getState().setValue(AdObjectState.COMPLETED);
                    this.this$0.adRepository.removeAd(this.$opportunityId);
                    PreShowWebViewStrategy preShowWebViewStrategy = this.this$0.preShowStrategy;
                    AdObject adObject = (AdObject) this.$ad.a;
                    this.label = 1;
                    if (preShowWebViewStrategy.onShowComplete(adObject, this) == objF) {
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
        @r40(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$6", f = "AndroidShow.kt", l = {Sdk.SDKError.Reason.API_FAILED_STATUS_CODE_VALUE}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$6, reason: invalid class name */
        public static final class AnonymousClass6 extends lt2 implements cn0 {
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            public AnonymousClass6(r10 r10Var) {
                super(3, r10Var);
            }

            @Override // defpackage.cn0
            public final Object invoke(nh0 nh0Var, ShowEvent showEvent, r10 r10Var) {
                AnonymousClass6 anonymousClass6 = new AnonymousClass6(r10Var);
                anonymousClass6.L$0 = nh0Var;
                anonymousClass6.L$1 = showEvent;
                return anonymousClass6.invokeSuspend(j03.a);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                ShowEvent showEvent;
                Object objF = xz0.f();
                int i = this.label;
                if (i == 0) {
                    n32.b(obj);
                    nh0 nh0Var = (nh0) this.L$0;
                    ShowEvent showEvent2 = (ShowEvent) this.L$1;
                    this.L$0 = showEvent2;
                    this.label = 1;
                    if (nh0Var.emit(showEvent2, this) == objF) {
                        return objF;
                    }
                    showEvent = showEvent2;
                } else {
                    if (i != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    showEvent = (ShowEvent) this.L$0;
                    n32.b(obj);
                }
                return fn.a(((showEvent instanceof ShowEvent.Completed) || (showEvent instanceof ShowEvent.Error)) ? false : true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdObject adObject, AndroidShow androidShow, UnityAdsShowOptions unityAdsShowOptions, r10 r10Var) {
            super(2, r10Var);
            this.$adObject = adObject;
            this.this$0 = androidShow;
            this.$showOptions = unityAdsShowOptions;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$adObject, this.this$0, this.$showOptions, r10Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // defpackage.bn0
        public final Object invoke(nh0 nh0Var, r10 r10Var) {
            return ((AnonymousClass1) create(nh0Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:43:0x01a8, code lost:
        
            if (r0.collect(r1, r28) == r10) goto L44;
         */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0135  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x01ae  */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            final nh0 nh0Var;
            e12 e12Var;
            ByteString byteString;
            Object objInvoke;
            ByteString byteString2;
            nh0 nh0Var2;
            ShowConfigurationInternal showConfigurationInternal;
            AdPlayer adPlayer;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                nh0Var = (nh0) this.L$0;
                if (this.$adObject.getOpportunityId().isEmpty()) {
                    kn.a("No opportunityId");
                    return null;
                }
                ByteString opportunityId = this.$adObject.getOpportunityId();
                e12Var = new e12();
                AdObject ad = this.this$0.adRepository.getAd(opportunityId);
                if (ad == null) {
                    t72.a("No ad associated with opportunityId");
                    return null;
                }
                e12Var.a = ad;
                UnityAdsShowOptions unityAdsShowOptions = this.$showOptions;
                if (unityAdsShowOptions != null && (showConfigurationInternal = unityAdsShowOptions.showConfiguration) != null) {
                    this.this$0.validateExtrasSize.invoke(showConfigurationInternal.getExtras(), "show", this.$adObject);
                }
                AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData = ((AdObject) e12Var.a).getWebViewLessLoadingRequiredData();
                if (webViewLessLoadingRequiredData != null) {
                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, "native_webview_less_show_started", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
                    HandleGatewayAdResponse handleGatewayAdResponse = this.this$0.handleGatewayAdResponse;
                    UnityAdsLoadOptions loadOptions = ((AdObject) e12Var.a).getLoadOptions();
                    AdResponseOuterClass.AdResponse adResponse = webViewLessLoadingRequiredData.getAdResponse();
                    Context context = this.this$0.context;
                    String placementId = ((AdObject) e12Var.a).getPlacementId();
                    DiagnosticEventRequestOuterClass.DiagnosticAdType adType = ((AdObject) e12Var.a).getAdType();
                    boolean zIsHeaderBidding = ((AdObject) e12Var.a).isHeaderBidding();
                    this.L$0 = nh0Var;
                    this.L$1 = opportunityId;
                    this.L$2 = e12Var;
                    this.label = 1;
                    objInvoke = handleGatewayAdResponse.invoke(loadOptions, opportunityId, adResponse, context, placementId, adType, zIsHeaderBidding, true, this);
                    if (objInvoke != objF) {
                        byteString2 = opportunityId;
                        nh0Var2 = nh0Var;
                    }
                    return objF;
                }
                byteString = opportunityId;
                e12 e12Var2 = e12Var;
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_STARTED_AD_VIEWER, (Double) null, (Map) null, (Map) null, this.$adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
                adPlayer = ((AdObject) e12Var2.a).getAdPlayer();
                if (adPlayer != null) {
                    t72.a("No adPlayer associated with ad");
                    return null;
                }
                final bq2 bq2VarIsRenderProcessGone = adPlayer.getWebViewContainer().isRenderProcessGone();
                final mh0 mh0Var = new mh0() { // from class: com.unity3d.ads.core.domain.AndroidShow$invoke$1$invokeSuspend$$inlined$filter$1

                    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                    /* renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements nh0 {
                        final /* synthetic */ nh0 $this_unsafeFlow;

                        @r40(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$invokeSuspend$$inlined$filter$1$2", f = "AndroidShow.kt", l = {50}, m = "emit")
                        /* renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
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

                        public AnonymousClass2(nh0 nh0Var) {
                            this.$this_unsafeFlow = nh0Var;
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
                                if (((Boolean) obj).booleanValue()) {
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
                    public Object collect(nh0 nh0Var3, r10 r10Var) {
                        Object objCollect = bq2VarIsRenderProcessGone.collect(new AnonymousClass2(nh0Var3), r10Var);
                        return objCollect == xz0.f() ? objCollect : j03.a;
                    }
                };
                mh0 mh0Var2 = new mh0() { // from class: com.unity3d.ads.core.domain.AndroidShow$invoke$1$invokeSuspend$$inlined$map$1

                    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                    /* renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements nh0 {
                        final /* synthetic */ nh0 $this_unsafeFlow;

                        @r40(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$invokeSuspend$$inlined$map$1$2", f = "AndroidShow.kt", l = {50}, m = "emit")
                        /* renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(nh0 nh0Var) {
                            this.$this_unsafeFlow = nh0Var;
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
                                ((Boolean) obj).getClass();
                                ShowEvent.Error error = new ShowEvent.Error("WebView render process gone during show", 0, "webview_render_process_gone");
                                anonymousClass1.label = 1;
                                if (nh0Var.emit(error, anonymousClass1) == objF) {
                                    return objF;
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
                    public Object collect(nh0 nh0Var3, r10 r10Var) {
                        Object objCollect = mh0Var.collect(new AnonymousClass2(nh0Var3), r10Var);
                        return objCollect == xz0.f() ? objCollect : j03.a;
                    }
                };
                boolean z = ((AdObject) e12Var2.a).getAdType() == DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_FULLSCREEN;
                mh0 mh0VarL = rh0.L(rh0.B(rh0.D(rh0.A(adPlayer.getOnShowEvent(), mh0Var2), new AnonymousClass4(adPlayer, e12Var2, this.this$0, this.$adObject, z, this.$showOptions, null)), new AnonymousClass5(z, this.this$0, this.$adObject, byteString, e12Var2, null)), new AnonymousClass6(null));
                nh0 nh0Var3 = new nh0() { // from class: com.unity3d.ads.core.domain.AndroidShow.invoke.1.7
                    @Override // defpackage.nh0
                    public final Object emit(ShowEvent showEvent, r10 r10Var) {
                        Object objEmit = nh0Var.emit(showEvent, r10Var);
                        return objEmit == xz0.f() ? objEmit : j03.a;
                    }
                };
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
            } else {
                if (i != 1) {
                    if (i == 2) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e12 e12Var3 = (e12) this.L$2;
                byteString2 = (ByteString) this.L$1;
                nh0Var2 = (nh0) this.L$0;
                n32.b(obj);
                e12Var = e12Var3;
                objInvoke = obj;
            }
            if (!(((LoadResult) objInvoke) instanceof LoadResult.Success)) {
                t72.a("Webview less Load - WebView load fail");
                return null;
            }
            AdObject ad2 = this.this$0.adRepository.getAd(byteString2);
            if (ad2 == null) {
                t72.a("Webview less Load - No ad after deferred WebView load");
                return null;
            }
            e12Var.a = ad2;
            byteString = byteString2;
            nh0Var = nh0Var2;
            e12 e12Var22 = e12Var;
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_STARTED_AD_VIEWER, (Double) null, (Map) null, (Map) null, this.$adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
            adPlayer = ((AdObject) e12Var22.a).getAdPlayer();
            if (adPlayer != null) {
            }
        }
    }

    public AndroidShow(Context context, AdRepository adRepository, GameServerIdReader gameServerIdReader, SendDiagnosticEvent sendDiagnosticEvent, ValidateExtrasSize validateExtrasSize, HandleGatewayAdResponse handleGatewayAdResponse, PreShowWebViewStrategy preShowWebViewStrategy, AccelerometerRepository accelerometerRepository) {
        context.getClass();
        adRepository.getClass();
        gameServerIdReader.getClass();
        sendDiagnosticEvent.getClass();
        validateExtrasSize.getClass();
        handleGatewayAdResponse.getClass();
        preShowWebViewStrategy.getClass();
        accelerometerRepository.getClass();
        this.context = context;
        this.adRepository = adRepository;
        this.gameServerIdReader = gameServerIdReader;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.validateExtrasSize = validateExtrasSize;
        this.handleGatewayAdResponse = handleGatewayAdResponse;
        this.preShowStrategy = preShowWebViewStrategy;
        this.accelerometerRepository = accelerometerRepository;
    }

    @Override // com.unity3d.ads.core.domain.Show
    public mh0 invoke(AdObject adObject, UnityAdsShowOptions unityAdsShowOptions) {
        adObject.getClass();
        return rh0.u(new AnonymousClass1(adObject, this, unityAdsShowOptions, null));
    }

    @Override // com.unity3d.ads.core.domain.Show
    public Object terminate(AdObject adObject, r10 r10Var) {
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null) {
            return j03.a;
        }
        Object objDestroy = adPlayer.destroy(r10Var);
        return objDestroy == xz0.f() ? objDestroy : j03.a;
    }
}
