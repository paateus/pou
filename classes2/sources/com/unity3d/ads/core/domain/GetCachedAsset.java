package com.unity3d.ads.core.domain;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.StringExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import defpackage.ao;
import defpackage.cc1;
import defpackage.d50;
import defpackage.dc1;
import defpackage.es2;
import defpackage.l32;
import defpackage.n32;
import defpackage.xx2;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class GetCachedAsset {
    public static final Companion Companion = new Companion(null);
    private final CacheRepository cacheRepository;
    private final CacheWebViewAssets cacheWebViewAssets;
    private final Context context;
    private final GetAssetFileName getAssetFileName;
    private final SessionRepository sessionRepository;

    public GetCachedAsset(CacheRepository cacheRepository, SessionRepository sessionRepository, Context context, CacheWebViewAssets cacheWebViewAssets, GetAssetFileName getAssetFileName) {
        cacheRepository.getClass();
        sessionRepository.getClass();
        context.getClass();
        cacheWebViewAssets.getClass();
        getAssetFileName.getClass();
        this.cacheRepository = cacheRepository;
        this.sessionRepository = sessionRepository;
        this.context = context;
        this.cacheWebViewAssets = cacheWebViewAssets;
        this.getAssetFileName = getAssetFileName;
    }

    private final WebResourceResponse buildWebResourceResponse(String str, String str2, int i, String str3, Map<String, String> map, InputStream inputStream) {
        return new WebResourceResponse(str, str2, i, Companion.reasonPhraseOrDefault$unity_ads_defaultRelease(str3, i), map, inputStream);
    }

    private final WebResourceResponse getBundledAsset(Uri uri) throws IOException {
        String strO0 = es2.O0(String.valueOf(uri.getPath()), "/", null, 2, null);
        try {
            InputStream inputStreamOpen = this.context.getAssets().open(strO0);
            inputStreamOpen.getClass();
            return new WebResourceResponse(StringExtensionsKt.guessMimeType(strO0), null, inputStreamOpen);
        } catch (Exception unused) {
            return getNotFoundResponse();
        }
    }

    private final WebResourceResponse getLegacyCachedAsset(Uri uri) {
        Object objB;
        String string = uri.toString();
        string.getClass();
        CacheResult cacheResult = (CacheResult) ao.b(null, new GetCachedAsset$getLegacyCachedAsset$result$1(this, es2.S0(string, "/", null, 2, null), null), 1, null);
        if (!(cacheResult instanceof CacheResult.Success)) {
            return getNotFoundResponse();
        }
        File file = ((CacheResult.Success) cacheResult).getCachedFile().getFile();
        if (file == null) {
            return null;
        }
        try {
            l32.a aVar = l32.b;
            objB = l32.b(new FileInputStream(file));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.g(objB)) {
            objB = null;
        }
        FileInputStream fileInputStream = (FileInputStream) objB;
        if (fileInputStream == null) {
            return null;
        }
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        return new WebResourceResponse(StringExtensionsKt.guessMimeType(absolutePath), null, fileInputStream);
    }

    private final WebResourceResponse getNotFoundResponse() {
        return buildWebResourceResponse("text/html", "utf-8", 404, "Not Found", dc1.i(), new ByteArrayInputStream(new byte[0]));
    }

    public static /* synthetic */ WebResourceResponse invoke$default(GetCachedAsset getCachedAsset, Uri uri, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return getCachedAsset.invoke(uri, str);
    }

    private final WebResourceResponse tryGetWebViewAsset(Uri uri, String str) {
        Object objB;
        File file;
        Object objB2;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('/');
        String string = uri.toString();
        string.getClass();
        sb.append(es2.S0(es2.W0(string, "?", null, 2, null), "/", null, 2, null));
        String string2 = sb.toString();
        File file2 = this.cacheWebViewAssets.getCached().get(string2);
        if (file2 != null) {
            try {
                l32.a aVar = l32.b;
                objB = l32.b(new FileInputStream(file2));
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                objB = l32.b(n32.a(th));
            }
            if (l32.g(objB)) {
                objB = null;
            }
            FileInputStream fileInputStream = (FileInputStream) objB;
            if (fileInputStream == null) {
                return null;
            }
            return new WebResourceResponse(StringExtensionsKt.guessMimeType(string2), null, fileInputStream);
        }
        String string3 = uri.toString();
        string3.getClass();
        CacheResult cacheResult = (CacheResult) ao.b(null, new GetCachedAsset$tryGetWebViewAsset$result$1(this, this.getAssetFileName.invoke(string3), null), 1, null);
        if (!(cacheResult instanceof CacheResult.Success) || (file = ((CacheResult.Success) cacheResult).getCachedFile().getFile()) == null) {
            return null;
        }
        try {
            l32.a aVar3 = l32.b;
            objB2 = l32.b(new FileInputStream(file));
        } catch (Throwable th2) {
            l32.a aVar4 = l32.b;
            objB2 = l32.b(n32.a(th2));
        }
        boolean zG = l32.g(objB2);
        Object obj = objB2;
        if (zG) {
            obj = null;
        }
        FileInputStream fileInputStream2 = (FileInputStream) obj;
        if (fileInputStream2 == null) {
            return null;
        }
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        return buildWebResourceResponse(StringExtensionsKt.guessMimeType(absolutePath), null, 200, "OK", cc1.f(xx2.a("Access-Control-Allow-Origin", "*")), fileInputStream2);
    }

    public final WebResourceResponse invoke(Uri uri, String str) {
        uri.getClass();
        str.getClass();
        boolean disableCustomScheme = this.sessionRepository.getFeatureFlags().getDisableCustomScheme();
        String host = uri.getHost();
        if (host != null) {
            int iHashCode = host.hashCode();
            if (iHashCode != -1921537799) {
                if (iHashCode == -1920242293 && host.equals(UnityAdsConstants.DefaultUrls.AD_CACHE_DOMAIN)) {
                    return disableCustomScheme ? tryGetWebViewAsset(uri, str) : getLegacyCachedAsset(uri);
                }
            } else if (host.equals(UnityAdsConstants.DefaultUrls.AD_ASSET_DOMAIN)) {
                return getBundledAsset(uri);
            }
        }
        return tryGetWebViewAsset(uri, str);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final String reasonPhraseOrDefault$unity_ads_defaultRelease(String str, int i) {
            str.getClass();
            if (!es2.f0(str)) {
                return str;
            }
            return "Status " + i;
        }

        private Companion() {
        }
    }
}
