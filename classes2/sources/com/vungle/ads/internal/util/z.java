package com.vungle.ads.internal.util;

import android.app.usage.StorageStats;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.storage.StorageManager;
import android.webkit.URLUtil;
import defpackage.jf4;
import defpackage.ng0;
import defpackage.og0;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class z {
    public static long a(Context context) throws IOException {
        long length;
        context.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Object systemService = context.getSystemService("storagestats");
                systemService.getClass();
                StorageStats storageStatsQueryStatsForUid = jf4.a(systemService).queryStatsForUid(StorageManager.UUID_DEFAULT, Process.myUid());
                storageStatsQueryStatsForUid.getClass();
                return storageStatsQueryStatsForUid.getAppBytes() + storageStatsQueryStatsForUid.getDataBytes();
            } catch (Exception e) {
                boolean z = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error reading host app data size: ");
                sbA.append(e.getMessage());
                t.b("HostAppSize", sbA.toString());
            }
        }
        context.getClass();
        long length2 = 0;
        try {
            File file = new File(context.getApplicationInfo().dataDir, "app_webview");
            if (file.exists() && file.exists()) {
                Iterator it = ng0.q(file).iterator();
                length = 0;
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    if (file2.isFile()) {
                        length += file2.length();
                    }
                }
            } else {
                length = 0;
            }
            try {
                File cacheDir = context.getCacheDir();
                if (!cacheDir.exists()) {
                    return length;
                }
                File fileS = og0.s(cacheDir, "webviewCache");
                if (fileS.exists()) {
                    Iterator it2 = ng0.q(fileS).iterator();
                    while (it2.hasNext()) {
                        File file3 = (File) it2.next();
                        if (file3.isFile()) {
                            length2 += file3.length();
                        }
                    }
                }
                return length + length2;
            } catch (Exception e2) {
                e = e2;
                length2 = length;
                boolean z2 = u.a;
                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Error reading WebView data size: ");
                sbA2.append(e.getMessage());
                t.b("WebViewSize", sbA2.toString());
                return length2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT < 25;
    }

    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return URLUtil.isHttpsUrl(str) || URLUtil.isHttpUrl(str);
    }
}
