package com.unity3d.ads.core.data.datasource;

import com.unity3d.ads.core.data.model.CacheError;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CacheSource;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.GetFileExtensionFromUrl;
import com.unity3d.ads.core.domain.HttpClientProvider;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.HttpResponseKt;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.bw;
import defpackage.c12;
import defpackage.cc1;
import defpackage.cn0;
import defpackage.d12;
import defpackage.es2;
import defpackage.fu;
import defpackage.h20;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s80;
import defpackage.sv;
import defpackage.u80;
import defpackage.xz0;
import defpackage.yv2;
import defpackage.zn;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidRemoteCacheDataSource implements CacheDataSource {
    private final CreateFile createFile;
    private final GetFileExtensionFromUrl getFileExtensionFromUrl;
    private final HttpClientProvider httpClientProvider;
    private final h20 ioDispatcher;
    private final SessionRepository sessionRepository;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFileInternal$2", f = "AndroidRemoteCacheDataSource.kt", l = {78, 79, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFileInternal$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ File $cachePath;
        final /* synthetic */ String $fileName;
        final /* synthetic */ int $intervalMs;
        final /* synthetic */ cn0 $onProgress;
        final /* synthetic */ Integer $priority;
        final /* synthetic */ String $url;
        int I$0;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        final /* synthetic */ AndroidRemoteCacheDataSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, AndroidRemoteCacheDataSource androidRemoteCacheDataSource, File file, String str2, Integer num, int i, cn0 cn0Var, r10 r10Var) {
            super(2, r10Var);
            this.$url = str;
            this.this$0 = androidRemoteCacheDataSource;
            this.$cachePath = file;
            this.$fileName = str2;
            this.$priority = num;
            this.$intervalMs = i;
            this.$onProgress = cn0Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$url, this.this$0, this.$cachePath, this.$fileName, this.$priority, this.$intervalMs, this.$onProgress, r10Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:111:0x037f, code lost:
        
            r3 = defpackage.fn.d(r29 + r2.a);
            r9 = defpackage.fn.d(r22);
            r46.L$0 = r8;
            r46.L$1 = r11;
            r46.L$2 = r6;
            r46.L$3 = r4;
            r46.L$4 = r2;
            r46.L$5 = r13;
            r46.L$6 = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:112:0x039a, code lost:
        
            r10 = r24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x039c, code lost:
        
            r46.L$7 = r10;
            r46.L$8 = r7;
            r46.L$9 = r14;
            r46.L$10 = r5;
            r46.L$11 = r15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:114:0x03a6, code lost:
        
            r24 = r2;
            r2 = r27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:115:0x03aa, code lost:
        
            r46.L$12 = r2;
            r46.L$13 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:116:0x03ae, code lost:
        
            r27 = r4;
            r31 = r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x03b4, code lost:
        
            r46.J$0 = r29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:118:0x03b6, code lost:
        
            r29 = r29;
            r4 = r22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:119:0x03ba, code lost:
        
            r46.J$1 = r4;
            r22 = r4;
            r4 = r28;
            r46.I$0 = r4;
            r46.label = 3;
            r3 = r0.invoke(r3, r9, r46);
         */
        /* JADX WARN: Code restructure failed: missing block: B:120:0x03c9, code lost:
        
            r9 = r26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:121:0x03cb, code lost:
        
            if (r3 != r9) goto L123;
         */
        /* JADX WARN: Code restructure failed: missing block: B:123:0x03ce, code lost:
        
            r5 = r4;
            r3 = r14;
            r4 = r27;
            r27 = r2;
            r2 = r24;
            r24 = r10;
            r10 = r15;
            r14 = r29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:137:0x0430, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:139:0x0436, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:140:0x0437, code lost:
        
            r29 = r29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:141:0x043a, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:143:0x043e, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:148:0x046a, code lost:
        
            r10 = r24;
            r24 = r2;
            r2 = r27;
            r27 = r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:149:0x0472, code lost:
        
            r0 = defpackage.j03.a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:151:0x0475, code lost:
        
            defpackage.fu.a(r2, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:152:0x0478, code lost:
        
            defpackage.fu.a(r15, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:153:0x047b, code lost:
        
            defpackage.fu.a(r10, null);
            r0 = defpackage.l32.b(defpackage.j03.a);
         */
        /* JADX WARN: Code restructure failed: missing block: B:154:0x0484, code lost:
        
            r2 = r24;
            r4 = r27;
            r9 = r29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:155:0x048c, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:156:0x048d, code lost:
        
            r12 = r24;
            r4 = r27;
            r2 = r29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:157:0x0494, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:158:0x0495, code lost:
        
            r2 = r0;
            r7 = r10;
            r12 = r24;
            r4 = r27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:160:0x049e, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:161:0x049f, code lost:
        
            r2 = r0;
            r7 = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:193:0x04f2, code lost:
        
            return new com.unity3d.ads.core.data.model.CacheResult.Failure(com.unity3d.ads.core.data.model.CacheError.NETWORK_ERROR, com.unity3d.ads.core.data.model.CacheSource.REMOTE, r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:195:0x04f9, code lost:
        
            if (r4.getStatusCode() != 206) goto L199;
         */
        /* JADX WARN: Code restructure failed: missing block: B:206:0x0528, code lost:
        
            r3 = new java.io.File(r46.$cachePath, r46.$fileName);
         */
        /* JADX WARN: Code restructure failed: missing block: B:208:0x0535, code lost:
        
            if (r3.exists() != false) goto L209;
         */
        /* JADX WARN: Code restructure failed: missing block: B:213:0x0545, code lost:
        
            throw new java.lang.IllegalStateException("Final file exists and could not be deleted before overwriting");
         */
        /* JADX WARN: Code restructure failed: missing block: B:214:0x0546, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:217:0x054c, code lost:
        
            if (r11.renameTo(r3) != false) goto L218;
         */
        /* JADX WARN: Code restructure failed: missing block: B:219:0x0552, code lost:
        
            if (r6.exists() != false) goto L220;
         */
        /* JADX WARN: Code restructure failed: missing block: B:224:0x0562, code lost:
        
            throw new java.lang.IllegalStateException("Could not delete Etag file after successful download");
         */
        /* JADX WARN: Code restructure failed: missing block: B:225:0x0563, code lost:
        
            r0 = defpackage.l32.b(defpackage.j03.a);
         */
        /* JADX WARN: Code restructure failed: missing block: B:227:0x0571, code lost:
        
            throw new java.lang.IllegalStateException("Could not rename temporary file to final file");
         */
        /* JADX WARN: Code restructure failed: missing block: B:228:0x0572, code lost:
        
            r5 = defpackage.l32.b;
            r0 = defpackage.l32.b(defpackage.n32.a(r0));
         */
        /* JADX WARN: Code restructure failed: missing block: B:229:0x057c, code lost:
        
            r0 = defpackage.l32.e(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:230:0x0580, code lost:
        
            if (r0 != null) goto L231;
         */
        /* JADX WARN: Code restructure failed: missing block: B:232:0x058b, code lost:
        
            return new com.unity3d.ads.core.data.model.CacheResult.Failure(com.unity3d.ads.core.data.model.CacheError.FILE_STATE_WRONG, com.unity3d.ads.core.data.model.CacheSource.REMOTE, r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:233:0x058c, code lost:
        
            r0 = r46.$url;
            r5 = r46.$fileName;
            r6 = r46.this$0.getFileExtensionFromUrl.invoke(r46.$url);
         */
        /* JADX WARN: Code restructure failed: missing block: B:234:0x059e, code lost:
        
            if (r6 == null) goto L235;
         */
        /* JADX WARN: Code restructure failed: missing block: B:235:0x05a0, code lost:
        
            r20 = r25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:236:0x05a3, code lost:
        
            r20 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:237:0x05a5, code lost:
        
            r6 = r2.a;
            r23 = r4.getProtocol();
            r1 = r46.$priority;
         */
        /* JADX WARN: Code restructure failed: missing block: B:238:0x05ae, code lost:
        
            if (r1 != null) goto L239;
         */
        /* JADX WARN: Code restructure failed: missing block: B:239:0x05b0, code lost:
        
            r24 = r1.intValue();
         */
        /* JADX WARN: Code restructure failed: missing block: B:241:0x05bf, code lost:
        
            r24 = Integer.MAX_VALUE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:243:0x05cf, code lost:
        
            return new com.unity3d.ads.core.data.model.CacheResult.Success(new com.unity3d.ads.core.data.model.CachedFile(r0, r5, r3, r20, r6, r23, r24), com.unity3d.ads.core.data.model.CacheSource.REMOTE);
         */
        /* JADX WARN: Code restructure failed: missing block: B:245:0x05dc, code lost:
        
            return new com.unity3d.ads.core.data.model.CacheResult.Failure(com.unity3d.ads.core.data.model.CacheError.NETWORK_ERROR, com.unity3d.ads.core.data.model.CacheSource.REMOTE, null, 4, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:298:?, code lost:
        
            return r9;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:72:0x02ad, B:70:0x02a3], limit reached: 294 */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0366  */
        /* JADX WARN: Removed duplicated region for block: B:192:0x04e9  */
        /* JADX WARN: Removed duplicated region for block: B:194:0x04f3  */
        /* JADX WARN: Removed duplicated region for block: B:293:0x046a A[EDGE_INSN: B:293:0x046a->B:148:0x046a BREAK  A[LOOP:0: B:257:0x035b->B:147:0x0448], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x026c  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x028d  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x02b5  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x02b8  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x02da  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x02dd  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x02e0  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x02f1  */
        /* JADX WARN: Type inference failed for: r4v44, types: [java.io.Closeable] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x03ce -> B:267:0x03db). Please report as a decompilation issue!!! */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            long j;
            int i;
            Object objInvoke;
            File file;
            HttpRequest httpRequest;
            o20 o20Var;
            File file2;
            long j2;
            Object objExecute;
            o20 o20Var2;
            HttpResponse httpResponse;
            String strB1;
            InputStream inputStream;
            c12 c12Var;
            d12 d12Var;
            long j3;
            String str;
            Throwable th;
            byte[] bArr;
            Throwable th2;
            long j4;
            Closeable closeable;
            long j5;
            long j6;
            Object obj2;
            cn0 cn0Var;
            int i2;
            c12 c12Var2;
            wn wnVarC;
            wn wnVar;
            c12 c12Var3;
            InputStream inputStream2;
            String str2;
            Throwable thE;
            HttpResponse httpResponse2;
            c12 c12Var4;
            InputStream inputStream3;
            wn wnVar2;
            Throwable th3;
            int i3;
            c12 c12Var5;
            Object obj3;
            int i4;
            byte[] bArr2;
            c12 c12Var6;
            Closeable closeable2;
            c12 c12Var7;
            byte[] bArr3;
            File file3;
            InputStream inputStream4;
            Object objF = xz0.f();
            int i5 = this.label;
            if (i5 == 0) {
                j = 0;
                i = 0;
                n32.b(obj);
                o20 o20Var3 = (o20) this.L$0;
                String str3 = this.$url;
                if (str3 == null || str3.length() == 0) {
                    return new CacheResult.Failure(CacheError.MALFORMED_URL, CacheSource.REMOTE, null, 4, null);
                }
                if (this.this$0.sessionRepository.getFeatureFlags().getEnsureCacheFolderExistences()) {
                    boolean zExists = this.$cachePath.exists();
                    File file4 = this.$cachePath;
                    if (zExists) {
                        if (!file4.isDirectory()) {
                            return new CacheResult.Failure(CacheError.FILE_IO_ERROR, CacheSource.REMOTE, null, 4, null);
                        }
                    } else if (!file4.mkdirs() && !this.$cachePath.isDirectory()) {
                        return new CacheResult.Failure(CacheError.FILE_IO_ERROR, CacheSource.REMOTE, null, 4, null);
                    }
                }
                File fileInvoke = this.this$0.createFile.invoke(this.$cachePath, this.$fileName + ".part");
                if (!fileInvoke.exists()) {
                    fileInvoke.createNewFile();
                }
                long length = fileInvoke.length();
                File fileInvoke2 = this.this$0.createFile.invoke(this.$cachePath, this.$fileName + ".etag");
                File file5 = fileInvoke2.exists() ? fileInvoke2 : null;
                String strK = file5 != null ? mg0.k(file5, (Charset) null, 1, (Object) null) : null;
                Map mapC = cc1.c();
                if (length > 0) {
                    mapC.put("Range", sv.e("bytes=" + length + '-'));
                }
                if (strK != null) {
                    mapC.put("If-Range", sv.e("\"" + strK + '\"'));
                }
                Map mapB = cc1.b(mapC);
                Integer num = this.$priority;
                HttpRequest httpRequest2 = new HttpRequest(this.$url, null, null, null, mapB, null, null, null, null, null, 0, 0, 0, 0, false, null, null, num != null ? num.intValue() : Integer.MAX_VALUE, 131054, null);
                HttpClientProvider httpClientProvider = this.this$0.httpClientProvider;
                this.L$0 = o20Var3;
                this.L$1 = fileInvoke;
                this.L$2 = fileInvoke2;
                this.L$3 = httpRequest2;
                this.J$0 = length;
                this.label = 1;
                objInvoke = httpClientProvider.invoke(this);
                if (objInvoke != objF) {
                    file = fileInvoke2;
                    httpRequest = httpRequest2;
                    o20Var = o20Var3;
                    file2 = fileInvoke;
                    j2 = length;
                }
                return objF;
            }
            if (i5 == 1) {
                j = 0;
                i = 0;
                j2 = this.J$0;
                httpRequest = (HttpRequest) this.L$3;
                file = (File) this.L$2;
                File file6 = (File) this.L$1;
                o20 o20Var4 = (o20) this.L$0;
                n32.b(obj);
                o20Var = o20Var4;
                file2 = file6;
                objInvoke = obj;
            } else if (i5 == 2) {
                j = 0;
                i = 0;
                j2 = this.J$0;
                File file7 = (File) this.L$2;
                File file8 = (File) this.L$1;
                o20Var2 = (o20) this.L$0;
                n32.b(obj);
                file2 = file8;
                file = file7;
                objExecute = obj;
                httpResponse = (HttpResponse) objExecute;
                if (HttpResponseKt.isSuccessful(httpResponse)) {
                    return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, new Exception("Request failed with status code " + httpResponse.getStatusCode()));
                }
                List<String> list = httpResponse.getHeaders().get("ETag");
                if (list != null && (str2 = (String) bw.W(list)) != null) {
                    char[] cArr = new char[1];
                    cArr[i] = '\"';
                    strB1 = es2.b1(str2, cArr);
                    if (strB1 == null) {
                    }
                    if (strB1.length() <= 0) {
                        strB1 = null;
                    }
                    if (strB1 != null) {
                        mg0.m(file, strB1, (Charset) null, 2, (Object) null);
                        j03 j03Var = j03.a;
                    }
                    if (j2 > j && httpResponse.getStatusCode() == 200) {
                        file2.delete();
                        file2.createNewFile();
                        j2 = j;
                    }
                    Object body = httpResponse.getBody();
                    inputStream = !(body instanceof InputStream) ? (InputStream) body : null;
                    if (inputStream != null) {
                        return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, new Exception("Response body is not an InputStream"));
                    }
                    long contentSize = (httpResponse.getStatusCode() != 206 || httpResponse.getContentSize() <= j) ? httpResponse.getContentSize() : httpResponse.getContentSize() + j2;
                    c12Var = new c12();
                    d12Var = new d12();
                    long jB = yv2.a.b();
                    s80.a aVar = s80.b;
                    j3 = j2;
                    d12Var.a = yv2.a.p(jB, u80.s(this.$intervalMs, w80.d));
                    cn0 cn0Var2 = this.$onProgress;
                    int i6 = this.$intervalMs;
                    try {
                        l32.a aVar2 = l32.b;
                        try {
                            bArr = new byte[8192];
                            c12 c12Var8 = new c12();
                            Closeable closeableA = bm1.a(file2);
                            try {
                                j5 = contentSize;
                                j6 = j3;
                                obj2 = objF;
                                cn0Var = cn0Var2;
                                i2 = i6;
                                c12Var2 = c12Var;
                                wnVarC = bm1.c(closeableA);
                                wnVar = wnVarC;
                                str = "";
                                c12Var3 = c12Var8;
                                closeable = closeableA;
                                inputStream2 = inputStream;
                                while (true) {
                                    i3 = inputStream.read(bArr);
                                    c12Var3.a = i3;
                                    j4 = j6;
                                    if (i3 != -1) {
                                    }
                                    i2 = i2;
                                    obj2 = obj2;
                                    httpResponse = httpResponse;
                                    c12Var3 = c12Var3;
                                    i = 0;
                                    wnVar = wnVar;
                                    c12Var2 = c12Var2;
                                    inputStream2 = inputStream2;
                                    j6 = j4;
                                }
                                c12Var4 = c12Var2;
                                wn wnVar3 = wnVar;
                                httpResponse2 = httpResponse;
                                wnVar2 = wnVar3;
                                inputStream3 = inputStream;
                                th3 = th;
                            } catch (Throwable th4) {
                                str = "";
                                th2 = th4;
                                j4 = j3;
                                closeable = closeableA;
                                throw th2;
                            }
                        } catch (Throwable th5) {
                            str = "";
                            th = th5;
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        str = "";
                        long j7 = j3;
                        l32.a aVar3 = l32.b;
                        Object objB = l32.b(n32.a(th));
                        long j8 = j7;
                        c12 c12Var9 = c12Var;
                        thE = l32.e(objB);
                        if (thE != null) {
                        }
                    }
                    throw th3;
                }
                strB1 = "";
                if (strB1.length() <= 0) {
                }
                if (strB1 != null) {
                }
                if (j2 > j) {
                    file2.delete();
                    file2.createNewFile();
                    j2 = j;
                }
                Object body2 = httpResponse.getBody();
                if (!(body2 instanceof InputStream)) {
                }
                if (inputStream != null) {
                }
            } else {
                if (i5 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i7 = this.I$0;
                long j9 = this.J$1;
                long j10 = this.J$0;
                wn wnVar4 = (wn) this.L$13;
                wn wnVar5 = (Closeable) this.L$12;
                j = 0;
                Closeable closeable3 = (Closeable) this.L$11;
                c12 c12Var10 = (c12) this.L$10;
                byte[] bArr4 = (byte[]) this.L$9;
                InputStream inputStream5 = (InputStream) this.L$8;
                ?? r4 = (Closeable) this.L$7;
                cn0 cn0Var3 = (cn0) this.L$6;
                d12 d12Var2 = (d12) this.L$5;
                c12Var4 = (c12) this.L$4;
                HttpResponse httpResponse3 = (HttpResponse) this.L$3;
                File file9 = (File) this.L$2;
                File file10 = (File) this.L$1;
                o20 o20Var5 = (o20) this.L$0;
                try {
                    n32.b(obj);
                    c12Var5 = c12Var10;
                    wnVarC = wnVar4;
                    inputStream = inputStream5;
                    bArr2 = bArr4;
                    o20Var2 = o20Var5;
                    c12Var6 = c12Var4;
                    inputStream2 = r4;
                    httpResponse = httpResponse3;
                    str = "";
                    i4 = i7;
                    obj3 = objF;
                    closeable2 = closeable3;
                    cn0Var = cn0Var3;
                    d12Var = d12Var2;
                    file2 = file10;
                    wnVar = wnVar5;
                    j5 = j9;
                    file = file9;
                } catch (Throwable th7) {
                    th3 = th7;
                    wnVar2 = wnVar5;
                    j4 = j10;
                    file = file9;
                    closeable = closeable3;
                    file2 = file10;
                    httpResponse2 = httpResponse3;
                    str = "";
                    inputStream3 = r4;
                }
                try {
                    try {
                        try {
                            try {
                                long jB2 = yv2.a.b();
                                s80.a aVar4 = s80.b;
                                cn0 cn0Var4 = cn0Var;
                                d12Var.a = yv2.a.p(jB2, u80.s(i4, w80.d));
                                c12Var2 = c12Var7;
                                cn0Var = cn0Var4;
                                file = file3;
                                inputStream = inputStream4;
                                i = 0;
                                obj2 = obj3;
                                i2 = i4;
                                c12Var3 = c12Var5;
                                closeable = closeable2;
                                j6 = j10;
                                bArr = bArr3;
                                while (true) {
                                    try {
                                        i3 = inputStream.read(bArr);
                                        c12Var3.a = i3;
                                        j4 = j6;
                                        if (i3 != -1) {
                                            break;
                                        }
                                        try {
                                            wnVarC.write(bArr, i, i3);
                                            wnVarC.flush();
                                            c12Var2.a += c12Var3.a;
                                            if (cn0Var != null && yv2.a.j(d12Var.a)) {
                                                break;
                                            }
                                            i2 = i2;
                                            obj2 = obj2;
                                            httpResponse = httpResponse;
                                            c12Var3 = c12Var3;
                                            i = 0;
                                            wnVar = wnVar;
                                            c12Var2 = c12Var2;
                                            inputStream2 = inputStream2;
                                            j6 = j4;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            InputStream inputStream6 = inputStream2;
                                            c12Var4 = c12Var2;
                                            wn wnVar32 = wnVar;
                                            httpResponse2 = httpResponse;
                                            wnVar2 = wnVar32;
                                            inputStream3 = inputStream6;
                                            th3 = th;
                                            throw th3;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        j4 = j6;
                                    }
                                }
                                c12Var4 = c12Var2;
                                wn wnVar322 = wnVar;
                                httpResponse2 = httpResponse;
                                wnVar2 = wnVar322;
                                inputStream3 = inputStream6;
                                th3 = th;
                            } catch (Throwable th10) {
                                th = th10;
                                th3 = th;
                                wnVar2 = wnVar;
                                httpResponse2 = httpResponse;
                                j4 = j10;
                                inputStream3 = inputStream2;
                                c12Var4 = c12Var7;
                                closeable = closeable2;
                                throw th3;
                            }
                            c12Var7 = c12Var6;
                            bArr3 = bArr2;
                        } catch (Throwable th11) {
                            th = th11;
                            c12Var7 = c12Var6;
                        }
                    } catch (Throwable th12) {
                        th3 = th12;
                        wnVar2 = wnVar;
                        file = file3;
                        httpResponse2 = httpResponse;
                        j4 = j10;
                        inputStream3 = inputStream2;
                        c12Var4 = c12Var7;
                        closeable = closeable2;
                        throw th3;
                    }
                    throw th3;
                } catch (Throwable th13) {
                    try {
                        fu.a(wnVar2, th3);
                        throw th13;
                    } catch (Throwable th14) {
                        th2 = th14;
                        inputStream = inputStream3;
                        c12Var = c12Var4;
                        httpResponse = httpResponse2;
                        try {
                            throw th2;
                        } catch (Throwable th15) {
                            try {
                                fu.a(closeable, th2);
                                throw th15;
                            } catch (Throwable th16) {
                                th = th16;
                                j3 = j4;
                                try {
                                    throw th;
                                } catch (Throwable th17) {
                                    try {
                                        fu.a(inputStream, th);
                                        throw th17;
                                    } catch (Throwable th18) {
                                        th = th18;
                                        long j72 = j3;
                                        l32.a aVar32 = l32.b;
                                        Object objB2 = l32.b(n32.a(th));
                                        long j82 = j72;
                                        c12 c12Var92 = c12Var;
                                        thE = l32.e(objB2);
                                        if (thE != null) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                file3 = file;
                inputStream4 = inputStream;
            }
            this.L$0 = o20Var;
            this.L$1 = file2;
            this.L$2 = file;
            this.L$3 = null;
            this.J$0 = j2;
            this.label = 2;
            objExecute = ((HttpClient) objInvoke).execute(httpRequest, true, this);
            if (objExecute != objF) {
                o20Var2 = o20Var;
                httpResponse = (HttpResponse) objExecute;
                if (HttpResponseKt.isSuccessful(httpResponse)) {
                }
            }
            return objF;
        }
    }

    public AndroidRemoteCacheDataSource(h20 h20Var, CreateFile createFile, GetFileExtensionFromUrl getFileExtensionFromUrl, HttpClientProvider httpClientProvider, SessionRepository sessionRepository) {
        h20Var.getClass();
        createFile.getClass();
        getFileExtensionFromUrl.getClass();
        httpClientProvider.getClass();
        sessionRepository.getClass();
        this.ioDispatcher = h20Var;
        this.createFile = createFile;
        this.getFileExtensionFromUrl = getFileExtensionFromUrl;
        this.httpClientProvider = httpClientProvider;
        this.sessionRepository = sessionRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getFileInternal(File file, String str, String str2, Integer num, int i, cn0 cn0Var, r10 r10Var) {
        return zn.g(this.ioDispatcher, new AnonymousClass2(str2, this, file, str, num, i, cn0Var, null), r10Var);
    }

    @Override // com.unity3d.ads.core.data.datasource.CacheDataSource
    public Object getFile(File file, String str, String str2, Integer num, int i, cn0 cn0Var, r10 r10Var) {
        return getFileInternal(file, str, str2, num, i, cn0Var, r10Var);
    }
}
