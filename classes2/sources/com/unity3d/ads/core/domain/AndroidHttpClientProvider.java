package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.android.gms.net.CronetProviderInstaller;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.core.CronetClient;
import com.unity3d.services.core.network.core.CronetEngineBuilderFactory;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.core.OkHttp3Client;
import defpackage.cc1;
import defpackage.es2;
import defpackage.fd0;
import defpackage.fn;
import defpackage.fw2;
import defpackage.l32;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.s80;
import defpackage.t40;
import defpackage.tg1;
import defpackage.wz0;
import defpackage.xp;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import defpackage.zp;
import java.util.Locale;
import java.util.Map;
import org.chromium.net.CronetEngine;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidHttpClientProvider implements HttpClientProvider {
    private HttpClient cachedClient;
    private final Context context;
    private final CronetEngineBuilderFactory cronetEngineBuilderFactory;
    private final ISDKDispatchers dispatchers;
    private final IsCronetFallbackAvailable isCronetFallbackAvailable;
    private final MediationTraitsMetadataReader mediationTraitsMetadataReader;
    private final ng1 mutex;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHttpClientProvider", f = "AndroidHttpClientProvider.kt", l = {85}, m = "createHttpClient")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHttpClientProvider$createHttpClient$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        long J$0;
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
            return AndroidHttpClientProvider.this.createHttpClient(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHttpClientProvider", f = "AndroidHttpClientProvider.kt", l = {145, 58}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHttpClientProvider$invoke$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01001 extends s10 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01001(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHttpClientProvider.this.invoke(this);
        }
    }

    public AndroidHttpClientProvider(ISDKDispatchers iSDKDispatchers, SendDiagnosticEvent sendDiagnosticEvent, Context context, CronetEngineBuilderFactory cronetEngineBuilderFactory, MediationTraitsMetadataReader mediationTraitsMetadataReader, IsCronetFallbackAvailable isCronetFallbackAvailable) {
        iSDKDispatchers.getClass();
        sendDiagnosticEvent.getClass();
        context.getClass();
        cronetEngineBuilderFactory.getClass();
        mediationTraitsMetadataReader.getClass();
        isCronetFallbackAvailable.getClass();
        this.dispatchers = iSDKDispatchers;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.context = context;
        this.cronetEngineBuilderFactory = cronetEngineBuilderFactory;
        this.mediationTraitsMetadataReader = mediationTraitsMetadataReader;
        this.isCronetFallbackAvailable = isCronetFallbackAvailable;
        this.mutex = tg1.b(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object buildNetworkClient(final Context context, final ISDKDispatchers iSDKDispatchers, final HttpClientSelection httpClientSelection, r10 r10Var) {
        final zp zpVar = new zp(wz0.c(r10Var), 1);
        zpVar.G();
        CronetProviderInstaller.a(context).c(fd0.a(iSDKDispatchers.getIo()), new OnCompleteListener() { // from class: com.unity3d.ads.core.domain.AndroidHttpClientProvider$buildNetworkClient$2$1
            public final void onComplete(Task<Void> task) {
                String str;
                String message;
                task.getClass();
                boolean zP = task.p();
                AndroidHttpClientProvider androidHttpClientProvider = this.this$0;
                str = "Errored without message.";
                if (!zP) {
                    SendDiagnosticEvent sendDiagnosticEvent = androidHttpClientProvider.sendDiagnosticEvent;
                    Exception excL = task.l();
                    if (excL != null && (message = excL.getMessage()) != null) {
                        str = message;
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_cronet_install_error", (Double) null, cc1.f(xx2.a("reason", str)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
                    xp xpVar = zpVar;
                    l32.a aVar = l32.b;
                    xpVar.resumeWith(l32.b(this.this$0.getOkHttp3Client()));
                    return;
                }
                try {
                    CronetEngine.Builder builderCreateCronetEngineBuilder = androidHttpClientProvider.cronetEngineBuilderFactory.createCronetEngineBuilder(context);
                    if (httpClientSelection == HttpClientSelection.CRONET_WITH_QUIC) {
                        builderCreateCronetEngineBuilder.enableQuic(true);
                        builderCreateCronetEngineBuilder.addQuicHint(ServiceProvider.GATEWAY_HOST, 443, 443);
                        builderCreateCronetEngineBuilder.addQuicHint(ServiceProvider.CDN_CREATIVES_HOST, 443, 443);
                    }
                    CronetEngine cronetEngineBuild = builderCreateCronetEngineBuilder.build();
                    xp xpVar2 = zpVar;
                    l32.a aVar2 = l32.b;
                    cronetEngineBuild.getClass();
                    xpVar2.resumeWith(l32.b(new CronetClient(cronetEngineBuild, iSDKDispatchers)));
                } catch (Throwable th) {
                    SendDiagnosticEvent sendDiagnosticEvent2 = this.this$0.sendDiagnosticEvent;
                    String message2 = th.getMessage();
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, "native_cronet_engine_error", (Double) null, cc1.f(xx2.a("reason", message2 != null ? message2 : "Errored without message.")), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
                    xp xpVar3 = zpVar;
                    l32.a aVar3 = l32.b;
                    xpVar3.resumeWith(l32.b(this.this$0.getOkHttp3Client()));
                }
            }
        });
        Object objA = zpVar.A();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createHttpClient(r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objB;
        long jLongValue;
        Object objE;
        HttpClientSelection httpClientSelection;
        long j;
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
            String stringTrait = this.mediationTraitsMetadataReader.getStringTrait(MediationTraitsMetadataReader.USE_HTTP_CLIENT);
            if (stringTrait != null) {
                try {
                    l32.a aVar = l32.b;
                    String upperCase = stringTrait.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    objB = l32.b(HttpClientSelection.valueOf(upperCase));
                } catch (Throwable th) {
                    l32.a aVar2 = l32.b;
                    objB = l32.b(n32.a(th));
                }
                if (l32.g(objB)) {
                    objB = null;
                }
                HttpClientSelection httpClientSelection2 = (HttpClientSelection) objB;
                if (httpClientSelection2 == null) {
                    httpClientSelection2 = HttpClientSelection.CRONET_WITHOUT_QUIC;
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_cronet_fallback_available", (Double) null, cc1.f(xx2.a("available", String.valueOf(this.isCronetFallbackAvailable.invoke()))), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
                Long longTrait = this.mediationTraitsMetadataReader.getLongTrait(MediationTraitsMetadataReader.HTTP_CLIENT_FETCH_TIMEOUT_MS);
                if (longTrait == null) {
                    jLongValue = 500;
                    long jB = yv2.a.b();
                    AndroidHttpClientProvider$createHttpClient$client$1 androidHttpClientProvider$createHttpClient$client$1 = new AndroidHttpClientProvider$createHttpClient$client$1(httpClientSelection2, this, null);
                    anonymousClass1.L$0 = httpClientSelection2;
                    anonymousClass1.J$0 = jB;
                    anonymousClass1.label = 1;
                    objE = fw2.e(jLongValue, androidHttpClientProvider$createHttpClient$client$1, anonymousClass1);
                    if (objE != objF) {
                        return objF;
                    }
                    httpClientSelection = httpClientSelection2;
                    obj = objE;
                    j = jB;
                } else {
                    if (longTrait.longValue() <= 0) {
                        longTrait = null;
                    }
                    if (longTrait != null) {
                        jLongValue = longTrait.longValue();
                    }
                    long jB2 = yv2.a.b();
                    AndroidHttpClientProvider$createHttpClient$client$1 androidHttpClientProvider$createHttpClient$client$12 = new AndroidHttpClientProvider$createHttpClient$client$1(httpClientSelection2, this, null);
                    anonymousClass1.L$0 = httpClientSelection2;
                    anonymousClass1.J$0 = jB2;
                    anonymousClass1.label = 1;
                    objE = fw2.e(jLongValue, androidHttpClientProvider$createHttpClient$client$12, anonymousClass1);
                    if (objE != objF) {
                    }
                }
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = anonymousClass1.J$0;
            httpClientSelection = (HttpClientSelection) anonymousClass1.L$0;
            n32.b(obj);
        }
        HttpClient httpClient = (HttpClient) obj;
        double dR = s80.R(yv2.a.f(j), w80.d);
        if (es2.R(httpClientSelection.name(), "CRONET", false, 2, null)) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, httpClient == null ? "native_cronet_timeout" : httpClient instanceof CronetClient ? "native_cronet_success_time" : "native_cronet_failure_time", fn.b(dR), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
        }
        return httpClient == null ? getOkHttp3Client() : httpClient;
    }

    public final OkHttp3Client getOkHttp3Client() {
        return new OkHttp3Client(this.dispatchers, new am1());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.HttpClientProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(r10 r10Var) throws Throwable {
        C01001 c01001;
        ng1 ng1Var;
        ng1 ng1Var2;
        if (r10Var instanceof C01001) {
            c01001 = (C01001) r10Var;
            int i = c01001.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01001.label = i - Integer.MIN_VALUE;
            } else {
                c01001 = new C01001(r10Var);
            }
        }
        Object obj = c01001.result;
        Object objF = xz0.f();
        int i2 = c01001.label;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.mutex;
                c01001.L$0 = ng1Var;
                c01001.label = 1;
                if (ng1Var.c((Object) null, c01001) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) c01001.L$0;
                try {
                    n32.b(obj);
                    HttpClient httpClient = (HttpClient) obj;
                    this.cachedClient = httpClient;
                    ng1Var2.b((Object) null);
                    return httpClient;
                } catch (Throwable th) {
                    th = th;
                    ng1Var2.b((Object) null);
                    throw th;
                }
            }
            ng1 ng1Var3 = (ng1) c01001.L$0;
            n32.b(obj);
            ng1Var = ng1Var3;
            HttpClient httpClient2 = this.cachedClient;
            if (httpClient2 != null) {
                ng1Var.b((Object) null);
                return httpClient2;
            }
            c01001.L$0 = ng1Var;
            c01001.label = 2;
            Object objCreateHttpClient = createHttpClient(c01001);
            if (objCreateHttpClient != objF) {
                ng1Var2 = ng1Var;
                obj = objCreateHttpClient;
                HttpClient httpClient3 = (HttpClient) obj;
                this.cachedClient = httpClient3;
                ng1Var2.b((Object) null);
                return httpClient3;
            }
            return objF;
        } catch (Throwable th2) {
            th = th2;
            ng1Var2 = ng1Var;
            ng1Var2.b((Object) null);
            throw th;
        }
    }
}
