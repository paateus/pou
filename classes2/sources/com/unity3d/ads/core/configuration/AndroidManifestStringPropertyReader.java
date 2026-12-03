package com.unity3d.ads.core.configuration;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidManifestStringPropertyReader {
    private final Context context;

    public AndroidManifestStringPropertyReader(Context context) {
        context.getClass();
        this.context = context;
    }

    public final String getPropertyByName(String str) {
        str.getClass();
        try {
            return this.context.getPackageManager().getApplicationInfo(this.context.getPackageName(), Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE).metaData.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
