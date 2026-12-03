package com.unity3d.services.core.network.core;

import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.mapper.HttpRequestToOkHttpRequestKt;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.d50;
import defpackage.gp;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.nm0;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.t40;
import defpackage.wz0;
import defpackage.xp;
import defpackage.xz0;
import defpackage.zn;
import defpackage.zp;
import defpackage.zr2;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class OkHttp3Client implements HttpClient {
    public static final Companion Companion = new Companion(null);
    public static final String MSG_CONNECTION_FAILED = "Network request failed";
    public static final String MSG_CONNECTION_TIMEOUT = "Network request timeout";
    public static final String NETWORK_CLIENT_OKHTTP = "refactored-okhttp";
    private final am1 client;
    private final ISDKDispatchers dispatchers;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.core.network.core.OkHttp3Client", f = "OkHttp3Client.kt", l = {Sdk.SDKError.Reason.STORE_REGION_CODE_ERROR_VALUE}, m = "execute")
    /* renamed from: com.unity3d.services.core.network.core.OkHttp3Client$execute$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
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
            return OkHttp3Client.this.execute(null, false, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.core.network.core.OkHttp3Client$executeBlocking$1", f = "OkHttp3Client.kt", l = {37}, m = "invokeSuspend")
    /* renamed from: com.unity3d.services.core.network.core.OkHttp3Client$executeBlocking$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01711 extends lt2 implements bn0 {
        final /* synthetic */ HttpRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01711(HttpRequest httpRequest, r10 r10Var) {
            super(2, r10Var);
            this.$request = httpRequest;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return OkHttp3Client.this.new C01711(this.$request, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C01711) create(o20Var, r10Var)).invokeSuspend(j03.a);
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
            OkHttp3Client okHttp3Client = OkHttp3Client.this;
            HttpRequest httpRequest = this.$request;
            this.label = 1;
            Object objExecute$default = HttpClient.DefaultImpls.execute$default(okHttp3Client, httpRequest, false, this, 2, null);
            return objExecute$default == objF ? objF : objExecute$default;
        }
    }

    public OkHttp3Client(ISDKDispatchers iSDKDispatchers, am1 am1Var) {
        iSDKDispatchers.getClass();
        am1Var.getClass();
        this.dispatchers = iSDKDispatchers;
        this.client = am1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.services.core.network.core.HttpClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(HttpRequest httpRequest, final boolean z, r10 r10Var) throws Throwable {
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
        Object obj = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                return obj;
            }
            n32.b(obj);
            t22 okHttpProtoRequest = HttpRequestToOkHttpRequestKt.toOkHttpProtoRequest(httpRequest);
            a aVarB = this.client.B();
            long connectTimeout = httpRequest.getConnectTimeout();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            am1 am1VarC = aVarB.f(connectTimeout, timeUnit).P(httpRequest.getReadTimeout(), timeUnit).b0(httpRequest.getWriteTimeout(), timeUnit).c();
            anonymousClass1.L$0 = httpRequest;
            anonymousClass1.L$1 = okHttpProtoRequest;
            anonymousClass1.L$2 = am1VarC;
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 1;
            final zp zpVar = new zp(wz0.c(anonymousClass1), 1);
            zpVar.G();
            final gp gpVarA = am1VarC.a(okHttpProtoRequest);
            zpVar.i(new nm0() { // from class: com.unity3d.services.core.network.core.OkHttp3Client$execute$2$1
                @Override // defpackage.nm0
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Throwable) obj2);
                    return j03.a;
                }

                public final void invoke(Throwable th) {
                    gpVarA.cancel();
                }
            });
            gpVarA.L(new lp() { // from class: com.unity3d.services.core.network.core.OkHttp3Client$execute$2$2
                public void onFailure(gp gpVar, IOException iOException) {
                    gpVar.getClass();
                    iOException.getClass();
                    xp xpVar = zpVar;
                    l32.a aVar = l32.b;
                    xpVar.resumeWith(l32.b(n32.a(iOException)));
                }

                public void onResponse(gp gpVar, h32 h32Var) {
                    Object objBytes;
                    Long lS;
                    gpVar.getClass();
                    h32Var.getClass();
                    i32 i32VarA = h32Var.a();
                    if (i32VarA == null) {
                        xp xpVar = zpVar;
                        l32.a aVar = l32.b;
                        xpVar.resumeWith(l32.b(n32.a(new UnityAdsNetworkException("Empty response", null, Integer.valueOf(h32Var.e()), null, null, null, OkHttp3Client.NETWORK_CLIENT_OKHTTP, 58, null))));
                        return;
                    }
                    if (!h32Var.m()) {
                        i32VarA.close();
                        xp xpVar2 = zpVar;
                        l32.a aVar2 = l32.b;
                        xpVar2.resumeWith(l32.b(n32.a(new UnityAdsNetworkException("Network request failed with code " + h32Var.e(), null, Integer.valueOf(h32Var.e()), null, null, null, OkHttp3Client.NETWORK_CLIENT_OKHTTP, 58, null))));
                        return;
                    }
                    try {
                        if (z) {
                            objBytes = i32VarA.byteStream();
                            objBytes.getClass();
                        } else {
                            objBytes = i32VarA.bytes();
                        }
                        Object obj2 = objBytes;
                        xp xpVar3 = zpVar;
                        int iE = h32Var.e();
                        Map mapF = h32Var.l().f();
                        mapF.getClass();
                        String string = h32Var.G().j().toString();
                        string.getClass();
                        obj2.getClass();
                        String string2 = h32Var.u().toString();
                        string2.getClass();
                        String strH = h32Var.h("Content-Length");
                        xpVar3.resumeWith(l32.b(new HttpResponse(obj2, iE, mapF, string, string2, OkHttp3Client.NETWORK_CLIENT_OKHTTP, (strH == null || (lS = zr2.s(strH)) == null) ? -1L : lS.longValue())));
                    } catch (Exception e) {
                        i32VarA.close();
                        xp xpVar4 = zpVar;
                        l32.a aVar3 = l32.b;
                        xpVar4.resumeWith(l32.b(n32.a(e)));
                    }
                }
            });
            Object objA = zpVar.A();
            if (objA == xz0.f()) {
                t40.c(anonymousClass1);
            }
            return objA == objF ? objF : objA;
        } catch (SocketTimeoutException unused) {
            throw new NetworkTimeoutException(MSG_CONNECTION_TIMEOUT, null, null, httpRequest.getBaseURL(), null, null, NETWORK_CLIENT_OKHTTP, 54, null);
        } catch (IOException unused2) {
            throw new UnityAdsNetworkException(MSG_CONNECTION_FAILED, null, null, httpRequest.getBaseURL(), null, null, NETWORK_CLIENT_OKHTTP, 54, null);
        }
    }

    @Override // com.unity3d.services.core.network.core.HttpClient
    public HttpResponse executeBlocking(HttpRequest httpRequest) {
        httpRequest.getClass();
        return (HttpResponse) zn.e(this.dispatchers.getIo(), new C01711(httpRequest, null));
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
