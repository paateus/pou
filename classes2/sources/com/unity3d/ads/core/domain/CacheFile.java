package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import defpackage.cn0;
import defpackage.nk;
import defpackage.r10;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface CacheFile {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(CacheFile cacheFile, String str, AdObject adObject, JSONArray jSONArray, int i, int i2, cn0 cn0Var, r10 r10Var, int i3, Object obj) {
            if (obj != null) {
                nk.a("Super calls with default arguments not supported in this target, function: invoke");
                return null;
            }
            if ((i3 & 16) != 0) {
                i2 = Integer.MAX_VALUE;
            }
            int i4 = i2;
            if ((i3 & 32) != 0) {
                cn0Var = null;
            }
            return cacheFile.invoke(str, adObject, jSONArray, i, i4, cn0Var, r10Var);
        }
    }

    Object invoke(String str, AdObject adObject, JSONArray jSONArray, int i, int i2, cn0 cn0Var, r10 r10Var);
}
