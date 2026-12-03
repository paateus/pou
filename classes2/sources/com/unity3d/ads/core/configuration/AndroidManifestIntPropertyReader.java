package com.unity3d.ads.core.configuration;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.internal.protos.Sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidManifestIntPropertyReader {
    private final Context context;

    public AndroidManifestIntPropertyReader(Context context) {
        context.getClass();
        this.context = context;
    }

    public final Integer getPropertyByName(String str) {
        Bundle bundle;
        Integer numValueOf;
        str.getClass();
        try {
            bundle = this.context.getPackageManager().getApplicationInfo(this.context.getPackageName(), Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE).metaData;
            numValueOf = Integer.valueOf(bundle.getInt(str));
        } catch (Exception unused) {
        }
        if (bundle.containsKey(str)) {
            return numValueOf;
        }
        return null;
    }
}
