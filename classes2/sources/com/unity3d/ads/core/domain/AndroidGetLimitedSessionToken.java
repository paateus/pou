package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xz0;
import gatewayprotocol.v1.ClientInfoOuterClass;
import gatewayprotocol.v1.LimitedSessionTokenKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidGetLimitedSessionToken implements GetLimitedSessionToken {
    private final DeviceInfoRepository deviceInfoRepository;
    private final MediationRepository mediationRepository;
    private final SessionRepository sessionRepository;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken", f = "AndroidGetLimitedSessionToken.kt", l = {22}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidGetLimitedSessionToken.this.invoke(this);
        }
    }

    public AndroidGetLimitedSessionToken(DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, MediationRepository mediationRepository) {
        deviceInfoRepository.getClass();
        sessionRepository.getClass();
        mediationRepository.getClass();
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.mediationRepository = mediationRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.GetLimitedSessionToken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        LimitedSessionTokenKt.Dsl dsl;
        LimitedSessionTokenKt.Dsl dsl2;
        LimitedSessionTokenKt.Dsl dsl3;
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
            LimitedSessionTokenKt.Dsl.Companion companion = LimitedSessionTokenKt.Dsl.Companion;
            UniversalRequestOuterClass.LimitedSessionToken.Builder builderNewBuilder = UniversalRequestOuterClass.LimitedSessionToken.newBuilder();
            builderNewBuilder.getClass();
            LimitedSessionTokenKt.Dsl dsl_create = companion._create(builderNewBuilder);
            dsl_create.setSessionId(this.sessionRepository.getSessionId());
            dsl_create.setDeviceMake(this.deviceInfoRepository.getManufacturer());
            dsl_create.setDeviceModel(this.deviceInfoRepository.getModel());
            dsl_create.setOsVersion(this.deviceInfoRepository.getOsVersion());
            DeviceInfoRepository deviceInfoRepository = this.deviceInfoRepository;
            anonymousClass1.L$0 = dsl_create;
            anonymousClass1.L$1 = dsl_create;
            anonymousClass1.L$2 = dsl_create;
            anonymousClass1.label = 1;
            Object idfi = deviceInfoRepository.getIdfi(anonymousClass1);
            if (idfi == objF) {
                return objF;
            }
            dsl = dsl_create;
            dsl2 = dsl;
            obj = idfi;
            dsl3 = dsl2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dsl = (LimitedSessionTokenKt.Dsl) anonymousClass1.L$2;
            dsl2 = (LimitedSessionTokenKt.Dsl) anonymousClass1.L$1;
            dsl3 = (LimitedSessionTokenKt.Dsl) anonymousClass1.L$0;
            n32.b(obj);
        }
        dsl.setIdfi((String) obj);
        dsl2.setSdkVersion(42100);
        dsl2.setSdkVersionName("4.21.0");
        String gameId = this.sessionRepository.getGameId();
        if (gameId != null) {
            dsl2.setGameId(gameId);
        }
        dsl2.setPlatform(ClientInfoOuterClass.Platform.PLATFORM_ANDROID);
        dsl2.setMediationProvider((ClientInfoOuterClass.MediationProvider) this.mediationRepository.getMediationProvider().invoke());
        String name = this.mediationRepository.getName();
        if (name != null && dsl2.getMediationProvider() == ClientInfoOuterClass.MediationProvider.MEDIATION_PROVIDER_CUSTOM) {
            dsl2.setCustomMediationName(name);
        }
        String version = this.mediationRepository.getVersion();
        if (version != null) {
            dsl2.setMediationVersion(version);
        }
        return dsl3._build();
    }
}
