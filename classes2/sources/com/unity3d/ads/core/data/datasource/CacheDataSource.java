package com.unity3d.ads.core.data.datasource;

import defpackage.cn0;
import defpackage.nk;
import defpackage.r10;
import java.io.File;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface CacheDataSource {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getFile$default(CacheDataSource cacheDataSource, File file, String str, String str2, Integer num, int i, cn0 cn0Var, r10 r10Var, int i2, Object obj) {
            if (obj != null) {
                nk.a("Super calls with default arguments not supported in this target, function: getFile");
                return null;
            }
            if ((i2 & 4) != 0) {
                str2 = null;
            }
            if ((i2 & 8) != 0) {
                num = Integer.MAX_VALUE;
            }
            if ((i2 & 16) != 0) {
                i = Integer.MAX_VALUE;
            }
            if ((i2 & 32) != 0) {
                cn0Var = null;
            }
            return cacheDataSource.getFile(file, str, str2, num, i, cn0Var, r10Var);
        }
    }

    Object getFile(File file, String str, String str2, Integer num, int i, cn0 cn0Var, r10 r10Var);
}
