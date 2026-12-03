package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.u;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class f {
    public static final f a = new f();
    public static volatile am1 b;

    public final synchronized am1 a(PathProvider pathProvider) {
        am1 am1VarC;
        try {
            pathProvider.getClass();
            am1VarC = b;
            if (am1VarC == null) {
                a aVar = new a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                a aVarJ = aVar.P(60L, timeUnit).f(60L, timeUnit).d((wo) null).i(true).j(true);
                ConfigManager.INSTANCE.getClass();
                long jG = ConfigManager.g();
                int iF = ConfigManager.f();
                String absolutePath = pathProvider.getCleverCacheDir().getAbsolutePath();
                absolutePath.getClass();
                long jMin = Math.min(jG, (PathProvider.a(absolutePath) * iF) / 100);
                if (jMin > 0) {
                    aVarJ.d(new wo(pathProvider.getCleverCacheDir(), jMin));
                } else {
                    boolean z = u.a;
                    com.vungle.ads.internal.util.t.c("AssetDownloader", "cache disk capacity size <=0, no clever cache active.");
                }
                am1VarC = aVarJ.c();
                b = am1VarC;
            }
        } catch (Throwable th) {
            throw th;
        }
        return am1VarC;
    }
}
