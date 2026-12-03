package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.BannerSize;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.TokenCounters;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;
import com.unity3d.ads.core.extensions.AdFormatExtensions;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.b21;
import defpackage.bn0;
import defpackage.bo;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.o50;
import defpackage.oj;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;
import defpackage.yv2;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.BannerSizeKt;
import gatewayprotocol.v1.ClientInfoOuterClass;
import gatewayprotocol.v1.DynamicDeviceInfoOuterClass;
import gatewayprotocol.v1.HeaderBiddingTokenKt;
import gatewayprotocol.v1.HeaderBiddingTokenOuterClass;
import gatewayprotocol.v1.InitializationDataOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import gatewayprotocol.v1.TestDataOuterClass;
import gatewayprotocol.v1.TokenCountersKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidBuildHeaderBiddingToken implements BuildHeaderBiddingToken {
    private final AwaitInitialization awaitInitialization;
    private final CampaignRepository campaignRepository;
    private final CoherenceLibraryManager coherenceLibraryManager;
    private final DeviceInfoRepository deviceInfoRepository;
    private final o20 deviceInfoScope;
    private final GetByteStringId generateId;
    private final GetClientInfo getClientInfo;
    private final GetInitializationData getInitializationData;
    private final GetInitializationState getInitializationState;
    private final GetLimitedSessionToken getLimitedSessionToken;
    private final GetSharedDataTimestamps getTimestamps;
    private final MediationInfoConverter mediationInfoConverter;
    private final MediationTraitsMetadataReader mediationTraitsMetadataReader;
    private final OfferwallManager offerwallManager;
    private final SessionRepository sessionRepository;
    private final ShouldUseFastInit shouldUseFastInit;
    private final TcfRepository tcfRepository;
    private final AndroidTestDataInfo testDataInfo;
    private final WarmNonInitSignals warmNonInitSignals;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$invoke$2", f = "AndroidBuildHeaderBiddingToken.kt", l = {93, 101, 101, Sdk.SDKError.Reason.API_RESPONSE_DATA_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_TEMPLATE_URL_VALUE, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 120, 120}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ TokenConfiguration $tokenConfiguration;
        final /* synthetic */ int $tokenNumber;
        int I$0;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, TokenConfiguration tokenConfiguration, r10 r10Var) {
            super(2, r10Var);
            this.$tokenNumber = i;
            this.$tokenConfiguration = tokenConfiguration;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = AndroidBuildHeaderBiddingToken.this.new AnonymousClass2(this.$tokenNumber, this.$tokenConfiguration, r10Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:71:0x034f, code lost:
        
            if (r3 != r1) goto L73;
         */
        /* JADX WARN: Removed duplicated region for block: B:115:0x0477  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x0494  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x0497  */
        /* JADX WARN: Removed duplicated region for block: B:127:0x04b2  */
        /* JADX WARN: Removed duplicated region for block: B:130:0x04c2  */
        /* JADX WARN: Removed duplicated region for block: B:136:0x04f3  */
        /* JADX WARN: Removed duplicated region for block: B:141:0x050f  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x02c6  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x02d5  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0305  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x032a  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x032d  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0360  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0381  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x038d  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0390  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x03af  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x0419  */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            int getTokenTimeoutMs;
            TokenCounters tokenCounters;
            o50 o50Var;
            o50 o50VarB;
            HeaderBiddingTokenKt.Dsl dsl_create;
            Object objIsConnected;
            o50 o50Var2;
            AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken;
            HeaderBiddingTokenKt.Dsl dsl;
            HeaderBiddingTokenKt.Dsl dsl2;
            o50 o50Var3;
            o50 o50Var4;
            long j;
            String userIdentifier;
            TestDataOuterClass.TestData testDataInvoke;
            HeaderBiddingTokenKt.Dsl dsl3;
            HeaderBiddingTokenKt.Dsl dsl4;
            Object objG;
            AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken2;
            Object objInvoke;
            ClientInfoOuterClass.ClientInfo clientInfo;
            HeaderBiddingTokenKt.Dsl dsl5;
            Object objG2;
            AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken3;
            HeaderBiddingTokenKt.Dsl dsl6;
            DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo;
            AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken4;
            int i;
            HeaderBiddingTokenKt.Dsl dsl7;
            AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken5;
            ByteString sessionToken;
            AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken6;
            HeaderBiddingTokenKt.Dsl dsl8;
            o50 o50Var5;
            HeaderBiddingTokenKt.Dsl dsl9;
            o50 o50Var6;
            DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo2;
            Object objInvoke2;
            o50 o50Var7;
            AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken7;
            HeaderBiddingTokenKt.Dsl dsl10;
            HeaderBiddingTokenKt.Dsl dsl11;
            Object objInvoke3;
            HeaderBiddingTokenKt.Dsl dsl12;
            AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken8;
            HeaderBiddingTokenKt.Dsl dsl13;
            HeaderBiddingTokenKt.Dsl dsl14;
            Object objG3;
            AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken9;
            HeaderBiddingTokenKt.Dsl dsl15;
            Object objStaticDeviceInfo;
            HeaderBiddingTokenKt.Dsl dsl16;
            HeaderBiddingTokenKt.Dsl dsl17;
            StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo;
            NativeConfigurationOuterClass.FeatureFlags featureFlags;
            byte[] bArrExecuteWasmData;
            byte[] commonAttributes;
            Object objF = xz0.f();
            switch (this.label) {
                case 0:
                    n32.b(obj);
                    o20 o20Var = (o20) this.L$0;
                    long jB = yv2.a.b();
                    getTokenTimeoutMs = AndroidBuildHeaderBiddingToken.this.sessionRepository.getNativeConfiguration().getAdOperations().getGetTokenTimeoutMs();
                    tokenCounters = AndroidBuildHeaderBiddingToken.this.sessionRepository.getTokenCounters();
                    AndroidBuildHeaderBiddingToken.this.sessionRepository.incrementTokenSequenceNumber();
                    if (AndroidBuildHeaderBiddingToken.this.shouldUseFastInit.invoke()) {
                        AndroidBuildHeaderBiddingToken.this.warmNonInitSignals.invoke();
                    }
                    Boolean booleanTrait = AndroidBuildHeaderBiddingToken.this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.ASYNC_TOKEN_SIGNALS);
                    boolean zBooleanValue = booleanTrait != null ? booleanTrait.booleanValue() : false;
                    o50 o50VarB2 = zBooleanValue ? bo.b(o20Var, null, null, new AndroidBuildHeaderBiddingToken$invoke$2$pendingClientInfo$1(AndroidBuildHeaderBiddingToken.this, null), 3, null) : null;
                    if (zBooleanValue) {
                        o50Var = o50VarB2;
                        o50VarB = bo.b(o20Var, null, null, new AndroidBuildHeaderBiddingToken$invoke$2$pendingDynamicDeviceInfo$1(AndroidBuildHeaderBiddingToken.this, null), 3, null);
                    } else {
                        o50Var = o50VarB2;
                        o50VarB = null;
                    }
                    o50 o50VarB3 = zBooleanValue ? bo.b(AndroidBuildHeaderBiddingToken.this.deviceInfoScope, null, null, new AndroidBuildHeaderBiddingToken$invoke$2$pendingStaticDeviceInfo$1(AndroidBuildHeaderBiddingToken.this, null), 3, null) : null;
                    AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken10 = AndroidBuildHeaderBiddingToken.this;
                    int i2 = this.$tokenNumber;
                    TokenConfiguration tokenConfiguration = this.$tokenConfiguration;
                    HeaderBiddingTokenKt.Dsl.Companion companion = HeaderBiddingTokenKt.Dsl.Companion;
                    HeaderBiddingTokenOuterClass.HeaderBiddingToken.Builder builderNewBuilder = HeaderBiddingTokenOuterClass.HeaderBiddingToken.newBuilder();
                    builderNewBuilder.getClass();
                    dsl_create = companion._create(builderNewBuilder);
                    dsl_create.setTokenId(androidBuildHeaderBiddingToken10.generateId.invoke());
                    dsl_create.setTokenNumber(i2);
                    dsl_create.setTimestamps(androidBuildHeaderBiddingToken10.getTimestamps.invoke());
                    if (tokenConfiguration != null) {
                        dsl_create.setAdFormat(AdFormatExtensions.toProtoAdFormat(tokenConfiguration.getAdFormat()));
                        dsl_create.putAllExtras(dsl_create.getExtrasMap(), tokenConfiguration.getExtras());
                        MediationInfo mediationInfo = tokenConfiguration.getMediationInfo();
                        if (mediationInfo != null) {
                            dsl_create.setMediationInfo(androidBuildHeaderBiddingToken10.mediationInfoConverter.invoke(mediationInfo));
                            j03 j03Var = j03.a;
                        }
                        String placementId = tokenConfiguration.getPlacementId();
                        if (placementId != null) {
                            dsl_create.setPlacementId(placementId);
                            j03 j03Var2 = j03.a;
                        }
                        String mediationAdUnitId = tokenConfiguration.getMediationAdUnitId();
                        if (mediationAdUnitId != null) {
                            dsl_create.setMediationAdUnitId(mediationAdUnitId);
                            j03 j03Var3 = j03.a;
                        }
                        BannerSize bannerSize = tokenConfiguration.getBannerSize();
                        if (bannerSize != null) {
                            BannerSizeKt.Dsl.Companion companion2 = BannerSizeKt.Dsl.Companion;
                            AdRequestOuterClass.BannerSize.Builder builderNewBuilder2 = AdRequestOuterClass.BannerSize.newBuilder();
                            builderNewBuilder2.getClass();
                            BannerSizeKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
                            dsl_create2.setWidth(bannerSize.getWidth());
                            dsl_create2.setHeight(bannerSize.getHeight());
                            dsl_create.setBannerSize(dsl_create2._build());
                            j03 j03Var4 = j03.a;
                        }
                    }
                    dsl_create.setCampaignState(androidBuildHeaderBiddingToken10.campaignRepository.getCampaignState());
                    String tcfString = androidBuildHeaderBiddingToken10.tcfRepository.getTcfString();
                    if (tcfString != null) {
                        dsl_create.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
                        j03 j03Var5 = j03.a;
                    }
                    OfferwallManager offerwallManager = androidBuildHeaderBiddingToken10.offerwallManager;
                    this.L$0 = tokenCounters;
                    this.L$1 = o50Var;
                    this.L$2 = o50VarB;
                    this.L$3 = o50VarB3;
                    this.L$4 = androidBuildHeaderBiddingToken10;
                    this.L$5 = dsl_create;
                    this.L$6 = dsl_create;
                    this.L$7 = dsl_create;
                    this.J$0 = jB;
                    this.I$0 = getTokenTimeoutMs;
                    this.label = 1;
                    objIsConnected = offerwallManager.isConnected(this);
                    if (objIsConnected != objF) {
                        o50Var2 = o50Var;
                        androidBuildHeaderBiddingToken = androidBuildHeaderBiddingToken10;
                        dsl = dsl_create;
                        dsl2 = dsl;
                        o50Var3 = o50VarB;
                        o50Var4 = o50VarB3;
                        j = jB;
                        dsl.setOfferwallEnabled(((Boolean) objIsConnected).booleanValue());
                        userIdentifier = UnityAds.getUserIdentifier();
                        if (userIdentifier != null) {
                            dsl_create.setExternalUserIdentifier(userIdentifier);
                            j03 j03Var6 = j03.a;
                        }
                        testDataInvoke = androidBuildHeaderBiddingToken.testDataInfo.invoke();
                        if (testDataInvoke != null) {
                            dsl_create.setTestData(testDataInvoke);
                            j03 j03Var7 = j03.a;
                        }
                        TokenCountersKt.Dsl.Companion companion3 = TokenCountersKt.Dsl.Companion;
                        HeaderBiddingTokenOuterClass.TokenCounters.Builder builderNewBuilder3 = HeaderBiddingTokenOuterClass.TokenCounters.newBuilder();
                        builderNewBuilder3.getClass();
                        TokenCountersKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
                        dsl_create3.setSeq(tokenCounters.getSeq());
                        dsl_create3.setWins(tokenCounters.getWins());
                        dsl_create3.setStarts(tokenCounters.getStarts());
                        dsl_create.setTokenCounters(dsl_create3._build());
                        if (o50Var2 == null) {
                            this.L$0 = o50Var3;
                            this.L$1 = o50Var4;
                            this.L$2 = androidBuildHeaderBiddingToken;
                            this.L$3 = dsl2;
                            this.L$4 = dsl_create;
                            this.L$5 = dsl_create;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.J$0 = j;
                            this.I$0 = getTokenTimeoutMs;
                            this.label = 2;
                            objG = o50Var2.G(this);
                            if (objG != objF) {
                                dsl4 = dsl_create;
                                clientInfo = (ClientInfoOuterClass.ClientInfo) objG;
                                if (clientInfo == null) {
                                    dsl3 = dsl_create;
                                    androidBuildHeaderBiddingToken2 = androidBuildHeaderBiddingToken;
                                    GetClientInfo getClientInfo = androidBuildHeaderBiddingToken2.getClientInfo;
                                    this.L$0 = o50Var3;
                                    this.L$1 = o50Var4;
                                    this.L$2 = androidBuildHeaderBiddingToken2;
                                    this.L$3 = dsl2;
                                    this.L$4 = dsl4;
                                    this.L$5 = dsl3;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.J$0 = j;
                                    this.I$0 = getTokenTimeoutMs;
                                    this.label = 3;
                                    objInvoke = getClientInfo.invoke(this);
                                    break;
                                }
                                dsl_create.setClientInfo(clientInfo);
                                if (o50Var3 != null) {
                                    this.L$0 = o50Var4;
                                    this.L$1 = androidBuildHeaderBiddingToken;
                                    this.L$2 = dsl2;
                                    this.L$3 = dsl4;
                                    this.L$4 = dsl4;
                                    this.L$5 = null;
                                    this.J$0 = j;
                                    this.I$0 = getTokenTimeoutMs;
                                    this.label = 4;
                                    objG2 = o50Var3.G(this);
                                    if (objG2 != objF) {
                                        androidBuildHeaderBiddingToken3 = androidBuildHeaderBiddingToken;
                                        dsl6 = dsl4;
                                        dynamicDeviceInfo2 = (DynamicDeviceInfoOuterClass.DynamicDeviceInfo) objG2;
                                        if (dynamicDeviceInfo2 == null) {
                                            HeaderBiddingTokenKt.Dsl dsl18 = dsl6;
                                            i = getTokenTimeoutMs;
                                            dsl7 = dsl18;
                                            androidBuildHeaderBiddingToken4 = androidBuildHeaderBiddingToken3;
                                            dynamicDeviceInfo = dynamicDeviceInfo2;
                                            long j2 = j;
                                            androidBuildHeaderBiddingToken5 = androidBuildHeaderBiddingToken4;
                                            dsl4.setDynamicDeviceInfo(dynamicDeviceInfo);
                                            sessionToken = androidBuildHeaderBiddingToken5.sessionRepository.getSessionToken();
                                            if (sessionToken.isEmpty() || !oj.F(new InitializationState[]{InitializationState.NOT_INITIALIZED, InitializationState.INITIALIZING}, GetInitializationState.DefaultImpls.invoke$default(androidBuildHeaderBiddingToken5.getInitializationState, false, 1, null))) {
                                                androidBuildHeaderBiddingToken6 = androidBuildHeaderBiddingToken5;
                                                dsl8 = dsl2;
                                                o50Var5 = o50Var4;
                                                dsl7.setSessionCounters(androidBuildHeaderBiddingToken6.sessionRepository.getSessionCounters());
                                                dsl7.setPii(androidBuildHeaderBiddingToken6.deviceInfoRepository.getPiiData());
                                                if (!sessionToken.isEmpty()) {
                                                    dsl7.setSessionToken(androidBuildHeaderBiddingToken6.sessionRepository.getSessionToken());
                                                    if (o50Var5 != null) {
                                                        b21.a.a(o50Var5, null, 1, null);
                                                        j03 j03Var8 = j03.a;
                                                    }
                                                    dsl7.setStaticDeviceInfo(androidBuildHeaderBiddingToken6.deviceInfoRepository.cachedStaticDeviceInfo());
                                                    featureFlags = androidBuildHeaderBiddingToken6.sessionRepository.getNativeConfiguration().getFeatureFlags();
                                                    if (featureFlags.getEnableDataLibraryTokenAttributes()) {
                                                        ByteString byteStringCopyFrom = ByteString.copyFrom(commonAttributes);
                                                        byteStringCopyFrom.getClass();
                                                        dsl7.setDataLibraryCommonAttributes(byteStringCopyFrom);
                                                        j03 j03Var9 = j03.a;
                                                    }
                                                    if (featureFlags.getEnableDataLibraryWasmData()) {
                                                        ByteString byteStringCopyFrom2 = ByteString.copyFrom(bArrExecuteWasmData);
                                                        byteStringCopyFrom2.getClass();
                                                        dsl7.setWasmData(byteStringCopyFrom2);
                                                        j03 j03Var10 = j03.a;
                                                    }
                                                    return dsl8._build();
                                                }
                                                String gameId = androidBuildHeaderBiddingToken6.sessionRepository.getGameId();
                                                if (gameId == null || gameId.length() <= 0) {
                                                    GetLimitedSessionToken getLimitedSessionToken = androidBuildHeaderBiddingToken6.getLimitedSessionToken;
                                                    this.L$0 = o50Var5;
                                                    this.L$1 = androidBuildHeaderBiddingToken6;
                                                    this.L$2 = dsl8;
                                                    this.L$3 = dsl7;
                                                    this.L$4 = dsl7;
                                                    this.L$5 = null;
                                                    this.label = 7;
                                                    objInvoke2 = getLimitedSessionToken.invoke(this);
                                                    if (objInvoke2 != objF) {
                                                        o50Var7 = o50Var5;
                                                        androidBuildHeaderBiddingToken7 = androidBuildHeaderBiddingToken6;
                                                        dsl10 = dsl8;
                                                        dsl11 = dsl7;
                                                        dsl7.setLimitedSessionToken((UniversalRequestOuterClass.LimitedSessionToken) objInvoke2);
                                                        dsl12 = dsl11;
                                                        HeaderBiddingTokenKt.Dsl dsl19 = dsl10;
                                                        androidBuildHeaderBiddingToken8 = androidBuildHeaderBiddingToken7;
                                                        if (o50Var7 == null) {
                                                            this.L$0 = androidBuildHeaderBiddingToken8;
                                                            this.L$1 = dsl19;
                                                            this.L$2 = dsl12;
                                                            this.L$3 = dsl12;
                                                            this.L$4 = null;
                                                            this.label = 8;
                                                            objG3 = o50Var7.G(this);
                                                            if (objG3 != objF) {
                                                                androidBuildHeaderBiddingToken9 = androidBuildHeaderBiddingToken8;
                                                                dsl15 = dsl19;
                                                                dsl14 = dsl12;
                                                                staticDeviceInfo = (StaticDeviceInfoOuterClass.StaticDeviceInfo) objG3;
                                                                if (staticDeviceInfo == null) {
                                                                    dsl13 = dsl15;
                                                                    androidBuildHeaderBiddingToken8 = androidBuildHeaderBiddingToken9;
                                                                    DeviceInfoRepository deviceInfoRepository = androidBuildHeaderBiddingToken8.deviceInfoRepository;
                                                                    this.L$0 = androidBuildHeaderBiddingToken8;
                                                                    this.L$1 = dsl13;
                                                                    this.L$2 = dsl14;
                                                                    this.L$3 = dsl12;
                                                                    this.L$4 = null;
                                                                    this.label = 9;
                                                                    objStaticDeviceInfo = deviceInfoRepository.staticDeviceInfo(this);
                                                                    if (objStaticDeviceInfo != objF) {
                                                                        dsl16 = dsl12;
                                                                        dsl17 = dsl14;
                                                                        dsl14 = dsl17;
                                                                        androidBuildHeaderBiddingToken9 = androidBuildHeaderBiddingToken8;
                                                                        dsl12 = dsl16;
                                                                        dsl15 = dsl13;
                                                                        staticDeviceInfo = (StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo;
                                                                    }
                                                                }
                                                                dsl12.setStaticDeviceInfo(staticDeviceInfo);
                                                                dsl7 = dsl14;
                                                                dsl8 = dsl15;
                                                                androidBuildHeaderBiddingToken6 = androidBuildHeaderBiddingToken9;
                                                                featureFlags = androidBuildHeaderBiddingToken6.sessionRepository.getNativeConfiguration().getFeatureFlags();
                                                                if (featureFlags.getEnableDataLibraryTokenAttributes() && (commonAttributes = androidBuildHeaderBiddingToken6.coherenceLibraryManager.getCommonAttributes(1)) != null) {
                                                                    ByteString byteStringCopyFrom3 = ByteString.copyFrom(commonAttributes);
                                                                    byteStringCopyFrom3.getClass();
                                                                    dsl7.setDataLibraryCommonAttributes(byteStringCopyFrom3);
                                                                    j03 j03Var92 = j03.a;
                                                                }
                                                                if (featureFlags.getEnableDataLibraryWasmData() && (bArrExecuteWasmData = androidBuildHeaderBiddingToken6.coherenceLibraryManager.executeWasmData()) != null) {
                                                                    ByteString byteStringCopyFrom22 = ByteString.copyFrom(bArrExecuteWasmData);
                                                                    byteStringCopyFrom22.getClass();
                                                                    dsl7.setWasmData(byteStringCopyFrom22);
                                                                    j03 j03Var102 = j03.a;
                                                                }
                                                                return dsl8._build();
                                                            }
                                                        } else {
                                                            dsl13 = dsl19;
                                                            dsl14 = dsl12;
                                                            DeviceInfoRepository deviceInfoRepository2 = androidBuildHeaderBiddingToken8.deviceInfoRepository;
                                                            this.L$0 = androidBuildHeaderBiddingToken8;
                                                            this.L$1 = dsl13;
                                                            this.L$2 = dsl14;
                                                            this.L$3 = dsl12;
                                                            this.L$4 = null;
                                                            this.label = 9;
                                                            objStaticDeviceInfo = deviceInfoRepository2.staticDeviceInfo(this);
                                                            if (objStaticDeviceInfo != objF) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    GetInitializationData getInitializationData = androidBuildHeaderBiddingToken6.getInitializationData;
                                                    this.L$0 = o50Var5;
                                                    this.L$1 = androidBuildHeaderBiddingToken6;
                                                    this.L$2 = dsl8;
                                                    this.L$3 = dsl7;
                                                    this.L$4 = dsl7;
                                                    this.L$5 = null;
                                                    this.label = 6;
                                                    objInvoke3 = getInitializationData.invoke(this);
                                                    if (objInvoke3 != objF) {
                                                        o50Var7 = o50Var5;
                                                        androidBuildHeaderBiddingToken7 = androidBuildHeaderBiddingToken6;
                                                        dsl10 = dsl8;
                                                        dsl11 = dsl7;
                                                        dsl7.setInitializationData((InitializationDataOuterClass.InitializationData) objInvoke3);
                                                        dsl12 = dsl11;
                                                        HeaderBiddingTokenKt.Dsl dsl192 = dsl10;
                                                        androidBuildHeaderBiddingToken8 = androidBuildHeaderBiddingToken7;
                                                        if (o50Var7 == null) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                AwaitInitialization awaitInitialization = androidBuildHeaderBiddingToken5.awaitInitialization;
                                                long jElapsedMillis = (long) (i - TimeExtensionsKt.elapsedMillis(yv2.a.a(j2)));
                                                this.L$0 = o50Var4;
                                                this.L$1 = androidBuildHeaderBiddingToken5;
                                                this.L$2 = dsl2;
                                                this.L$3 = dsl7;
                                                this.L$4 = null;
                                                this.L$5 = null;
                                                this.label = 5;
                                                if (awaitInitialization.invoke(jElapsedMillis, this) != objF) {
                                                    dsl9 = dsl2;
                                                    o50Var6 = o50Var4;
                                                    sessionToken = androidBuildHeaderBiddingToken5.sessionRepository.getSessionToken();
                                                    o50Var5 = o50Var6;
                                                    androidBuildHeaderBiddingToken6 = androidBuildHeaderBiddingToken5;
                                                    dsl8 = dsl9;
                                                    dsl7.setSessionCounters(androidBuildHeaderBiddingToken6.sessionRepository.getSessionCounters());
                                                    dsl7.setPii(androidBuildHeaderBiddingToken6.deviceInfoRepository.getPiiData());
                                                    if (!sessionToken.isEmpty()) {
                                                    }
                                                }
                                            }
                                        } else {
                                            dsl5 = dsl6;
                                            androidBuildHeaderBiddingToken = androidBuildHeaderBiddingToken3;
                                            dynamicDeviceInfo = androidBuildHeaderBiddingToken.deviceInfoRepository.getDynamicDeviceInfo();
                                            androidBuildHeaderBiddingToken4 = androidBuildHeaderBiddingToken;
                                            i = getTokenTimeoutMs;
                                            dsl7 = dsl5;
                                            long j22 = j;
                                            androidBuildHeaderBiddingToken5 = androidBuildHeaderBiddingToken4;
                                            dsl4.setDynamicDeviceInfo(dynamicDeviceInfo);
                                            sessionToken = androidBuildHeaderBiddingToken5.sessionRepository.getSessionToken();
                                            if (sessionToken.isEmpty()) {
                                            }
                                            androidBuildHeaderBiddingToken6 = androidBuildHeaderBiddingToken5;
                                            dsl8 = dsl2;
                                            o50Var5 = o50Var4;
                                            dsl7.setSessionCounters(androidBuildHeaderBiddingToken6.sessionRepository.getSessionCounters());
                                            dsl7.setPii(androidBuildHeaderBiddingToken6.deviceInfoRepository.getPiiData());
                                            if (!sessionToken.isEmpty()) {
                                            }
                                        }
                                    }
                                } else {
                                    dsl5 = dsl4;
                                    dynamicDeviceInfo = androidBuildHeaderBiddingToken.deviceInfoRepository.getDynamicDeviceInfo();
                                    androidBuildHeaderBiddingToken4 = androidBuildHeaderBiddingToken;
                                    i = getTokenTimeoutMs;
                                    dsl7 = dsl5;
                                    long j222 = j;
                                    androidBuildHeaderBiddingToken5 = androidBuildHeaderBiddingToken4;
                                    dsl4.setDynamicDeviceInfo(dynamicDeviceInfo);
                                    sessionToken = androidBuildHeaderBiddingToken5.sessionRepository.getSessionToken();
                                    if (sessionToken.isEmpty()) {
                                    }
                                    androidBuildHeaderBiddingToken6 = androidBuildHeaderBiddingToken5;
                                    dsl8 = dsl2;
                                    o50Var5 = o50Var4;
                                    dsl7.setSessionCounters(androidBuildHeaderBiddingToken6.sessionRepository.getSessionCounters());
                                    dsl7.setPii(androidBuildHeaderBiddingToken6.deviceInfoRepository.getPiiData());
                                    if (!sessionToken.isEmpty()) {
                                    }
                                }
                            }
                        } else {
                            dsl3 = dsl_create;
                            dsl4 = dsl3;
                            androidBuildHeaderBiddingToken2 = androidBuildHeaderBiddingToken;
                            GetClientInfo getClientInfo2 = androidBuildHeaderBiddingToken2.getClientInfo;
                            this.L$0 = o50Var3;
                            this.L$1 = o50Var4;
                            this.L$2 = androidBuildHeaderBiddingToken2;
                            this.L$3 = dsl2;
                            this.L$4 = dsl4;
                            this.L$5 = dsl3;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.J$0 = j;
                            this.I$0 = getTokenTimeoutMs;
                            this.label = 3;
                            objInvoke = getClientInfo2.invoke(this);
                        }
                    }
                    return objF;
                case 1:
                    getTokenTimeoutMs = this.I$0;
                    j = this.J$0;
                    dsl = (HeaderBiddingTokenKt.Dsl) this.L$7;
                    HeaderBiddingTokenKt.Dsl dsl20 = (HeaderBiddingTokenKt.Dsl) this.L$6;
                    dsl2 = (HeaderBiddingTokenKt.Dsl) this.L$5;
                    AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken11 = (AndroidBuildHeaderBiddingToken) this.L$4;
                    o50Var4 = (o50) this.L$3;
                    o50Var3 = (o50) this.L$2;
                    o50Var2 = (o50) this.L$1;
                    tokenCounters = (TokenCounters) this.L$0;
                    n32.b(obj);
                    androidBuildHeaderBiddingToken = androidBuildHeaderBiddingToken11;
                    dsl_create = dsl20;
                    objIsConnected = obj;
                    dsl.setOfferwallEnabled(((Boolean) objIsConnected).booleanValue());
                    userIdentifier = UnityAds.getUserIdentifier();
                    if (userIdentifier != null) {
                    }
                    testDataInvoke = androidBuildHeaderBiddingToken.testDataInfo.invoke();
                    if (testDataInvoke != null) {
                    }
                    TokenCountersKt.Dsl.Companion companion32 = TokenCountersKt.Dsl.Companion;
                    HeaderBiddingTokenOuterClass.TokenCounters.Builder builderNewBuilder32 = HeaderBiddingTokenOuterClass.TokenCounters.newBuilder();
                    builderNewBuilder32.getClass();
                    TokenCountersKt.Dsl dsl_create32 = companion32._create(builderNewBuilder32);
                    dsl_create32.setSeq(tokenCounters.getSeq());
                    dsl_create32.setWins(tokenCounters.getWins());
                    dsl_create32.setStarts(tokenCounters.getStarts());
                    dsl_create.setTokenCounters(dsl_create32._build());
                    if (o50Var2 == null) {
                    }
                    break;
                case 2:
                    getTokenTimeoutMs = this.I$0;
                    j = this.J$0;
                    HeaderBiddingTokenKt.Dsl dsl21 = (HeaderBiddingTokenKt.Dsl) this.L$5;
                    dsl4 = (HeaderBiddingTokenKt.Dsl) this.L$4;
                    dsl2 = (HeaderBiddingTokenKt.Dsl) this.L$3;
                    AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken12 = (AndroidBuildHeaderBiddingToken) this.L$2;
                    o50Var4 = (o50) this.L$1;
                    o50Var3 = (o50) this.L$0;
                    n32.b(obj);
                    androidBuildHeaderBiddingToken = androidBuildHeaderBiddingToken12;
                    dsl_create = dsl21;
                    objG = obj;
                    clientInfo = (ClientInfoOuterClass.ClientInfo) objG;
                    if (clientInfo == null) {
                    }
                    dsl_create.setClientInfo(clientInfo);
                    if (o50Var3 != null) {
                    }
                    break;
                case 3:
                    getTokenTimeoutMs = this.I$0;
                    j = this.J$0;
                    dsl3 = (HeaderBiddingTokenKt.Dsl) this.L$5;
                    dsl4 = (HeaderBiddingTokenKt.Dsl) this.L$4;
                    dsl2 = (HeaderBiddingTokenKt.Dsl) this.L$3;
                    androidBuildHeaderBiddingToken2 = (AndroidBuildHeaderBiddingToken) this.L$2;
                    o50Var4 = (o50) this.L$1;
                    o50Var3 = (o50) this.L$0;
                    n32.b(obj);
                    objInvoke = obj;
                    HeaderBiddingTokenKt.Dsl dsl22 = dsl3;
                    clientInfo = (ClientInfoOuterClass.ClientInfo) objInvoke;
                    androidBuildHeaderBiddingToken = androidBuildHeaderBiddingToken2;
                    dsl_create = dsl22;
                    dsl_create.setClientInfo(clientInfo);
                    if (o50Var3 != null) {
                    }
                    break;
                case 4:
                    getTokenTimeoutMs = this.I$0;
                    j = this.J$0;
                    HeaderBiddingTokenKt.Dsl dsl23 = (HeaderBiddingTokenKt.Dsl) this.L$4;
                    HeaderBiddingTokenKt.Dsl dsl24 = (HeaderBiddingTokenKt.Dsl) this.L$3;
                    dsl2 = (HeaderBiddingTokenKt.Dsl) this.L$2;
                    androidBuildHeaderBiddingToken3 = (AndroidBuildHeaderBiddingToken) this.L$1;
                    o50Var4 = (o50) this.L$0;
                    n32.b(obj);
                    dsl6 = dsl24;
                    dsl4 = dsl23;
                    objG2 = obj;
                    dynamicDeviceInfo2 = (DynamicDeviceInfoOuterClass.DynamicDeviceInfo) objG2;
                    if (dynamicDeviceInfo2 == null) {
                    }
                    break;
                case 5:
                    dsl7 = (HeaderBiddingTokenKt.Dsl) this.L$3;
                    dsl9 = (HeaderBiddingTokenKt.Dsl) this.L$2;
                    androidBuildHeaderBiddingToken5 = (AndroidBuildHeaderBiddingToken) this.L$1;
                    o50Var6 = (o50) this.L$0;
                    n32.b(obj);
                    sessionToken = androidBuildHeaderBiddingToken5.sessionRepository.getSessionToken();
                    o50Var5 = o50Var6;
                    androidBuildHeaderBiddingToken6 = androidBuildHeaderBiddingToken5;
                    dsl8 = dsl9;
                    dsl7.setSessionCounters(androidBuildHeaderBiddingToken6.sessionRepository.getSessionCounters());
                    dsl7.setPii(androidBuildHeaderBiddingToken6.deviceInfoRepository.getPiiData());
                    if (!sessionToken.isEmpty()) {
                    }
                    break;
                case 6:
                    dsl7 = (HeaderBiddingTokenKt.Dsl) this.L$4;
                    HeaderBiddingTokenKt.Dsl dsl25 = (HeaderBiddingTokenKt.Dsl) this.L$3;
                    HeaderBiddingTokenKt.Dsl dsl26 = (HeaderBiddingTokenKt.Dsl) this.L$2;
                    AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken13 = (AndroidBuildHeaderBiddingToken) this.L$1;
                    o50 o50Var8 = (o50) this.L$0;
                    n32.b(obj);
                    o50Var7 = o50Var8;
                    androidBuildHeaderBiddingToken7 = androidBuildHeaderBiddingToken13;
                    dsl10 = dsl26;
                    dsl11 = dsl25;
                    objInvoke3 = obj;
                    dsl7.setInitializationData((InitializationDataOuterClass.InitializationData) objInvoke3);
                    dsl12 = dsl11;
                    HeaderBiddingTokenKt.Dsl dsl1922 = dsl10;
                    androidBuildHeaderBiddingToken8 = androidBuildHeaderBiddingToken7;
                    if (o50Var7 == null) {
                    }
                    break;
                case 7:
                    dsl7 = (HeaderBiddingTokenKt.Dsl) this.L$4;
                    HeaderBiddingTokenKt.Dsl dsl27 = (HeaderBiddingTokenKt.Dsl) this.L$3;
                    HeaderBiddingTokenKt.Dsl dsl28 = (HeaderBiddingTokenKt.Dsl) this.L$2;
                    AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken14 = (AndroidBuildHeaderBiddingToken) this.L$1;
                    o50 o50Var9 = (o50) this.L$0;
                    n32.b(obj);
                    o50Var7 = o50Var9;
                    androidBuildHeaderBiddingToken7 = androidBuildHeaderBiddingToken14;
                    dsl10 = dsl28;
                    dsl11 = dsl27;
                    objInvoke2 = obj;
                    dsl7.setLimitedSessionToken((UniversalRequestOuterClass.LimitedSessionToken) objInvoke2);
                    dsl12 = dsl11;
                    HeaderBiddingTokenKt.Dsl dsl19222 = dsl10;
                    androidBuildHeaderBiddingToken8 = androidBuildHeaderBiddingToken7;
                    if (o50Var7 == null) {
                    }
                    break;
                case 8:
                    dsl12 = (HeaderBiddingTokenKt.Dsl) this.L$3;
                    HeaderBiddingTokenKt.Dsl dsl29 = (HeaderBiddingTokenKt.Dsl) this.L$2;
                    HeaderBiddingTokenKt.Dsl dsl30 = (HeaderBiddingTokenKt.Dsl) this.L$1;
                    AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken15 = (AndroidBuildHeaderBiddingToken) this.L$0;
                    n32.b(obj);
                    androidBuildHeaderBiddingToken9 = androidBuildHeaderBiddingToken15;
                    dsl15 = dsl30;
                    dsl14 = dsl29;
                    objG3 = obj;
                    staticDeviceInfo = (StaticDeviceInfoOuterClass.StaticDeviceInfo) objG3;
                    if (staticDeviceInfo == null) {
                    }
                    dsl12.setStaticDeviceInfo(staticDeviceInfo);
                    dsl7 = dsl14;
                    dsl8 = dsl15;
                    androidBuildHeaderBiddingToken6 = androidBuildHeaderBiddingToken9;
                    featureFlags = androidBuildHeaderBiddingToken6.sessionRepository.getNativeConfiguration().getFeatureFlags();
                    if (featureFlags.getEnableDataLibraryTokenAttributes()) {
                    }
                    if (featureFlags.getEnableDataLibraryWasmData()) {
                    }
                    return dsl8._build();
                case 9:
                    dsl16 = (HeaderBiddingTokenKt.Dsl) this.L$3;
                    dsl17 = (HeaderBiddingTokenKt.Dsl) this.L$2;
                    dsl13 = (HeaderBiddingTokenKt.Dsl) this.L$1;
                    AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken16 = (AndroidBuildHeaderBiddingToken) this.L$0;
                    n32.b(obj);
                    androidBuildHeaderBiddingToken8 = androidBuildHeaderBiddingToken16;
                    objStaticDeviceInfo = obj;
                    dsl14 = dsl17;
                    androidBuildHeaderBiddingToken9 = androidBuildHeaderBiddingToken8;
                    dsl12 = dsl16;
                    dsl15 = dsl13;
                    staticDeviceInfo = (StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo;
                    dsl12.setStaticDeviceInfo(staticDeviceInfo);
                    dsl7 = dsl14;
                    dsl8 = dsl15;
                    androidBuildHeaderBiddingToken6 = androidBuildHeaderBiddingToken9;
                    featureFlags = androidBuildHeaderBiddingToken6.sessionRepository.getNativeConfiguration().getFeatureFlags();
                    if (featureFlags.getEnableDataLibraryTokenAttributes()) {
                    }
                    if (featureFlags.getEnableDataLibraryWasmData()) {
                    }
                    return dsl8._build();
                default:
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }
    }

    public AndroidBuildHeaderBiddingToken(GetByteStringId getByteStringId, GetClientInfo getClientInfo, GetSharedDataTimestamps getSharedDataTimestamps, GetLimitedSessionToken getLimitedSessionToken, GetInitializationData getInitializationData, GetInitializationState getInitializationState, AwaitInitialization awaitInitialization, DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, CampaignRepository campaignRepository, TcfRepository tcfRepository, AndroidTestDataInfo androidTestDataInfo, OfferwallManager offerwallManager, MediationInfoConverter mediationInfoConverter, MediationTraitsMetadataReader mediationTraitsMetadataReader, WarmNonInitSignals warmNonInitSignals, ShouldUseFastInit shouldUseFastInit, o20 o20Var, CoherenceLibraryManager coherenceLibraryManager) {
        getByteStringId.getClass();
        getClientInfo.getClass();
        getSharedDataTimestamps.getClass();
        getLimitedSessionToken.getClass();
        getInitializationData.getClass();
        getInitializationState.getClass();
        awaitInitialization.getClass();
        deviceInfoRepository.getClass();
        sessionRepository.getClass();
        campaignRepository.getClass();
        tcfRepository.getClass();
        androidTestDataInfo.getClass();
        offerwallManager.getClass();
        mediationInfoConverter.getClass();
        mediationTraitsMetadataReader.getClass();
        warmNonInitSignals.getClass();
        shouldUseFastInit.getClass();
        o20Var.getClass();
        coherenceLibraryManager.getClass();
        this.generateId = getByteStringId;
        this.getClientInfo = getClientInfo;
        this.getTimestamps = getSharedDataTimestamps;
        this.getLimitedSessionToken = getLimitedSessionToken;
        this.getInitializationData = getInitializationData;
        this.getInitializationState = getInitializationState;
        this.awaitInitialization = awaitInitialization;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.campaignRepository = campaignRepository;
        this.tcfRepository = tcfRepository;
        this.testDataInfo = androidTestDataInfo;
        this.offerwallManager = offerwallManager;
        this.mediationInfoConverter = mediationInfoConverter;
        this.mediationTraitsMetadataReader = mediationTraitsMetadataReader;
        this.warmNonInitSignals = warmNonInitSignals;
        this.shouldUseFastInit = shouldUseFastInit;
        this.deviceInfoScope = o20Var;
        this.coherenceLibraryManager = coherenceLibraryManager;
    }

    @Override // com.unity3d.ads.core.domain.BuildHeaderBiddingToken
    public Object invoke(int i, TokenConfiguration tokenConfiguration, r10 r10Var) {
        return p20.e(new AnonymousClass2(i, tokenConfiguration, null), r10Var);
    }
}
