package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.core.data.datasource.AndroidAppSetIdDataSource;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.adquality.UpdateAdQualitySessionToken;
import com.unity3d.ads.core.extensions.ErrorExtensionsKt;
import defpackage.j03;
import defpackage.mg1;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xz0;
import gatewayprotocol.v1.AllowedPiiOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.MutableDataOuterClass;
import gatewayprotocol.v1.SessionCountersOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidHandleGatewayUniversalResponse implements HandleGatewayUniversalResponse {
    private final AndroidAppSetIdDataSource appSetIdDataSource;
    private final DeviceInfoRepository deviceInfoRepository;
    private final SessionRepository sessionRepository;
    private final UpdateAdQualitySessionToken updateAdQualitySessionToken;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayUniversalResponse", f = "AndroidHandleGatewayUniversalResponse.kt", l = {49, 55, 58}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayUniversalResponse$invoke$1, reason: invalid class name */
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
            return AndroidHandleGatewayUniversalResponse.this.invoke(null, this);
        }
    }

    public AndroidHandleGatewayUniversalResponse(SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, AndroidAppSetIdDataSource androidAppSetIdDataSource, UpdateAdQualitySessionToken updateAdQualitySessionToken) {
        sessionRepository.getClass();
        deviceInfoRepository.getClass();
        androidAppSetIdDataSource.getClass();
        updateAdQualitySessionToken.getClass();
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.appSetIdDataSource = androidAppSetIdDataSource;
        this.updateAdQualitySessionToken = updateAdQualitySessionToken;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0163, code lost:
    
        if (r0.setPrivacyFsm(r1, r2) == r3) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.unity3d.ads.core.domain.HandleGatewayUniversalResponse
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(UniversalResponseOuterClass.UniversalResponse universalResponse, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        MutableDataOuterClass.MutableData mutableData;
        Object value;
        AllowedPiiOuterClass.AllowedPii allowedPii;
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
            if (universalResponse.hasError()) {
                ErrorOuterClass.PublicErrorCode errorCode = universalResponse.getError().getErrorCode();
                errorCode.getClass();
                String initErrorMsg = UnityAdsErrorKt.getInitErrorMsg(errorCode, this.sessionRepository.getGameId());
                if (initErrorMsg == null) {
                    initErrorMsg = universalResponse.getError().getErrorText();
                }
                String str = initErrorMsg;
                str.getClass();
                IllegalStateException illegalStateException = new IllegalStateException(universalResponse.getError().getErrorText());
                String errorText = universalResponse.getError().getErrorText();
                ErrorOuterClass.PublicErrorCode errorCode2 = universalResponse.getError().getErrorCode();
                ErrorOuterClass.Error error = universalResponse.getError();
                error.getClass();
                throw new GatewayException(str, illegalStateException, "gateway_universal", errorText, errorCode2, ErrorExtensionsKt.getErrorTokenOrNull(error));
            }
            if (universalResponse.hasMutableData()) {
                mutableData = universalResponse.getMutableData();
                mg1 allowedPii2 = this.deviceInfoRepository.getAllowedPii();
                do {
                    value = allowedPii2.getValue();
                    allowedPii = mutableData.getAllowedPii();
                    allowedPii.getClass();
                } while (!allowedPii2.a(value, allowedPii));
                if (mutableData.getAllowedPii().getAppsetId()) {
                    this.appSetIdDataSource.invoke();
                }
                SessionRepository sessionRepository = this.sessionRepository;
                ByteString currentState = mutableData.getCurrentState();
                currentState.getClass();
                sessionRepository.setGatewayState(currentState);
                if (mutableData.hasSessionToken()) {
                    SessionRepository sessionRepository2 = this.sessionRepository;
                    ByteString sessionToken = mutableData.getSessionToken();
                    sessionToken.getClass();
                    sessionRepository2.setSessionToken(sessionToken);
                    UpdateAdQualitySessionToken updateAdQualitySessionToken = this.updateAdQualitySessionToken;
                    ByteString sessionToken2 = mutableData.getSessionToken();
                    sessionToken2.getClass();
                    updateAdQualitySessionToken.invoke(sessionToken2);
                }
                if (mutableData.hasPrivacy()) {
                    SessionRepository sessionRepository3 = this.sessionRepository;
                    ByteString privacy = mutableData.getPrivacy();
                    privacy.getClass();
                    anonymousClass1.L$0 = mutableData;
                    anonymousClass1.label = 1;
                    if (sessionRepository3.setPrivacy(privacy, anonymousClass1) != objF) {
                    }
                    return objF;
                }
            }
            return j03.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutableData = (MutableDataOuterClass.MutableData) anonymousClass1.L$0;
            n32.b(obj);
            if (mutableData.hasPrivacyFsm()) {
                SessionRepository sessionRepository4 = this.sessionRepository;
                ByteString privacyFsm = mutableData.getPrivacyFsm();
                privacyFsm.getClass();
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 3;
            }
            return j03.a;
        }
        mutableData = (MutableDataOuterClass.MutableData) anonymousClass1.L$0;
        n32.b(obj);
        if (mutableData.hasSessionCounters()) {
            SessionRepository sessionRepository5 = this.sessionRepository;
            SessionCountersOuterClass.SessionCounters sessionCounters = mutableData.getSessionCounters();
            sessionCounters.getClass();
            sessionRepository5.setSessionCounters(sessionCounters);
        }
        if (mutableData.hasCache()) {
            SessionRepository sessionRepository6 = this.sessionRepository;
            ByteString cache = mutableData.getCache();
            cache.getClass();
            anonymousClass1.L$0 = mutableData;
            anonymousClass1.label = 2;
            if (sessionRepository6.setGatewayCache(cache, anonymousClass1) != objF) {
            }
            return objF;
        }
        if (mutableData.hasPrivacyFsm()) {
        }
        return j03.a;
    }
}
