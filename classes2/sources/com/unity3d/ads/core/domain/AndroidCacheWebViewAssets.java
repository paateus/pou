package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CachedFile;
import com.unity3d.ads.core.data.model.WebViewConfiguration;
import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import defpackage.bw;
import defpackage.es2;
import defpackage.fn;
import defpackage.j03;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.sv;
import defpackage.xz0;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidCacheWebViewAssets implements CacheWebViewAssets {
    private final ConcurrentHashMap<String, File> _cached;
    private final CacheRepository cacheRepository;
    private final SessionRepository sessionRepository;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidCacheWebViewAssets", f = "AndroidCacheWebViewAssets.kt", l = {33, 42}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.AndroidCacheWebViewAssets$invoke$1, reason: invalid class name */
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
            return AndroidCacheWebViewAssets.this.invoke(null, false, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidCacheWebViewAssets", f = "AndroidCacheWebViewAssets.kt", l = {57}, m = "warmFromDisk")
    /* renamed from: com.unity3d.ads.core.domain.AndroidCacheWebViewAssets$warmFromDisk$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00971 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00971(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidCacheWebViewAssets.this.warmFromDisk(null, this);
        }
    }

    public AndroidCacheWebViewAssets(CacheRepository cacheRepository, SessionRepository sessionRepository) {
        cacheRepository.getClass();
        sessionRepository.getClass();
        this.cacheRepository = cacheRepository;
        this.sessionRepository = sessionRepository;
        this._cached = new ConcurrentHashMap<>();
    }

    private final String getFilename(String str, String str2) {
        return str2 + '/' + es2.R0(es2.V0(str, '?', null, 2, null), '/', null, 2, null);
    }

    @Override // com.unity3d.ads.core.domain.CacheWebViewAssets
    public Map<String, File> getCached() {
        return this._cached;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        if (r9 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e1, code lost:
    
        if (r9 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e3, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00e1 -> B:38:0x00e4). Please report as a decompilation issue!!! */
    @Override // com.unity3d.ads.core.domain.CacheWebViewAssets
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(WebViewConfiguration webViewConfiguration, boolean z, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        WebViewConfiguration webViewConfiguration2;
        boolean z2;
        Iterator it;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object webviewFile = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(webviewFile);
            if (!this.sessionRepository.getNativeConfiguration().getFeatureFlags().getShouldHandleWebviewCaching()) {
                return j03.a;
            }
            if (webViewConfiguration.getEntryPoint().length() > 0) {
                CacheRepository cacheRepository = this.cacheRepository;
                String entryPoint = webViewConfiguration.getEntryPoint();
                String type = webViewConfiguration.getType();
                anonymousClass1.L$0 = webViewConfiguration;
                anonymousClass1.Z$0 = z;
                anonymousClass1.label = 1;
                webviewFile = cacheRepository.getWebviewFile(entryPoint, type, z, anonymousClass1);
            }
            Iterator it2 = webViewConfiguration.getAdditionalFiles().iterator();
            webViewConfiguration2 = webViewConfiguration;
            z2 = z;
            it = it2;
            while (it.hasNext()) {
            }
            return j03.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = anonymousClass1.Z$0;
            String str = (String) anonymousClass1.L$2;
            it = (Iterator) anonymousClass1.L$1;
            webViewConfiguration2 = (WebViewConfiguration) anonymousClass1.L$0;
            n32.b(webviewFile);
            CacheResult cacheResult = (CacheResult) webviewFile;
            if (cacheResult instanceof CacheResult.Success) {
                CacheResult.Success success = (CacheResult.Success) cacheResult;
                if (success.getCachedFile().getFile() != null) {
                    this._cached.put(getFilename(str, webViewConfiguration2.getType()), success.getCachedFile().getFile());
                }
            }
            while (it.hasNext()) {
                str = (String) it.next();
                if (str.length() > 0) {
                    CacheRepository cacheRepository2 = this.cacheRepository;
                    String type2 = webViewConfiguration2.getType();
                    anonymousClass1.L$0 = webViewConfiguration2;
                    anonymousClass1.L$1 = it;
                    anonymousClass1.L$2 = str;
                    anonymousClass1.Z$0 = z2;
                    anonymousClass1.label = 2;
                    webviewFile = cacheRepository2.getWebviewFile(str, type2, z2, anonymousClass1);
                }
            }
            return j03.a;
        }
        z = anonymousClass1.Z$0;
        webViewConfiguration = (WebViewConfiguration) anonymousClass1.L$0;
        n32.b(webviewFile);
        CacheResult cacheResult2 = (CacheResult) webviewFile;
        if (cacheResult2 instanceof CacheResult.Success) {
            CacheResult.Success success2 = (CacheResult.Success) cacheResult2;
            if (success2.getCachedFile().getFile() != null) {
                this._cached.put(getFilename(webViewConfiguration.getEntryPoint(), webViewConfiguration.getType()), success2.getCachedFile().getFile());
            }
        }
        Iterator it22 = webViewConfiguration.getAdditionalFiles().iterator();
        webViewConfiguration2 = webViewConfiguration;
        z2 = z;
        it = it22;
        while (it.hasNext()) {
        }
        return j03.a;
    }

    /* JADX WARN: Path cross not found for [B:42:0x00d6, B:45:0x00e1], limit reached: 59 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c8 -> B:37:0x00cc). Please report as a decompilation issue!!! */
    @Override // com.unity3d.ads.core.domain.CacheWebViewAssets
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object warmFromDisk(WebViewConfiguration webViewConfiguration, r10 r10Var) throws Throwable {
        C00971 c00971;
        Iterator it;
        CachedFile cachedFile;
        if (r10Var instanceof C00971) {
            c00971 = (C00971) r10Var;
            int i = c00971.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00971.label = i - Integer.MIN_VALUE;
            } else {
                c00971 = new C00971(r10Var);
            }
        }
        Object obj = c00971.result;
        Object objF = xz0.f();
        int i2 = c00971.label;
        boolean z = false;
        if (i2 == 0) {
            n32.b(obj);
            if (!this.sessionRepository.getNativeConfiguration().getFeatureFlags().getShouldHandleWebviewCaching() || webViewConfiguration.getEntryPoint().length() == 0) {
                return fn.a(false);
            }
            List listE = sv.e(webViewConfiguration.getEntryPoint());
            List<String> additionalFiles = webViewConfiguration.getAdditionalFiles();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : additionalFiles) {
                if (((String) obj2).length() > 0) {
                    arrayList.add(obj2);
                }
            }
            List listI0 = bw.i0(listE, arrayList);
            if (!(listI0 instanceof Collection) || !listI0.isEmpty()) {
                it = listI0.iterator();
                if (it.hasNext()) {
                }
            }
            z = true;
            return fn.a(z);
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str = (String) c00971.L$2;
        it = (Iterator) c00971.L$1;
        WebViewConfiguration webViewConfiguration2 = (WebViewConfiguration) c00971.L$0;
        n32.b(obj);
        CacheResult.Success success = !(obj instanceof CacheResult.Success) ? (CacheResult.Success) obj : null;
        File file = (success != null || (cachedFile = success.getCachedFile()) == null) ? null : cachedFile.getFile();
        if (file == null) {
            this._cached.put(getFilename(str, webViewConfiguration2.getType()), file);
        } else {
            file = null;
        }
        if (file != null) {
            webViewConfiguration = webViewConfiguration2;
            if (it.hasNext()) {
                String str2 = (String) it.next();
                CacheRepository cacheRepository = this.cacheRepository;
                String type = webViewConfiguration.getType();
                c00971.L$0 = webViewConfiguration;
                c00971.L$1 = it;
                c00971.L$2 = str2;
                c00971.label = 1;
                Object webviewFileFromDisk = cacheRepository.getWebviewFileFromDisk(str2, type, c00971);
                if (webviewFileFromDisk == objF) {
                    return objF;
                }
                webViewConfiguration2 = webViewConfiguration;
                str = str2;
                obj = webviewFileFromDisk;
                if (!(obj instanceof CacheResult.Success)) {
                }
                if (success != null) {
                }
                if (file == null) {
                }
                if (file != null) {
                }
            }
            z = true;
        }
        return fn.a(z);
    }
}
