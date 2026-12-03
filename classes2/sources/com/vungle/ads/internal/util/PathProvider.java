package com.vungle.ads.internal.util;

import android.content.Context;
import android.os.StatFs;
import defpackage.tv;
import java.io.File;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PathProvider {
    public final Context a;
    public final File b;
    public final File c;
    public final File d;

    public PathProvider(Context context) {
        context.getClass();
        this.a = context;
        File file = new File(context.getNoBackupFilesDir(), "vungle_cache");
        this.b = file;
        File file2 = new File(file, "adAssets");
        this.c = file2;
        File file3 = new File(file, "clever_cache");
        this.d = file3;
        for (File file4 : tv.o(file, file2, file3)) {
            if (!file4.exists()) {
                file4.mkdirs();
            }
        }
    }

    public static long a(String str) {
        str.getClass();
        try {
            return new StatFs(str).getAvailableBytes();
        } catch (IllegalArgumentException e) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to get available bytes ");
            sbA.append(e.getMessage());
            t.c("PathProvider", sbA.toString());
            return -1L;
        }
    }

    public final File b(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        File file = new File(getVmDir(), str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final File c() {
        if (!this.b.exists()) {
            this.b.mkdirs();
        }
        return this.b;
    }

    public final File getCleverCacheDir() {
        if (!this.d.exists()) {
            this.d.mkdirs();
        }
        return this.d;
    }

    public final File getVmDir() {
        if (!this.c.exists()) {
            this.c.mkdirs();
        }
        return this.c;
    }

    public final File b() {
        return new File(a(), "unclosed_ad");
    }

    public final File a() {
        File noBackupFilesDir = this.a.getNoBackupFilesDir();
        noBackupFilesDir.getClass();
        return noBackupFilesDir;
    }
}
