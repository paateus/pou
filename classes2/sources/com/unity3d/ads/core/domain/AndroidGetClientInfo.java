package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.datasource.AdQualityVersionDataSource;
import com.unity3d.ads.core.data.datasource.FIdExistenceDataSource;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.manager.OmidManager;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AndroidGetClientInfo;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import defpackage.es2;
import defpackage.i81;
import defpackage.lm0;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xz0;
import gatewayprotocol.v1.ClientInfoKt;
import gatewayprotocol.v1.ClientInfoOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidGetClientInfo implements GetClientInfo {
    private final AdQualityVersionDataSource adQualityVersionDataSource;
    private final g81 baseClientInfo$delegate;
    private final FIdExistenceDataSource fIdExistenceDataSource;
    private final MediationRepository mediationRepository;
    private final OfferwallManager offerwallManager;
    private final OmidManager omidManager;
    private final SessionRepository sessionRepository;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidGetClientInfo", f = "AndroidGetClientInfo.kt", l = {59}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.AndroidGetClientInfo$invoke$1, reason: invalid class name */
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
            return AndroidGetClientInfo.this.invoke(this);
        }
    }

    public AndroidGetClientInfo(SessionRepository sessionRepository, MediationRepository mediationRepository, OmidManager omidManager, OfferwallManager offerwallManager, FIdExistenceDataSource fIdExistenceDataSource, AdQualityVersionDataSource adQualityVersionDataSource) {
        sessionRepository.getClass();
        mediationRepository.getClass();
        omidManager.getClass();
        offerwallManager.getClass();
        fIdExistenceDataSource.getClass();
        adQualityVersionDataSource.getClass();
        this.sessionRepository = sessionRepository;
        this.mediationRepository = mediationRepository;
        this.omidManager = omidManager;
        this.offerwallManager = offerwallManager;
        this.fIdExistenceDataSource = fIdExistenceDataSource;
        this.adQualityVersionDataSource = adQualityVersionDataSource;
        this.baseClientInfo$delegate = i81.a(new lm0() { // from class: e8
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidGetClientInfo.a(this.a);
            }
        });
    }

    public static ClientInfoOuterClass.ClientInfo a(AndroidGetClientInfo androidGetClientInfo) {
        ClientInfoKt.Dsl.Companion companion = ClientInfoKt.Dsl.Companion;
        ClientInfoOuterClass.ClientInfo.Builder builderNewBuilder = ClientInfoOuterClass.ClientInfo.newBuilder();
        builderNewBuilder.getClass();
        ClientInfoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setSdkVersion(42100);
        dsl_create.setSdkVersionName("4.21.0");
        dsl_create.setPlatform(ClientInfoOuterClass.Platform.PLATFORM_ANDROID);
        dsl_create.setOmidVersion(androidGetClientInfo.omidManager.getVersion());
        dsl_create.setOmidPartnerVersion(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        dsl_create.setSdkDevelopmentPlatform(MadeWithUnityDetector.isMadeWithUnity() ? "Unity" : "");
        dsl_create.setIsFidAvailable(androidGetClientInfo.fIdExistenceDataSource.invoke());
        String strInvoke = androidGetClientInfo.adQualityVersionDataSource.invoke();
        if (strInvoke != null) {
            dsl_create.setAdQualitySdkVersion(strInvoke);
        }
        return dsl_create._build();
    }

    private final ClientInfoOuterClass.ClientInfo getBaseClientInfo() {
        return (ClientInfoOuterClass.ClientInfo) this.baseClientInfo$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.GetClientInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ClientInfoKt.Dsl dsl;
        ClientInfoKt.Dsl dsl2;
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
            ClientInfoOuterClass.ClientInfo baseClientInfo = getBaseClientInfo();
            ClientInfoKt.Dsl.Companion companion = ClientInfoKt.Dsl.Companion;
            ClientInfoOuterClass.ClientInfo.Builder builder = baseClientInfo.toBuilder();
            builder.getClass();
            ClientInfoKt.Dsl dsl_create = companion._create(builder);
            String gameId = this.sessionRepository.getGameId();
            if (gameId != null) {
                dsl_create.setGameId(gameId);
            }
            dsl_create.setTest(this.sessionRepository.isTestModeEnabled());
            dsl_create.setMediationProvider((ClientInfoOuterClass.MediationProvider) this.mediationRepository.getMediationProvider().invoke());
            String name = this.mediationRepository.getName();
            if (name != null && dsl_create.getMediationProvider() == ClientInfoOuterClass.MediationProvider.MEDIATION_PROVIDER_CUSTOM && !es2.f0(name)) {
                dsl_create.setCustomMediationName(name);
            }
            String version = this.mediationRepository.getVersion();
            if (version != null) {
                dsl_create.setMediationVersion(version);
            }
            String adapterVersion = this.mediationRepository.getAdapterVersion();
            if (adapterVersion != null) {
                dsl_create.setMediationAdapterVersion(adapterVersion);
            }
            OfferwallManager offerwallManager = this.offerwallManager;
            anonymousClass1.L$0 = dsl_create;
            anonymousClass1.L$1 = dsl_create;
            anonymousClass1.label = 1;
            Object version2 = offerwallManager.getVersion(anonymousClass1);
            if (version2 == objF) {
                return objF;
            }
            dsl = dsl_create;
            obj = version2;
            dsl2 = dsl;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dsl2 = (ClientInfoKt.Dsl) anonymousClass1.L$1;
            dsl = (ClientInfoKt.Dsl) anonymousClass1.L$0;
            n32.b(obj);
        }
        String str = (String) obj;
        if (str != null) {
            dsl2.setOfferwallVersion(str);
        }
        return dsl._build();
    }
}
