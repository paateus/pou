package com.unity3d.ads.core.utils;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import defpackage.vz0;
import java.io.File;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class GetExternalStorageDirKt {
    public static final File getExternalStorageDir(Context context) {
        context.getClass();
        return Build.VERSION.SDK_INT >= 30 ? primaryStorageVolumeDir(context) : legacyExternalStorageDir();
    }

    public static final File legacyExternalStorageDir() {
        String externalStorageState = Environment.getExternalStorageState();
        if (vz0.a(externalStorageState, "mounted") || vz0.a(externalStorageState, "mounted_ro")) {
            return Environment.getExternalStorageDirectory();
        }
        return null;
    }

    public static final File primaryStorageVolumeDir(Context context) {
        StorageVolume primaryStorageVolume;
        context.getClass();
        StorageManager storageManager = (StorageManager) context.getSystemService(StorageManager.class);
        if (storageManager == null || (primaryStorageVolume = storageManager.getPrimaryStorageVolume()) == null) {
            return null;
        }
        return primaryStorageVolume.getDirectory();
    }
}
