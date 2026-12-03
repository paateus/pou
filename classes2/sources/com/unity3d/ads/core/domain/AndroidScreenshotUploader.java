package com.unity3d.ads.core.domain;

import android.util.Base64;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.RequestType;
import defpackage.bn0;
import defpackage.d50;
import defpackage.dc1;
import defpackage.h20;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.sv;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.zn;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidScreenshotUploader {
    public static final String CONTENT_TYPE_HEADER = "Content-Type";
    public static final Companion Companion = new Companion(null);
    public static final String SCREENSHOT_PATH = "adviewer/screenshots";
    public static final String SESSION_TOKEN_HEADER = "uads_session_token";
    private static final int UPLOAD_TIMEOUT_MS = 10000;
    private final HttpClientProvider httpClientProvider;
    private final h20 ioDispatcher;
    private final Logger logger;
    private final SessionRepository sessionRepository;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidScreenshotUploader$invoke$2", f = "AndroidScreenshotUploader.kt", l = {50, 50}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidScreenshotUploader$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ byte[] $bytes;
        final /* synthetic */ String $contentType;
        final /* synthetic */ String $id;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, byte[] bArr, String str2, r10 r10Var) {
            super(2, r10Var);
            this.$id = str;
            this.$bytes = bArr;
            this.$contentType = str2;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidScreenshotUploader.this.new AnonymousClass2(this.$id, this.$bytes, this.$contentType, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objInvoke;
            HttpRequest httpRequest;
            Object objF = xz0.f();
            int i = this.label;
            try {
                if (i == 0) {
                    n32.b(obj);
                    String strEncodeToString = Base64.encodeToString(AndroidScreenshotUploader.this.sessionRepository.getSessionToken().toByteArray(), 2);
                    HttpRequest httpRequest2 = new HttpRequest(AndroidScreenshotUploader.this.sessionRepository.getGatewayUrl(), "adviewer/screenshots/" + this.$id, RequestType.POST, this.$bytes, dc1.l(xx2.a("Content-Type", sv.e(this.$contentType)), xx2.a("uads_session_token", sv.e(strEncodeToString))), null, null, this.$contentType, null, null, 10000, 10000, 10000, 0, false, null, null, 0, 254816, null);
                    HttpClientProvider httpClientProvider = AndroidScreenshotUploader.this.httpClientProvider;
                    this.L$0 = httpRequest2;
                    this.label = 1;
                    objInvoke = httpClientProvider.invoke(this);
                    if (objInvoke != objF) {
                        httpRequest = httpRequest2;
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            n32.b(obj);
                            return obj;
                        }
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    HttpRequest httpRequest3 = (HttpRequest) this.L$0;
                    n32.b(obj);
                    httpRequest = httpRequest3;
                    objInvoke = obj;
                }
                this.L$0 = null;
                this.label = 2;
                Object objExecute$default = HttpClient.DefaultImpls.execute$default((HttpClient) objInvoke, httpRequest, false, this, 2, null);
                return objExecute$default == objF ? objF : objExecute$default;
            } catch (Exception e) {
                AndroidScreenshotUploader.this.logger.error("Screenshot upload failed for " + this.$id, e);
                return j03.a;
            }
        }
    }

    public AndroidScreenshotUploader(h20 h20Var, HttpClientProvider httpClientProvider, SessionRepository sessionRepository, Logger logger) {
        h20Var.getClass();
        httpClientProvider.getClass();
        sessionRepository.getClass();
        logger.getClass();
        this.ioDispatcher = h20Var;
        this.httpClientProvider = httpClientProvider;
        this.sessionRepository = sessionRepository;
        this.logger = logger;
    }

    public final Object invoke(String str, byte[] bArr, String str2, r10 r10Var) {
        Object objG = zn.g(this.ioDispatcher, new AnonymousClass2(str, bArr, str2, null), r10Var);
        return objG == xz0.f() ? objG : j03.a;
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
