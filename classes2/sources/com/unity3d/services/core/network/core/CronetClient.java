package com.unity3d.services.core.network.core;

import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.RequestType;
import defpackage.bn0;
import defpackage.d50;
import defpackage.es2;
import defpackage.fd0;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.nm0;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.t40;
import defpackage.wz0;
import defpackage.xp;
import defpackage.xz0;
import defpackage.zn;
import defpackage.zp;
import defpackage.zr2;
import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetException;
import org.chromium.net.NetworkException;
import org.chromium.net.UploadDataProviders;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CronetClient implements HttpClient {
    public static final Companion Companion = new Companion(null);
    private static final String MSG_CONNECTION_FAILED = "Network request failed";
    private static final String MSG_CONNECTION_TIMEOUT = "Network request timed out";
    private static final String NETWORK_CLIENT_CRONET = "cronet";
    private final ISDKDispatchers dispatchers;
    private final CronetEngine engine;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.core.network.core.CronetClient$executeBlocking$1", f = "CronetClient.kt", l = {37}, m = "invokeSuspend")
    /* renamed from: com.unity3d.services.core.network.core.CronetClient$executeBlocking$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ HttpRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HttpRequest httpRequest, r10 r10Var) {
            super(2, r10Var);
            this.$request = httpRequest;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return CronetClient.this.new AnonymousClass1(this.$request, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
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
            CronetClient cronetClient = CronetClient.this;
            HttpRequest httpRequest = this.$request;
            this.label = 1;
            Object objExecute$default = HttpClient.DefaultImpls.execute$default(cronetClient, httpRequest, false, this, 2, null);
            return objExecute$default == objF ? objF : objExecute$default;
        }
    }

    public CronetClient(CronetEngine cronetEngine, ISDKDispatchers iSDKDispatchers) {
        cronetEngine.getClass();
        iSDKDispatchers.getClass();
        this.engine = cronetEngine;
        this.dispatchers = iSDKDispatchers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildUrl(HttpRequest httpRequest) {
        return es2.x0(es2.b1(httpRequest.getBaseURL(), '/') + '/' + es2.b1(httpRequest.getPath(), '/'), "/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getContentSize(UrlResponseInfo urlResponseInfo) {
        String str;
        Long lS;
        List list = (List) urlResponseInfo.getAllHeaders().get("Content-Length");
        if (list == null || (str = (String) list.get(0)) == null || (lS = zr2.s(str)) == null) {
            return -1L;
        }
        return lS.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getPriority(int i) {
        if (i == 0) {
            return 4;
        }
        if (i != 1) {
            return i != 2 ? 1 : 2;
        }
        return 3;
    }

    @Override // com.unity3d.services.core.network.core.HttpClient
    public Object execute(HttpRequest httpRequest, final boolean z, r10 r10Var) {
        byte[] bytes;
        final PipedOutputStream pipedOutputStream = z ? new PipedOutputStream() : null;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final zp zpVar = new zp(wz0.c(r10Var), 1);
        zpVar.G();
        UrlRequest.Builder builderNewUrlRequestBuilder = this.engine.newUrlRequestBuilder(buildUrl(httpRequest), new UnityAdsUrlRequestCallback() { // from class: com.unity3d.services.core.network.core.CronetClient$execute$2$callback$1
            public void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) throws IOException {
                super.onCanceled(urlRequest, urlResponseInfo);
                PipedOutputStream pipedOutputStream2 = pipedOutputStream;
                if (pipedOutputStream2 != null) {
                    pipedOutputStream2.close();
                }
                NetworkTimeoutException networkTimeoutException = new NetworkTimeoutException("Network request timed out", null, null, urlResponseInfo != null ? urlResponseInfo.getUrl() : null, urlResponseInfo != null ? urlResponseInfo.getNegotiatedProtocol() : null, null, "cronet", 38, null);
                if (atomicBoolean.getAndSet(true)) {
                    return;
                }
                xp xpVar = zpVar;
                l32.a aVar = l32.b;
                xpVar.resumeWith(l32.b(n32.a(networkTimeoutException)));
            }

            public void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) throws IOException {
                PipedOutputStream pipedOutputStream2 = pipedOutputStream;
                if (pipedOutputStream2 != null) {
                    pipedOutputStream2.close();
                }
                NetworkException networkException = cronetException instanceof NetworkException ? (NetworkException) cronetException : null;
                UnityAdsNetworkException unityAdsNetworkException = new UnityAdsNetworkException(OkHttp3Client.MSG_CONNECTION_FAILED, null, urlResponseInfo != null ? Integer.valueOf(urlResponseInfo.getHttpStatusCode()) : null, urlResponseInfo != null ? urlResponseInfo.getUrl() : null, urlResponseInfo != null ? urlResponseInfo.getNegotiatedProtocol() : null, networkException != null ? Integer.valueOf(networkException.getCronetInternalErrorCode()) : null, "cronet", 2, null);
                if (atomicBoolean.getAndSet(true)) {
                    return;
                }
                xp xpVar = zpVar;
                l32.a aVar = l32.b;
                xpVar.resumeWith(l32.b(n32.a(unityAdsNetworkException)));
            }

            @Override // com.unity3d.services.core.network.core.UnityAdsUrlRequestCallback
            public void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
                urlRequest.getClass();
                urlResponseInfo.getClass();
                byteBuffer.getClass();
                if (pipedOutputStream == null) {
                    super.onReadCompleted(urlRequest, urlResponseInfo, byteBuffer);
                    return;
                }
                if (!atomicBoolean.getAndSet(true)) {
                    xp xpVar = zpVar;
                    int httpStatusCode = urlResponseInfo.getHttpStatusCode();
                    Map allHeaders = urlResponseInfo.getAllHeaders();
                    allHeaders.getClass();
                    String url = urlResponseInfo.getUrl();
                    url.getClass();
                    PipedInputStream pipedInputStream = new PipedInputStream(pipedOutputStream);
                    String negotiatedProtocol = urlResponseInfo.getNegotiatedProtocol();
                    negotiatedProtocol.getClass();
                    xpVar.resumeWith(l32.b(new HttpResponse(pipedInputStream, httpStatusCode, allHeaders, url, negotiatedProtocol, "cronet", this.getContentSize(urlResponseInfo))));
                }
                byteBuffer.flip();
                try {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    pipedOutputStream.write(bArr);
                } catch (IOException e) {
                    DeviceLog.info("IOException during ByteBuffer read. Details: ", e);
                }
                byteBuffer.clear();
                urlRequest.read(byteBuffer);
            }

            @Override // com.unity3d.services.core.network.core.UnityAdsUrlRequestCallback
            public void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, byte[] bArr) throws IOException {
                PipedOutputStream pipedOutputStream2;
                urlRequest.getClass();
                urlResponseInfo.getClass();
                bArr.getClass();
                if (z && (pipedOutputStream2 = pipedOutputStream) != null) {
                    pipedOutputStream2.close();
                }
                if (atomicBoolean.getAndSet(true)) {
                    return;
                }
                xp xpVar = zpVar;
                int httpStatusCode = urlResponseInfo.getHttpStatusCode();
                Map allHeaders = urlResponseInfo.getAllHeaders();
                allHeaders.getClass();
                String url = urlResponseInfo.getUrl();
                url.getClass();
                String negotiatedProtocol = urlResponseInfo.getNegotiatedProtocol();
                negotiatedProtocol.getClass();
                xpVar.resumeWith(l32.b(new HttpResponse(bArr, httpStatusCode, allHeaders, url, negotiatedProtocol, "cronet", this.getContentSize(urlResponseInfo))));
            }
        }, fd0.a(this.dispatchers.getIo()));
        for (Map.Entry<String, List<String>> entry : httpRequest.getHeaders().entrySet()) {
            String key = entry.getKey();
            Iterator<T> it = entry.getValue().iterator();
            while (it.hasNext()) {
                builderNewUrlRequestBuilder.addHeader(key, (String) it.next());
            }
        }
        if (httpRequest.getMethod() == RequestType.POST) {
            Object body = httpRequest.getBody();
            if (body instanceof byte[]) {
                bytes = (byte[]) httpRequest.getBody();
            } else if (body instanceof String) {
                bytes = ((String) httpRequest.getBody()).getBytes(zs.b);
                bytes.getClass();
            } else {
                bytes = new byte[0];
            }
            builderNewUrlRequestBuilder.setUploadDataProvider(UploadDataProviders.create(bytes), fd0.a(this.dispatchers.getIo()));
        }
        final UrlRequest urlRequestBuild = builderNewUrlRequestBuilder.setHttpMethod(httpRequest.getMethod().toString()).setPriority(getPriority(httpRequest.getPriority())).build();
        zpVar.i(new nm0() { // from class: com.unity3d.services.core.network.core.CronetClient$execute$2$2
            @Override // defpackage.nm0
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return j03.a;
            }

            public final void invoke(Throwable th) {
                urlRequestBuild.cancel();
            }
        });
        urlRequestBuild.start();
        Object objA = zpVar.A();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA;
    }

    @Override // com.unity3d.services.core.network.core.HttpClient
    public HttpResponse executeBlocking(HttpRequest httpRequest) {
        httpRequest.getClass();
        return (HttpResponse) zn.e(this.dispatchers.getIo(), new AnonymousClass1(httpRequest, null));
    }

    public final void shutdown() {
        this.engine.shutdown();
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
