package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.data.model.CachedFile;
import defpackage.cn0;
import defpackage.nk;
import defpackage.r10;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface CacheRepository {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getFile$default(CacheRepository cacheRepository, String str, JSONArray jSONArray, int i, int i2, cn0 cn0Var, r10 r10Var, int i3, Object obj) {
            if (obj != null) {
                nk.a("Super calls with default arguments not supported in this target, function: getFile");
                return null;
            }
            if ((i3 & 2) != 0) {
                jSONArray = null;
            }
            if ((i3 & 4) != 0) {
                i = 0;
            }
            if ((i3 & 8) != 0) {
                i2 = Integer.MAX_VALUE;
            }
            if ((i3 & 16) != 0) {
                cn0Var = null;
            }
            return cacheRepository.getFile(str, jSONArray, i, i2, cn0Var, r10Var);
        }

        public static /* synthetic */ Object getWebviewFile$default(CacheRepository cacheRepository, String str, String str2, boolean z, r10 r10Var, int i, Object obj) {
            if (obj != null) {
                nk.a("Super calls with default arguments not supported in this target, function: getWebviewFile");
                return null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            return cacheRepository.getWebviewFile(str, str2, z, r10Var);
        }
    }

    Object clearCache(r10 r10Var);

    Object doesFileExist(String str, r10 r10Var);

    Object getCacheSize(r10 r10Var);

    Object getFile(String str, JSONArray jSONArray, int i, int i2, cn0 cn0Var, r10 r10Var);

    Object getWebviewFile(String str, String str2, boolean z, r10 r10Var);

    Object getWebviewFileFromDisk(String str, String str2, r10 r10Var);

    boolean removeFile(CachedFile cachedFile);

    Object retrieveFile(String str, r10 r10Var);
}
