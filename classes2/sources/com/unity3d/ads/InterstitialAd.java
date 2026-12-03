package com.unity3d.ads;

import android.app.Activity;
import android.content.Context;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.data.model.ShowConfigurationInternal;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SafeCallbackInvoke;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.UnityAdsSDK;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.di.ServiceKey;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.bn0;
import defpackage.bo;
import defpackage.d50;
import defpackage.dc1;
import defpackage.g12;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;
import gatewayprotocol.v1.ErrorOuterClass;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class InterstitialAd {
    public static final Companion Companion = new Companion(null);
    private final AdObject adObject;
    private AdExpiredListener<InterstitialAd> onAdExpired;
    private final SafeCallbackInvoke safeCallbackInvoke;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.InterstitialAd$show$1", f = "InterstitialAd.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.InterstitialAd$show$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ ShowConfiguration $configuration;
        final /* synthetic */ Context $context;
        final /* synthetic */ InterstitialShowListener $listener;
        int label;
        final /* synthetic */ InterstitialAd this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShowConfiguration showConfiguration, InterstitialAd interstitialAd, Context context, InterstitialShowListener interstitialShowListener, r10 r10Var) {
            super(2, r10Var);
            this.$configuration = showConfiguration;
            this.this$0 = interstitialAd;
            this.$context = context;
            this.$listener = interstitialShowListener;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass1(this.$configuration, this.this$0, this.$context, this.$listener, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Map<String, String> mapI;
            xz0.f();
            IServiceProvider iServiceProvider = null;
            Object[] objArr = 0;
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            ShowConfiguration showConfiguration = this.$configuration;
            String customRewardString = showConfiguration != null ? showConfiguration.getCustomRewardString() : null;
            ShowConfiguration showConfiguration2 = this.$configuration;
            if (showConfiguration2 == null || (mapI = showConfiguration2.getExtras()) == null) {
                mapI = dc1.i();
            }
            ShowConfigurationInternal showConfigurationInternal = new ShowConfigurationInternal(customRewardString, mapI);
            UnityAdsShowOptions unityAdsShowOptions = new UnityAdsShowOptions();
            unityAdsShowOptions.setObjectId(ProtobufExtensionsKt.toUUID(this.this$0.adObject.getOpportunityId()).toString());
            unityAdsShowOptions.showConfiguration = showConfigurationInternal;
            this.this$0.adObject.setShowConfiguration(this.$configuration);
            AdObject adObject = this.this$0.adObject;
            ShowConfiguration showConfiguration3 = this.$configuration;
            adObject.setPlayerServerId(showConfiguration3 != null ? showConfiguration3.getCustomRewardString() : null);
            ServiceProvider serviceProvider = ServiceProvider.INSTANCE;
            int i = 1;
            CurrentActivityDataSource currentActivityDataSource = (CurrentActivityDataSource) serviceProvider.getRegistry().resolveService(new ServiceKey(null, g12.b(CurrentActivityDataSource.class), 1, null));
            SendDiagnosticEvent sendDiagnosticEvent = (SendDiagnosticEvent) serviceProvider.getRegistry().resolveService(new ServiceKey(null, g12.b(SendDiagnosticEvent.class), 1, null));
            SessionRepository sessionRepository = (SessionRepository) serviceProvider.getRegistry().resolveService(new ServiceKey(null, g12.b(SessionRepository.class), 1, null));
            Activity currentActivity = currentActivityDataSource.getCurrentActivity();
            ShowActivityResolverKt.commitExtras(this.$context, currentActivity, this.$configuration);
            Activity activityResolveEffectiveActivity = ShowActivityResolverKt.resolveEffectiveActivity(this.$context, currentActivity, this.this$0.adObject, sendDiagnosticEvent, sessionRepository);
            this.this$0.adObject.setActivity(activityResolveEffectiveActivity != null ? new WeakReference<>(activityResolveEffectiveActivity) : null);
            UnityAdsSDK unityAdsSDK = new UnityAdsSDK(iServiceProvider, i, objArr == true ? 1 : 0);
            String placementId = this.this$0.adObject.getPlacementId();
            final InterstitialShowListener interstitialShowListener = this.$listener;
            final InterstitialAd interstitialAd = this.this$0;
            unityAdsSDK.show(placementId, unityAdsShowOptions, new Listeners() { // from class: com.unity3d.ads.InterstitialAd.show.1.2

                /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                /* renamed from: com.unity3d.ads.InterstitialAd$show$1$2$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

                    static {
                        int[] iArr = new int[UnityAds.UnityAdsShowError.values().length];
                        try {
                            iArr[UnityAds.UnityAdsShowError.TIMEOUT.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[UnityAds.UnityAdsShowError.EXPIRED.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[UnityAds.UnityAdsShowError.ALREADY_SHOWING.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                        int[] iArr2 = new int[UnityAds.UnityAdsShowCompletionState.values().length];
                        try {
                            iArr2[UnityAds.UnityAdsShowCompletionState.COMPLETED.ordinal()] = 1;
                        } catch (NoSuchFieldError unused4) {
                        }
                        try {
                            iArr2[UnityAds.UnityAdsShowCompletionState.SKIPPED.ordinal()] = 2;
                        } catch (NoSuchFieldError unused5) {
                        }
                        $EnumSwitchMapping$1 = iArr2;
                    }
                }

                @Override // com.unity3d.ads.core.data.model.Listeners
                public void onClick(String str) {
                    str.getClass();
                    InterstitialShowListener interstitialShowListener2 = interstitialShowListener;
                    if (interstitialShowListener2 != null) {
                        interstitialShowListener2.onClicked(interstitialAd);
                    }
                }

                @Override // com.unity3d.ads.core.data.model.Listeners
                public void onComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
                    ShowFinishState showFinishState;
                    str.getClass();
                    unityAdsShowCompletionState.getClass();
                    InterstitialShowListener interstitialShowListener2 = interstitialShowListener;
                    if (interstitialShowListener2 != null) {
                        InterstitialAd interstitialAd2 = interstitialAd;
                        int i2 = WhenMappings.$EnumSwitchMapping$1[unityAdsShowCompletionState.ordinal()];
                        if (i2 == 1) {
                            showFinishState = ShowFinishState.COMPLETED;
                        } else {
                            if (i2 != 2) {
                                iq3.a();
                                return;
                            }
                            showFinishState = ShowFinishState.SKIPPED;
                        }
                        interstitialShowListener2.onCompleted(interstitialAd2, showFinishState);
                    }
                }

                @Override // com.unity3d.ads.core.data.model.Listeners
                public void onError(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
                    str.getClass();
                    unityAdsShowError.getClass();
                    str2.getClass();
                    int i2 = WhenMappings.$EnumSwitchMapping$0[unityAdsShowError.ordinal()];
                    ErrorOuterClass.PublicErrorCode publicErrorCode = i2 != 1 ? i2 != 2 ? i2 != 3 ? ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_INTERNAL : ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN : ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_EXPIRED : ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT;
                    InterstitialShowListener interstitialShowListener2 = interstitialShowListener;
                    if (interstitialShowListener2 != null) {
                        interstitialShowListener2.onFailed(interstitialAd, new UnityAdsError(publicErrorCode.getNumber(), UnityAdsErrorKt.getShowErrorMsg(publicErrorCode)));
                    }
                }

                @Override // com.unity3d.ads.core.data.model.Listeners
                public void onLeftApplication(String str) {
                    str.getClass();
                }

                @Override // com.unity3d.ads.core.data.model.Listeners
                public void onRewarded(String str) {
                    Listeners.DefaultImpls.onRewarded(this, str);
                }

                @Override // com.unity3d.ads.core.data.model.Listeners
                public void onStart(String str) {
                    str.getClass();
                    InterstitialShowListener interstitialShowListener2 = interstitialShowListener;
                    if (interstitialShowListener2 != null) {
                        interstitialShowListener2.onStarted(interstitialAd);
                    }
                }
            });
            return j03.a;
        }
    }

    public InterstitialAd(AdObject adObject, SafeCallbackInvoke safeCallbackInvoke) {
        o20 scope;
        adObject.getClass();
        safeCallbackInvoke.getClass();
        this.adObject = adObject;
        this.safeCallbackInvoke = safeCallbackInvoke;
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (scope = adPlayer.getScope()) == null) {
            return;
        }
        bo.d(scope, null, null, new InterstitialAd$1$1(this, null), 3, null);
    }

    public static final void load(LoadConfiguration loadConfiguration, LoadListener<InterstitialAd> loadListener) {
        Companion.load(loadConfiguration, loadListener);
    }

    public static /* synthetic */ void show$default(InterstitialAd interstitialAd, Context context, ShowConfiguration showConfiguration, InterstitialShowListener interstitialShowListener, int i, Object obj) {
        if ((i & 2) != 0) {
            showConfiguration = null;
        }
        if ((i & 4) != 0) {
            interstitialShowListener = null;
        }
        interstitialAd.show(context, showConfiguration, interstitialShowListener);
    }

    public final AdExpiredListener<InterstitialAd> getOnAdExpired() {
        return this.onAdExpired;
    }

    public final void setOnAdExpired(AdExpiredListener<InterstitialAd> adExpiredListener) {
        this.onAdExpired = adExpiredListener;
    }

    public final void show(Context context, ShowConfiguration showConfiguration, InterstitialShowListener interstitialShowListener) {
        bo.d((o20) ServiceProvider.INSTANCE.getRegistry().resolveService(new ServiceKey(ServiceProvider.NAMED_SHOW_SCOPE, g12.b(o20.class))), null, null, new AnonymousClass1(showConfiguration, this, context, interstitialShowListener, null), 3, null);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final void load(LoadConfiguration loadConfiguration, LoadListener<InterstitialAd> loadListener) {
            loadConfiguration.getClass();
            loadListener.getClass();
            bo.d((o20) ServiceProvider.INSTANCE.getRegistry().resolveService(new ServiceKey(ServiceProvider.NAMED_LOAD_SCOPE, g12.b(o20.class))), null, null, new InterstitialAd$Companion$load$1(loadConfiguration, loadListener, null), 3, null);
        }

        private Companion() {
        }
    }
}
