package com.unity3d.ads.gatewayclient;

import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleGatewayUniversalResponse;
import com.unity3d.ads.core.domain.HttpClientProvider;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.HttpResponseKt;
import com.unity3d.services.core.network.model.RequestType;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.bw;
import defpackage.cc1;
import defpackage.d02;
import defpackage.d50;
import defpackage.dc1;
import defpackage.dw2;
import defpackage.fn;
import defpackage.fw2;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.s80;
import defpackage.sv;
import defpackage.t50;
import defpackage.u80;
import defpackage.vz0;
import defpackage.wv2;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import defpackage.zr2;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorKt;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseKt;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CommonGatewayClient implements GatewayClient {
    public static final int CODE_400 = 400;
    public static final int CODE_599 = 599;
    public static final int CODE_TOO_MANY_REQUESTS = 429;
    public static final Companion Companion = new Companion(null);
    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String HEADER_PROTOBUF = "application/x-protobuf";
    public static final String HEADER_RETRY_AFTER = "Retry-After";
    public static final String HEADER_RETRY_ATTEMPT = "X-RETRY-ATTEMPT";
    private final HandleGatewayUniversalResponse handleGatewayUniversalResponse;
    private final HttpClientProvider httpClientProvider;
    private final Logger logger;
    private final RequestUrlFactory requestUrlFactory;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OperationType.values().length];
            try {
                iArr[OperationType.INITIALIZATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperationType.LOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperationType.LOAD_HEADER_BIDDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.gatewayclient.CommonGatewayClient", f = "CommonGatewayClient.kt", l = {Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE}, m = "executeRequest")
    /* renamed from: com.unity3d.ads.gatewayclient.CommonGatewayClient$executeRequest$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        int I$0;
        long J$0;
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
            return CommonGatewayClient.this.executeRequest(null, 0, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.gatewayclient.CommonGatewayClient", f = "CommonGatewayClient.kt", l = {78, 84, 108}, m = "executeWithRetry")
    /* renamed from: com.unity3d.ads.gatewayclient.CommonGatewayClient$executeWithRetry$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01651 extends s10 {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C01651(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonGatewayClient.this.executeWithRetry(null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.gatewayclient.CommonGatewayClient", f = "CommonGatewayClient.kt", l = {62}, m = "request")
    /* renamed from: com.unity3d.ads.gatewayclient.CommonGatewayClient$request$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01661 extends s10 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01661(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonGatewayClient.this.request(null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.gatewayclient.CommonGatewayClient$request$2", f = "CommonGatewayClient.kt", l = {63}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.gatewayclient.CommonGatewayClient$request$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ OperationType $operationType;
        final /* synthetic */ UniversalRequestOuterClass.UniversalRequest $request;
        final /* synthetic */ RequestPolicy $requestPolicy;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OperationType operationType, String str, UniversalRequestOuterClass.UniversalRequest universalRequest, RequestPolicy requestPolicy, r10 r10Var) {
            super(2, r10Var);
            this.$operationType = operationType;
            this.$url = str;
            this.$request = universalRequest;
            this.$requestPolicy = requestPolicy;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return CommonGatewayClient.this.new AnonymousClass2(this.$operationType, this.$url, this.$request, this.$requestPolicy, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    n32.b(obj);
                    return obj;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            CommonGatewayClient commonGatewayClient = CommonGatewayClient.this;
            String requestUrl = commonGatewayClient.requestUrlFactory.getRequestUrl(this.$operationType, this.$url);
            UniversalRequestOuterClass.UniversalRequest universalRequest = this.$request;
            RequestPolicy requestPolicy = this.$requestPolicy;
            OperationType operationType = this.$operationType;
            this.label = 1;
            Object objExecuteWithRetry = commonGatewayClient.executeWithRetry(requestUrl, universalRequest, requestPolicy, operationType, this);
            return objExecuteWithRetry == objF ? objF : objExecuteWithRetry;
        }
    }

    public CommonGatewayClient(HttpClientProvider httpClientProvider, HandleGatewayUniversalResponse handleGatewayUniversalResponse, SendDiagnosticEvent sendDiagnosticEvent, SessionRepository sessionRepository, RequestUrlFactory requestUrlFactory, Logger logger) {
        httpClientProvider.getClass();
        handleGatewayUniversalResponse.getClass();
        sendDiagnosticEvent.getClass();
        sessionRepository.getClass();
        requestUrlFactory.getClass();
        logger.getClass();
        this.httpClientProvider = httpClientProvider;
        this.handleGatewayUniversalResponse = handleGatewayUniversalResponse;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.sessionRepository = sessionRepository;
        this.requestUrlFactory = requestUrlFactory;
        this.logger = logger;
    }

    private final HttpRequest buildHttpRequest(String str, Map<String, ? extends List<String>> map, RequestPolicy requestPolicy, UniversalRequestOuterClass.UniversalRequest universalRequest) {
        return new HttpRequest(str, null, RequestType.POST, universalRequest.toByteArray(), map, null, null, null, null, null, requestPolicy.getConnectTimeout(), requestPolicy.getReadTimeout(), requestPolicy.getWriteTimeout(), requestPolicy.getOverallTimeout(), true, null, null, 0, 230370, null);
    }

    private final long calculateDelayTime(long j, RequestPolicy requestPolicy, int i) {
        return Math.min(calculateExponentialBackoff(j, requestPolicy, i) + calculateJitter(requestPolicy.getRetryWaitBase(), requestPolicy.getRetryJitterPct()), requestPolicy.getRetryMaxInterval());
    }

    private final long calculateExponentialBackoff(long j, RequestPolicy requestPolicy, int i) {
        return i == 0 ? j : (long) (j * requestPolicy.getRetryScalingFactor());
    }

    private final long calculateJitter(int i, float f) {
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 0L;
        }
        long j = (long) (i * f);
        return d02.a.i(-j, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object executeRequest(HttpRequest httpRequest, int i, OperationType operationType, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        int i2;
        OperationType operationType2;
        long j;
        OperationType operationType3;
        HttpRequest httpRequest2;
        long j2;
        OperationType operationType4;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object objInvoke = anonymousClass12.result;
        Object objF = xz0.f();
        int i4 = anonymousClass12.label;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = anonymousClass12.J$0;
                int i5 = anonymousClass12.I$0;
                operationType4 = (OperationType) anonymousClass12.L$0;
                try {
                    n32.b(objInvoke);
                    i2 = i5;
                } catch (UnityAdsNetworkException e) {
                    e = e;
                    i2 = i5;
                    operationType3 = operationType4;
                    sendNetworkErrorDiagnosticEvent(e, i2, operationType3, yv2.a.a(j));
                    return HttpResponseKt.toHttpResponse(e);
                } catch (dw2 e2) {
                    e = e2;
                    i2 = i5;
                    operationType3 = operationType4;
                    sendNetworkErrorDiagnosticEvent(new NetworkTimeoutException("Gateway request was canceled due to exceeding timeout for operation", null, null, null, null, null, null, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, null), i2, operationType3, yv2.a.a(j));
                    throw e;
                }
                try {
                    HttpResponse httpResponse = (HttpResponse) objInvoke;
                    sendNetworkSuccessDiagnosticEvent(httpResponse, i2, operationType4, yv2.a.a(j));
                    return httpResponse;
                } catch (UnityAdsNetworkException e3) {
                    e = e3;
                    operationType3 = operationType4;
                    sendNetworkErrorDiagnosticEvent(e, i2, operationType3, yv2.a.a(j));
                    return HttpResponseKt.toHttpResponse(e);
                } catch (dw2 e4) {
                    e = e4;
                    operationType3 = operationType4;
                    sendNetworkErrorDiagnosticEvent(new NetworkTimeoutException("Gateway request was canceled due to exceeding timeout for operation", null, null, null, null, null, null, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, null), i2, operationType3, yv2.a.a(j));
                    throw e;
                }
            }
            long j3 = anonymousClass12.J$0;
            int i6 = anonymousClass12.I$0;
            operationType3 = (OperationType) anonymousClass12.L$1;
            HttpRequest httpRequest3 = (HttpRequest) anonymousClass12.L$0;
            try {
                n32.b(objInvoke);
                i2 = i6;
                j2 = j3;
                httpRequest2 = httpRequest3;
            } catch (UnityAdsNetworkException e5) {
                e = e5;
                i2 = i6;
                j = j3;
                sendNetworkErrorDiagnosticEvent(e, i2, operationType3, yv2.a.a(j));
                return HttpResponseKt.toHttpResponse(e);
            } catch (dw2 e6) {
                e = e6;
                i2 = i6;
                j = j3;
                sendNetworkErrorDiagnosticEvent(new NetworkTimeoutException("Gateway request was canceled due to exceeding timeout for operation", null, null, null, null, null, null, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, null), i2, operationType3, yv2.a.a(j));
                throw e;
            }
            try {
                anonymousClass12.L$0 = operationType3;
                anonymousClass12.L$1 = null;
                anonymousClass12.I$0 = i2;
                anonymousClass12.J$0 = j2;
                anonymousClass12.label = 2;
                objInvoke = HttpClient.DefaultImpls.execute$default((HttpClient) objInvoke, httpRequest2, false, anonymousClass12, 2, null);
                if (objInvoke != objF) {
                    operationType4 = operationType3;
                    j = j2;
                    HttpResponse httpResponse2 = (HttpResponse) objInvoke;
                    sendNetworkSuccessDiagnosticEvent(httpResponse2, i2, operationType4, yv2.a.a(j));
                    return httpResponse2;
                }
                return objF;
            } catch (UnityAdsNetworkException e7) {
                e = e7;
                j = j2;
                sendNetworkErrorDiagnosticEvent(e, i2, operationType3, yv2.a.a(j));
                return HttpResponseKt.toHttpResponse(e);
            } catch (dw2 e8) {
                e = e8;
                j = j2;
                sendNetworkErrorDiagnosticEvent(new NetworkTimeoutException("Gateway request was canceled due to exceeding timeout for operation", null, null, null, null, null, null, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, null), i2, operationType3, yv2.a.a(j));
                throw e;
            }
        }
        n32.b(objInvoke);
        long jB = yv2.a.b();
        try {
            HttpClientProvider httpClientProvider = this.httpClientProvider;
            httpRequest2 = httpRequest;
            anonymousClass12.L$0 = httpRequest2;
            operationType2 = operationType;
            try {
                anonymousClass12.L$1 = operationType2;
                i2 = i;
                try {
                    anonymousClass12.I$0 = i2;
                    anonymousClass12.J$0 = jB;
                    anonymousClass12.label = 1;
                    objInvoke = httpClientProvider.invoke(anonymousClass12);
                    if (objInvoke != objF) {
                        j2 = jB;
                        operationType3 = operationType2;
                        anonymousClass12.L$0 = operationType3;
                        anonymousClass12.L$1 = null;
                        anonymousClass12.I$0 = i2;
                        anonymousClass12.J$0 = j2;
                        anonymousClass12.label = 2;
                        objInvoke = HttpClient.DefaultImpls.execute$default((HttpClient) objInvoke, httpRequest2, false, anonymousClass12, 2, null);
                        if (objInvoke != objF) {
                        }
                    }
                    return objF;
                } catch (UnityAdsNetworkException e9) {
                    e = e9;
                    j = jB;
                    operationType3 = operationType2;
                    sendNetworkErrorDiagnosticEvent(e, i2, operationType3, yv2.a.a(j));
                    return HttpResponseKt.toHttpResponse(e);
                } catch (dw2 e10) {
                    e = e10;
                    j = jB;
                    operationType3 = operationType2;
                    sendNetworkErrorDiagnosticEvent(new NetworkTimeoutException("Gateway request was canceled due to exceeding timeout for operation", null, null, null, null, null, null, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, null), i2, operationType3, yv2.a.a(j));
                    throw e;
                }
            } catch (UnityAdsNetworkException e11) {
                e = e11;
                i2 = i;
            } catch (dw2 e12) {
                e = e12;
                i2 = i;
            }
        } catch (UnityAdsNetworkException e13) {
            e = e13;
            i2 = i;
            operationType2 = operationType;
        } catch (dw2 e14) {
            e = e14;
            i2 = i;
            operationType2 = operationType;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0169 -> B:49:0x016e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object executeWithRetry(String str, UniversalRequestOuterClass.UniversalRequest universalRequest, RequestPolicy requestPolicy, OperationType operationType, r10 r10Var) throws Throwable {
        C01651 c01651;
        long retryWaitBase;
        int i;
        C01651 c016512;
        long j;
        RequestPolicy requestPolicy2;
        OperationType operationType2;
        String str2;
        UniversalRequestOuterClass.UniversalRequest universalRequest2;
        UniversalRequestOuterClass.UniversalRequest universalRequest3;
        RequestPolicy requestPolicy3;
        String str3;
        OperationType operationType3;
        int i2;
        HttpResponse httpResponse;
        List<String> list;
        String str4;
        Long lS;
        Object objExecuteRequest;
        if (r10Var instanceof C01651) {
            c01651 = (C01651) r10Var;
            int i3 = c01651.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c01651.label = i3 - Integer.MIN_VALUE;
            } else {
                c01651 = new C01651(r10Var);
            }
        }
        Object obj = c01651.result;
        Object objF = xz0.f();
        int i4 = c01651.label;
        int i5 = 2;
        int i6 = 1;
        Long l = null;
        if (i4 == 0) {
            n32.b(obj);
            String gatewayUrl = getGatewayUrl(str);
            long jB = yv2.a.b();
            retryWaitBase = requestPolicy.getRetryWaitBase();
            i = 0;
            c016512 = c01651;
            j = jB;
            requestPolicy2 = requestPolicy;
            operationType2 = operationType;
            str2 = gatewayUrl;
            universalRequest2 = universalRequest;
            HttpRequest httpRequestBuildHttpRequest = buildHttpRequest(str2, getHeaders(i), requestPolicy2, universalRequest2);
            c016512.L$0 = universalRequest2;
            c016512.L$1 = requestPolicy2;
            c016512.L$2 = operationType2;
            c016512.L$3 = str2;
            c016512.I$0 = i;
            c016512.J$0 = j;
            c016512.J$1 = retryWaitBase;
            c016512.label = i6;
            objExecuteRequest = executeRequest(httpRequestBuildHttpRequest, i, operationType2, c016512);
            if (objExecuteRequest != objF) {
            }
            return objF;
        }
        if (i4 == 1) {
            long j2 = c01651.J$1;
            long j3 = c01651.J$0;
            int i7 = c01651.I$0;
            String str5 = (String) c01651.L$3;
            OperationType operationType4 = (OperationType) c01651.L$2;
            requestPolicy3 = (RequestPolicy) c01651.L$1;
            universalRequest3 = (UniversalRequestOuterClass.UniversalRequest) c01651.L$0;
            n32.b(obj);
            i2 = i7;
            j = j3;
            str3 = str5;
            operationType3 = operationType4;
            retryWaitBase = j2;
            httpResponse = (HttpResponse) obj;
            if (HttpResponseKt.isSuccessful(httpResponse)) {
            }
            return objF;
        }
        if (i4 == 2) {
            UniversalResponseOuterClass.UniversalResponse universalResponse = (UniversalResponseOuterClass.UniversalResponse) c01651.L$0;
            n32.b(obj);
            return universalResponse;
        }
        if (i4 != 3) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j4 = c01651.J$1;
        long j5 = c01651.J$0;
        i2 = c01651.I$0;
        String str6 = (String) c01651.L$3;
        OperationType operationType5 = (OperationType) c01651.L$2;
        RequestPolicy requestPolicy4 = (RequestPolicy) c01651.L$1;
        UniversalRequestOuterClass.UniversalRequest universalRequest4 = (UniversalRequestOuterClass.UniversalRequest) c01651.L$0;
        n32.b(obj);
        int i8 = 1;
        c016512 = c01651;
        j = j5;
        requestPolicy2 = requestPolicy4;
        universalRequest3 = universalRequest4;
        str2 = str6;
        retryWaitBase = j4;
        OperationType operationType6 = operationType5;
        i = i2 + 1;
        operationType2 = operationType6;
        universalRequest2 = universalRequest3;
        i6 = i8;
        i5 = 2;
        l = null;
        HttpRequest httpRequestBuildHttpRequest2 = buildHttpRequest(str2, getHeaders(i), requestPolicy2, universalRequest2);
        c016512.L$0 = universalRequest2;
        c016512.L$1 = requestPolicy2;
        c016512.L$2 = operationType2;
        c016512.L$3 = str2;
        c016512.I$0 = i;
        c016512.J$0 = j;
        c016512.J$1 = retryWaitBase;
        c016512.label = i6;
        objExecuteRequest = executeRequest(httpRequestBuildHttpRequest2, i, operationType2, c016512);
        if (objExecuteRequest != objF) {
            universalRequest3 = universalRequest2;
            obj = objExecuteRequest;
            int i9 = i;
            requestPolicy3 = requestPolicy2;
            c01651 = c016512;
            str3 = str2;
            operationType3 = operationType2;
            i2 = i9;
            httpResponse = (HttpResponse) obj;
            if (HttpResponseKt.isSuccessful(httpResponse)) {
                i8 = i6;
                Long lD = (httpResponse.getStatusCode() != 429 || (list = httpResponse.getHeaders().get(HEADER_RETRY_AFTER)) == null || (str4 = (String) bw.W(list)) == null || (lS = zr2.s(str4)) == null) ? l : fn.d(lS.longValue() * 1000);
                long jLongValue = lD != null ? lD.longValue() : calculateDelayTime(retryWaitBase, requestPolicy3, i2);
                long jElapsedMillis = (long) TimeExtensionsKt.elapsedMillis(yv2.a.a(j));
                String str7 = str3;
                if (!shouldRetry(httpResponse.getStatusCode(), jElapsedMillis + jLongValue, requestPolicy3.getMaxDuration())) {
                    throw new NetworkTimeoutException("Gateway request failed after " + i2 + " retries  currentDuration: " + jElapsedMillis + "ms maxDuration: " + requestPolicy3.getMaxDuration() + "ms", null, null, null, null, null, null, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, null);
                }
                c01651.L$0 = universalRequest3;
                c01651.L$1 = requestPolicy3;
                c01651.L$2 = operationType3;
                c01651.L$3 = str7;
                c01651.I$0 = i2;
                c01651.J$0 = j;
                c01651.J$1 = jLongValue;
                c01651.label = 3;
                if (t50.a(jLongValue, c01651) != objF) {
                    c016512 = c01651;
                    requestPolicy2 = requestPolicy3;
                    operationType5 = operationType3;
                    str2 = str7;
                    retryWaitBase = jLongValue;
                    OperationType operationType62 = operationType5;
                    i = i2 + 1;
                    operationType2 = operationType62;
                    universalRequest2 = universalRequest3;
                    i6 = i8;
                    i5 = 2;
                    l = null;
                    HttpRequest httpRequestBuildHttpRequest22 = buildHttpRequest(str2, getHeaders(i), requestPolicy2, universalRequest2);
                    c016512.L$0 = universalRequest2;
                    c016512.L$1 = requestPolicy2;
                    c016512.L$2 = operationType2;
                    c016512.L$3 = str2;
                    c016512.I$0 = i;
                    c016512.J$0 = j;
                    c016512.J$1 = retryWaitBase;
                    c016512.label = i6;
                    objExecuteRequest = executeRequest(httpRequestBuildHttpRequest22, i, operationType2, c016512);
                    if (objExecuteRequest != objF) {
                    }
                }
            } else {
                UniversalResponseOuterClass.UniversalResponse universalResponse2 = getUniversalResponse(httpResponse, operationType3);
                HandleGatewayUniversalResponse handleGatewayUniversalResponse = this.handleGatewayUniversalResponse;
                c01651.L$0 = universalResponse2;
                c01651.L$1 = l;
                c01651.L$2 = l;
                c01651.L$3 = l;
                c01651.label = i5;
                if (handleGatewayUniversalResponse.invoke(universalResponse2, c01651) != objF) {
                    return universalResponse2;
                }
            }
        }
        return objF;
    }

    private final String getGatewayUrl(String str) {
        return !vz0.a(str, UnityAdsConstants.DefaultUrls.GATEWAY_URL) ? str : this.sessionRepository.getGatewayUrl();
    }

    private final Map<String, List<String>> getHeaders(int i) {
        Map mapC = cc1.c();
        mapC.put("Content-Type", sv.e(HEADER_PROTOBUF));
        if (i > 0) {
            mapC.put(HEADER_RETRY_ATTEMPT, sv.e(String.valueOf(i)));
        }
        return cc1.b(mapC);
    }

    private final UniversalResponseOuterClass.UniversalResponse getUniversalResponse(HttpResponse httpResponse, OperationType operationType) throws InvalidProtocolBufferException {
        try {
            Object body = httpResponse.getBody();
            if (body instanceof byte[]) {
                UniversalResponseOuterClass.UniversalResponse from = UniversalResponseOuterClass.UniversalResponse.parseFrom((byte[]) body);
                from.getClass();
                return from;
            }
            if (!(body instanceof String)) {
                throw new InvalidProtocolBufferException("Could not parse response from gateway service");
            }
            byte[] bytes = ((String) body).getBytes(zs.b);
            bytes.getClass();
            UniversalResponseOuterClass.UniversalResponse from2 = UniversalResponseOuterClass.UniversalResponse.parseFrom(bytes);
            from2.getClass();
            return from2;
        } catch (InvalidProtocolBufferException e) {
            this.logger.debug("Failed to parse response from gateway service with exception: " + e.getLocalizedMessage());
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_network_parse_failure", (Double) null, dc1.l(xx2.a("operation", operationType.toString()), xx2.a("reason", "protobuf_parsing"), xx2.a("reason_debug", httpResponse.getBody().toString())), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            UniversalResponseKt.Dsl.Companion companion = UniversalResponseKt.Dsl.Companion;
            UniversalResponseOuterClass.UniversalResponse.Builder builderNewBuilder = UniversalResponseOuterClass.UniversalResponse.newBuilder();
            builderNewBuilder.getClass();
            UniversalResponseKt.Dsl dsl_create = companion._create(builderNewBuilder);
            ErrorKt.Dsl.Companion companion2 = ErrorKt.Dsl.Companion;
            ErrorOuterClass.Error.Builder builderNewBuilder2 = ErrorOuterClass.Error.newBuilder();
            builderNewBuilder2.getClass();
            ErrorKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
            dsl_create2.setErrorText("ERROR: Could not parse response from gateway service");
            dsl_create.setError(dsl_create2._build());
            return dsl_create._build();
        }
    }

    private final void sendNetworkErrorDiagnosticEvent(UnityAdsNetworkException unityAdsNetworkException, int i, OperationType operationType, wv2 wv2Var) {
        if (operationType == OperationType.DIAGNOSTIC_EVENT) {
            return;
        }
        Map mapN = dc1.n(xx2.a("operation", operationType.toString()), xx2.a("retries", String.valueOf(i)), xx2.a("protocol", String.valueOf(unityAdsNetworkException.getProtocol())), xx2.a("network_client", String.valueOf(unityAdsNetworkException.getClient())), xx2.a("reason_code", String.valueOf(unityAdsNetworkException.getCode())), xx2.a("reason_debug", unityAdsNetworkException.getMessage()));
        int i2 = WhenMappings.$EnumSwitchMapping$0[operationType.ordinal()];
        if (i2 == 1) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INIT_REQUEST_FAILURE_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), mapN, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        } else if (i2 == 2 || i2 == 3) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_REQUEST_FAILURE_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), mapN, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        } else {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_network_failure_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), mapN, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        }
    }

    private final void sendNetworkSuccessDiagnosticEvent(HttpResponse httpResponse, int i, OperationType operationType, wv2 wv2Var) {
        if (operationType == OperationType.DIAGNOSTIC_EVENT) {
            return;
        }
        Map mapN = dc1.n(xx2.a("operation", operationType.toString()), xx2.a("retries", String.valueOf(i)), xx2.a("protocol", httpResponse.getProtocol()), xx2.a("network_client", httpResponse.getClient()), xx2.a("reason_code", String.valueOf(httpResponse.getStatusCode())));
        int i2 = WhenMappings.$EnumSwitchMapping$0[operationType.ordinal()];
        if (i2 == 1) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INIT_REQUEST_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), mapN, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        } else if (i2 == 2 || i2 == 3) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_REQUEST_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), mapN, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        } else {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK, Double.valueOf(TimeExtensionsKt.elapsedMillis(wv2Var)), mapN, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        }
    }

    private final boolean shouldRetry(int i, long j, int i2) {
        return 400 <= i && i < 600 && j < ((long) i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // com.unity3d.ads.gatewayclient.GatewayClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object request(String str, UniversalRequestOuterClass.UniversalRequest universalRequest, RequestPolicy requestPolicy, OperationType operationType, r10 r10Var) throws Throwable {
        C01661 c01661;
        RequestPolicy requestPolicy2;
        if (r10Var instanceof C01661) {
            c01661 = (C01661) r10Var;
            int i = c01661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01661.label = i - Integer.MIN_VALUE;
            } else {
                c01661 = new C01661(r10Var);
            }
        }
        Object objF = c01661.result;
        Object objF2 = xz0.f();
        int i2 = c01661.label;
        if (i2 == 0) {
            n32.b(objF);
            s80.a aVar = s80.b;
            long jS = u80.s(requestPolicy.getMaxDuration(), w80.d);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(operationType, str, universalRequest, requestPolicy, null);
            c01661.L$0 = requestPolicy;
            c01661.label = 1;
            objF = fw2.f(jS, anonymousClass2, c01661);
            if (objF == objF2) {
                return objF2;
            }
            requestPolicy2 = requestPolicy;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            requestPolicy2 = (RequestPolicy) c01661.L$0;
            n32.b(objF);
        }
        UniversalResponseOuterClass.UniversalResponse universalResponse = (UniversalResponseOuterClass.UniversalResponse) objF;
        if (universalResponse != null) {
            return universalResponse;
        }
        throw new NetworkTimeoutException("Gateway request timed out after " + requestPolicy2.getMaxDuration() + "ms", null, null, null, null, null, null, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, null);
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
