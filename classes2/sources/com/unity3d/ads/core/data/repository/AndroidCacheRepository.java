package com.unity3d.ads.core.data.repository;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.CacheDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CachedFile;
import com.unity3d.ads.core.data.repository.AndroidCacheRepository;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.GetAssetFileName;
import com.unity3d.ads.core.domain.GetCacheDirectory;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.work.DownloadPriorityQueue;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ax;
import defpackage.bn0;
import defpackage.cc1;
import defpackage.cn0;
import defpackage.cx;
import defpackage.dc1;
import defpackage.fn;
import defpackage.h20;
import defpackage.i81;
import defpackage.j03;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.m20;
import defpackage.n32;
import defpackage.ng0;
import defpackage.nm0;
import defpackage.nn0;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rk1;
import defpackage.s10;
import defpackage.x82;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import defpackage.zn;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidCacheRepository implements CacheRepository {
    private final g81 cacheDir$delegate;
    private final CleanupDirectory cleanupDirectory;
    private final Context context;
    private final CreateFile createFile;
    private final DownloadPriorityQueue downloadPriorityQueue;
    private final GetAssetFileName getAssetFileName;
    private final GetCacheDirectory getCacheDirectory;
    private final CacheDataSource localCacheDataSource;
    private final CacheDataSource remoteCacheDataSource;
    private final o20 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final g81 webviewCacheDir$delegate;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$clearCache$2", f = "AndroidCacheRepository.kt", l = {144}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$clearCache$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        long J$0;
        boolean Z$0;
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidCacheRepository.this.new AnonymousClass2(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0180 A[Catch: Exception -> 0x017e, TryCatch #0 {Exception -> 0x017e, blocks: (B:36:0x0147, B:39:0x0158, B:47:0x0197, B:42:0x0180, B:44:0x018c, B:46:0x018f), top: B:55:0x0147 }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x018c A[Catch: Exception -> 0x017e, TryCatch #0 {Exception -> 0x017e, blocks: (B:36:0x0147, B:39:0x0158, B:47:0x0197, B:42:0x0180, B:44:0x018c, B:46:0x018f), top: B:55:0x0147 }] */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean cleanCache;
            long jB;
            Object cacheSize;
            long j;
            File[] fileArrListFiles;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                cleanCache = AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().getDebugSettings().getCleanCache();
                jB = yv2.a.b();
                AndroidCacheRepository androidCacheRepository = AndroidCacheRepository.this;
                this.Z$0 = cleanCache;
                this.J$0 = jB;
                this.label = 1;
                cacheSize = androidCacheRepository.getCacheSize(this);
                if (cacheSize == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j2 = this.J$0;
                boolean z = this.Z$0;
                n32.b(obj);
                jB = j2;
                cacheSize = obj;
                cleanCache = z;
            }
            long jLongValue = ((Number) cacheSize).longValue();
            try {
                if (!cleanCache) {
                    try {
                        if (AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().hasCachedAssetsConfiguration()) {
                            NativeConfigurationOuterClass.CachedAssetsConfiguration cachedAssetsConfiguration = AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().getCachedAssetsConfiguration();
                            j = 1024;
                            AndroidCacheRepository.this.cleanupDirectory.invoke(AndroidCacheRepository.this.getCacheDir(), cachedAssetsConfiguration.getMaxCachedAssetSizeMb(), cachedAssetsConfiguration.getMaxCachedAssetAgeMs());
                        } else {
                            j = 1024;
                            File[] fileArrListFiles2 = AndroidCacheRepository.this.getCacheDir().listFiles();
                            if (fileArrListFiles2 != null) {
                                for (File file : fileArrListFiles2) {
                                    file.delete();
                                }
                            }
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidCacheRepository.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_ASSETS_SUCCESS_TIME, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB))), (Map) null, cc1.f(xx2.a("size_kb", fn.c((int) (jLongValue / j)))), (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 244, (Object) null);
                    } catch (Throwable th) {
                        th = th;
                        j = 1024;
                        SendDiagnosticEvent sendDiagnosticEvent = AndroidCacheRepository.this.sendDiagnosticEvent;
                        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_ASSETS_FAILURE_TIME;
                        double dElapsedMillis = TimeExtensionsKt.elapsedMillis(yv2.a.a(jB));
                        Map mapF = cc1.f(xx2.a("size_kb", fn.c((int) (jLongValue / j))));
                        lo1 lo1VarA = xx2.a("reason", th.getClass().getSimpleName());
                        String message = th.getMessage();
                        if (message == null) {
                            message = th.getClass().getSimpleName();
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, fn.b(dElapsedMillis), dc1.l(lo1VarA, xx2.a("reason_debug", message)), mapF, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 240, (Object) null);
                        long jB2 = yv2.a.b();
                        if (cleanCache) {
                        }
                        return j03.a;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            long jB22 = yv2.a.b();
            if (cleanCache) {
                try {
                    if (AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().hasCachedWebviewFilesConfiguration()) {
                        NativeConfigurationOuterClass.CachedAssetsConfiguration cachedWebviewFilesConfiguration = AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().getCachedWebviewFilesConfiguration();
                        AndroidCacheRepository.this.cleanupDirectory.invoke(AndroidCacheRepository.this.getWebviewCacheDir(), cachedWebviewFilesConfiguration.getMaxCachedAssetSizeMb(), cachedWebviewFilesConfiguration.getMaxCachedAssetAgeMs());
                        SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidCacheRepository.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_WEBVIEW_SUCCESS_TIME, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB22))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                    } else {
                        fileArrListFiles = AndroidCacheRepository.this.getWebviewCacheDir().listFiles();
                        if (fileArrListFiles != null) {
                            for (File file2 : fileArrListFiles) {
                                file2.delete();
                            }
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidCacheRepository.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_WEBVIEW_SUCCESS_TIME, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB22))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                    }
                } catch (Exception e) {
                    SendDiagnosticEvent sendDiagnosticEvent2 = AndroidCacheRepository.this.sendDiagnosticEvent;
                    DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType2 = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_WEBVIEW_FAILURE_TIME;
                    Double dB = fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB22)));
                    lo1 lo1VarA2 = xx2.a("reason", e.getClass().getSimpleName());
                    String message2 = e.getMessage();
                    if (message2 == null) {
                        message2 = e.getClass().getSimpleName();
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, diagnosticEventType2, dB, dc1.l(lo1VarA2, xx2.a("reason_debug", message2)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                }
            } else {
                fileArrListFiles = AndroidCacheRepository.this.getWebviewCacheDir().listFiles();
                if (fileArrListFiles != null) {
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidCacheRepository.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_WEBVIEW_SUCCESS_TIME, fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB22))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository", f = "AndroidCacheRepository.kt", l = {Sdk.SDKError.Reason.INVALID_CONFIG_RESPONSE_VALUE}, m = "doesFileExist")
    /* renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$doesFileExist$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidCacheRepository.this.doesFileExist(null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getCacheSize$2", f = "AndroidCacheRepository.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getCacheSize$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00862 extends lt2 implements bn0 {
        int label;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getCacheSize$2$1, reason: invalid class name */
        public /* synthetic */ class AnonymousClass1 extends nn0 implements nm0 {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1, File.class, "isFile", "isFile()Z", 0);
            }

            @Override // defpackage.nm0
            public final Boolean invoke(File file) {
                file.getClass();
                return Boolean.valueOf(file.isFile());
            }
        }

        public C00862(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidCacheRepository.this.new C00862(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00862) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            Iterator it = x82.k(ng0.p(AndroidCacheRepository.this.getCacheDir(), null, 1, null), AnonymousClass1.INSTANCE).iterator();
            long length = 0;
            while (it.hasNext()) {
                length += ((File) it.next()).length();
            }
            return fn.d(length);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2", f = "AndroidCacheRepository.kt", l = {120, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00872 extends lt2 implements bn0 {
        final /* synthetic */ File $cacheDirectory;
        final /* synthetic */ String $url;
        Object L$0;
        int label;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @r40(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2$1", f = "AndroidCacheRepository.kt", l = {Sdk.SDKError.Reason.TPAT_ERROR_VALUE}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends lt2 implements nm0 {
            final /* synthetic */ File $cacheDirectory;
            final /* synthetic */ ax $fileResult;
            final /* synthetic */ String $filename;
            final /* synthetic */ String $url;
            int label;
            final /* synthetic */ AndroidCacheRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidCacheRepository androidCacheRepository, File file, String str, String str2, ax axVar, r10 r10Var) {
                super(1, r10Var);
                this.this$0 = androidCacheRepository;
                this.$cacheDirectory = file;
                this.$filename = str;
                this.$url = str2;
                this.$fileResult = axVar;
            }

            @Override // defpackage.ok
            public final r10 create(r10 r10Var) {
                return new AnonymousClass1(this.this$0, this.$cacheDirectory, this.$filename, this.$url, this.$fileResult, r10Var);
            }

            @Override // defpackage.nm0
            public final Object invoke(r10 r10Var) {
                return ((AnonymousClass1) create(r10Var)).invokeSuspend(j03.a);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                AnonymousClass1 anonymousClass1;
                Object objF = xz0.f();
                int i = this.label;
                if (i == 0) {
                    n32.b(obj);
                    CacheDataSource cacheDataSource = this.this$0.remoteCacheDataSource;
                    File file = this.$cacheDirectory;
                    String str = this.$filename;
                    String str2 = this.$url;
                    Integer numC = fn.c(0);
                    this.label = 1;
                    anonymousClass1 = this;
                    obj = CacheDataSource.DefaultImpls.getFile$default(cacheDataSource, file, str, str2, numC, 0, null, anonymousClass1, 48, null);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj);
                    anonymousClass1 = this;
                }
                anonymousClass1.$fileResult.L((CacheResult) obj);
                return j03.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00872(String str, File file, r10 r10Var) {
            super(2, r10Var);
            this.$url = str;
            this.$cacheDirectory = file;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidCacheRepository.this.new C00872(this.$url, this.$cacheDirectory, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00872) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            ax axVar;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                String filename = AndroidCacheRepository.this.getFilename(this.$url);
                ax axVarC = cx.c(null, 1, null);
                DownloadPriorityQueue downloadPriorityQueue = AndroidCacheRepository.this.downloadPriorityQueue;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(AndroidCacheRepository.this, this.$cacheDirectory, filename, this.$url, axVarC, null);
                this.L$0 = axVarC;
                this.label = 1;
                if (downloadPriorityQueue.invoke(0, anonymousClass1, this) != objF) {
                    axVar = axVarC;
                }
            }
            if (i != 1) {
                if (i == 2) {
                    n32.b(obj);
                    return obj;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            axVar = (ax) this.L$0;
            n32.b(obj);
            this.L$0 = null;
            this.label = 2;
            Object objG = axVar.G(this);
            return objG == objF ? objF : objG;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2", f = "AndroidCacheRepository.kt", l = {91, 98, Sdk.SDKError.Reason.INVALID_ASSET_URL_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00882 extends lt2 implements bn0 {
        final /* synthetic */ File $cacheDirectory;
        final /* synthetic */ int $intervalMs;
        final /* synthetic */ cn0 $onProgress;
        final /* synthetic */ int $priority;
        final /* synthetic */ String $url;
        Object L$0;
        int label;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @r40(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2$1", f = "AndroidCacheRepository.kt", l = {100, 107}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends lt2 implements nm0 {
            final /* synthetic */ File $cacheDirectory;
            final /* synthetic */ ax $fileResult;
            final /* synthetic */ String $filename;
            final /* synthetic */ int $intervalMs;
            final /* synthetic */ cn0 $onProgress;
            final /* synthetic */ int $priority;
            final /* synthetic */ String $url;
            int label;
            final /* synthetic */ AndroidCacheRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidCacheRepository androidCacheRepository, File file, String str, String str2, int i, ax axVar, int i2, cn0 cn0Var, r10 r10Var) {
                super(1, r10Var);
                this.this$0 = androidCacheRepository;
                this.$cacheDirectory = file;
                this.$filename = str;
                this.$url = str2;
                this.$priority = i;
                this.$fileResult = axVar;
                this.$intervalMs = i2;
                this.$onProgress = cn0Var;
            }

            @Override // defpackage.ok
            public final r10 create(r10 r10Var) {
                return new AnonymousClass1(this.this$0, this.$cacheDirectory, this.$filename, this.$url, this.$priority, this.$fileResult, this.$intervalMs, this.$onProgress, r10Var);
            }

            @Override // defpackage.nm0
            public final Object invoke(r10 r10Var) {
                return ((AnonymousClass1) create(r10Var)).invokeSuspend(j03.a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
            
                if (r15 == r0) goto L19;
             */
            @Override // defpackage.ok
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                AnonymousClass1 anonymousClass1;
                Object objF = xz0.f();
                int i = this.label;
                if (i == 0) {
                    n32.b(obj);
                    CacheDataSource cacheDataSource = this.this$0.localCacheDataSource;
                    File file = this.$cacheDirectory;
                    String str = this.$filename;
                    String str2 = this.$url;
                    Integer numC = fn.c(this.$priority);
                    this.label = 1;
                    obj = CacheDataSource.DefaultImpls.getFile$default(cacheDataSource, file, str, str2, numC, 0, null, this, 48, null);
                    anonymousClass1 = this;
                    if (obj != objF) {
                    }
                    return objF;
                }
                if (i != 1) {
                    if (i != 2) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj);
                    anonymousClass1 = this;
                    anonymousClass1.$fileResult.L((CacheResult) obj);
                    return j03.a;
                }
                n32.b(obj);
                anonymousClass1 = this;
                CacheResult cacheResult = (CacheResult) obj;
                if (cacheResult instanceof CacheResult.Success) {
                    anonymousClass1.$fileResult.L(cacheResult);
                    return j03.a;
                }
                CacheDataSource cacheDataSource2 = anonymousClass1.this$0.remoteCacheDataSource;
                File file2 = anonymousClass1.$cacheDirectory;
                String str3 = anonymousClass1.$filename;
                String str4 = anonymousClass1.$url;
                Integer numC2 = fn.c(anonymousClass1.$priority);
                int i2 = anonymousClass1.$intervalMs;
                cn0 cn0Var = anonymousClass1.$onProgress;
                anonymousClass1.label = 2;
                obj = cacheDataSource2.getFile(file2, str3, str4, numC2, i2, cn0Var, anonymousClass1);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00882(String str, File file, int i, int i2, cn0 cn0Var, r10 r10Var) {
            super(2, r10Var);
            this.$url = str;
            this.$cacheDirectory = file;
            this.$priority = i;
            this.$intervalMs = i2;
            this.$onProgress = cn0Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidCacheRepository.this.new C00882(this.$url, this.$cacheDirectory, this.$priority, this.$intervalMs, this.$onProgress, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00882) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x00ab A[RETURN] */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object file$default;
            String str;
            ax axVar;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                String filename = AndroidCacheRepository.this.getFilename(this.$url);
                CacheDataSource cacheDataSource = AndroidCacheRepository.this.localCacheDataSource;
                File file = this.$cacheDirectory;
                String str2 = this.$url;
                Integer numC = fn.c(this.$priority);
                this.L$0 = filename;
                this.label = 1;
                file$default = CacheDataSource.DefaultImpls.getFile$default(cacheDataSource, file, filename, str2, numC, 0, null, this, 48, null);
                if (file$default != objF) {
                    str = filename;
                }
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        n32.b(obj);
                        return obj;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                axVar = (ax) this.L$0;
                n32.b(obj);
                this.L$0 = null;
                this.label = 3;
                Object objG = axVar.G(this);
                return objG != objF ? objF : objG;
            }
            String str3 = (String) this.L$0;
            n32.b(obj);
            str = str3;
            file$default = obj;
            CacheResult cacheResult = (CacheResult) file$default;
            if (cacheResult instanceof CacheResult.Success) {
                return cacheResult;
            }
            ax axVarC = cx.c(null, 1, null);
            DownloadPriorityQueue downloadPriorityQueue = AndroidCacheRepository.this.downloadPriorityQueue;
            int i2 = this.$priority;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(AndroidCacheRepository.this, this.$cacheDirectory, str, this.$url, i2, axVarC, this.$intervalMs, this.$onProgress, null);
            this.L$0 = axVarC;
            this.label = 2;
            if (downloadPriorityQueue.invoke(i2, anonymousClass1, this) != objF) {
                axVar = axVarC;
                this.L$0 = null;
                this.label = 3;
                Object objG2 = axVar.G(this);
                if (objG2 != objF) {
                }
            }
        }
    }

    public AndroidCacheRepository(h20 h20Var, GetCacheDirectory getCacheDirectory, CacheDataSource cacheDataSource, CacheDataSource cacheDataSource2, Context context, SessionRepository sessionRepository, CleanupDirectory cleanupDirectory, DownloadPriorityQueue downloadPriorityQueue, CreateFile createFile, SendDiagnosticEvent sendDiagnosticEvent, GetAssetFileName getAssetFileName) {
        h20Var.getClass();
        getCacheDirectory.getClass();
        cacheDataSource.getClass();
        cacheDataSource2.getClass();
        context.getClass();
        sessionRepository.getClass();
        cleanupDirectory.getClass();
        downloadPriorityQueue.getClass();
        createFile.getClass();
        sendDiagnosticEvent.getClass();
        getAssetFileName.getClass();
        this.getCacheDirectory = getCacheDirectory;
        this.localCacheDataSource = cacheDataSource;
        this.remoteCacheDataSource = cacheDataSource2;
        this.context = context;
        this.sessionRepository = sessionRepository;
        this.cleanupDirectory = cleanupDirectory;
        this.downloadPriorityQueue = downloadPriorityQueue;
        this.createFile = createFile;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getAssetFileName = getAssetFileName;
        this.scope = p20.h(p20.h(p20.a(h20Var), new m20("CacheRepository")), rk1.b);
        this.cacheDir$delegate = i81.a(new lm0() { // from class: o7
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidCacheRepository.a(this.a);
            }
        });
        this.webviewCacheDir$delegate = i81.a(new lm0() { // from class: p7
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidCacheRepository.b(this.a);
            }
        });
    }

    public static File a(AndroidCacheRepository androidCacheRepository) {
        return androidCacheRepository.initCacheDir(UnityAdsConstants.DefaultUrls.CACHE_DIR_NAME);
    }

    public static File b(AndroidCacheRepository androidCacheRepository) {
        return androidCacheRepository.initCacheDir(UnityAdsConstants.DefaultUrls.CACHE_WEBVIEW_DIR_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getCacheDir() {
        return (File) this.cacheDir$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getFileFromRemote(File file, String str, r10 r10Var) {
        return zn.g(this.scope.getCoroutineContext(), new C00872(str, file, null), r10Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getFileInternal(File file, String str, JSONArray jSONArray, int i, int i2, cn0 cn0Var, r10 r10Var) {
        return zn.g(this.scope.getCoroutineContext(), new C00882(str, file, i, i2, cn0Var, null), r10Var);
    }

    public static /* synthetic */ Object getFileInternal$default(AndroidCacheRepository androidCacheRepository, File file, String str, JSONArray jSONArray, int i, int i2, cn0 cn0Var, r10 r10Var, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        int i4 = i2;
        if ((i3 & 32) != 0) {
            cn0Var = null;
        }
        return androidCacheRepository.getFileInternal(file, str, jSONArray, i, i4, cn0Var, r10Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getWebviewCacheDir() {
        return (File) this.webviewCacheDir$delegate.getValue();
    }

    private final File initCacheDir(String str) {
        boolean useFilesDir = this.sessionRepository.getFeatureFlags().getUseFilesDir();
        Context context = this.context;
        File filesDir = useFilesDir ? context.getFilesDir() : context.getCacheDir();
        GetCacheDirectory getCacheDirectory = this.getCacheDirectory;
        filesDir.getClass();
        File fileInvoke = getCacheDirectory.invoke(filesDir, str);
        fileInvoke.mkdirs();
        return fileInvoke;
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object clearCache(r10 r10Var) {
        Object objG = zn.g(this.scope.getCoroutineContext(), new AnonymousClass2(null), r10Var);
        return objG == xz0.f() ? objG : j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object doesFileExist(String str, r10 r10Var) throws Throwable {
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
        Object objRetrieveFile = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(objRetrieveFile);
            anonymousClass1.label = 1;
            objRetrieveFile = retrieveFile(str, anonymousClass1);
            if (objRetrieveFile == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objRetrieveFile);
        }
        return fn.a(objRetrieveFile instanceof CacheResult.Success);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object getCacheSize(r10 r10Var) {
        return zn.g(this.scope.getCoroutineContext(), new C00862(null), r10Var);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object getFile(String str, JSONArray jSONArray, int i, int i2, cn0 cn0Var, r10 r10Var) {
        return getFileInternal(getCacheDir(), str, jSONArray, i, i2, cn0Var, r10Var);
    }

    public final String getFilename(String str) {
        str.getClass();
        return this.getAssetFileName.invoke(str);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object getWebviewFile(String str, String str2, boolean z, r10 r10Var) {
        File fileInvoke = this.createFile.invoke(getWebviewCacheDir(), str2);
        fileInvoke.mkdirs();
        return z ? getFileFromRemote(fileInvoke, str, r10Var) : getFileInternal$default(this, fileInvoke, str, null, 0, 0, null, r10Var, 48, null);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object getWebviewFileFromDisk(String str, String str2, r10 r10Var) {
        return CacheDataSource.DefaultImpls.getFile$default(this.localCacheDataSource, this.createFile.invoke(getWebviewCacheDir(), str2), getFilename(str), str, fn.c(0), 0, null, r10Var, 48, null);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public boolean removeFile(CachedFile cachedFile) {
        cachedFile.getClass();
        File file = cachedFile.getFile();
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            file = null;
        }
        if (file != null) {
            return file.delete();
        }
        return false;
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object retrieveFile(String str, r10 r10Var) {
        return CacheDataSource.DefaultImpls.getFile$default(this.localCacheDataSource, getCacheDir(), str, null, null, 0, null, r10Var, 60, null);
    }
}
