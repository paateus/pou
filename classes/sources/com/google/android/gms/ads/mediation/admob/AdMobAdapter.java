package com.google.android.gms.ads.mediation.admob;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.mediation.MediationExtrasReceiver;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdMobAdapter implements MediationExtrasReceiver {
    public static final String AD_JSON_PARAMETER = "adJson";
    public static final String AD_PARAMETER = "_ad";
    public static final Companion Companion = new Companion(0);
    public static final String EXTRA_PARAMETER_DISABLE_REFRESH = "_noRefresh";
    public static final String GWHIRL_REQUEST_PARAMETER = "gw";
    public static final int GWHIRL_REQUEST_PARAMETER_VALUE = 1;
    public static final String HOUSE_ADS_PARAMETER = "mad_hac";
    public static final String NEW_BUNDLE = "_newBundle";

    public final Bundle buildExtrasBundle(Bundle bundle, Bundle bundle2) {
        Bundle bundle3;
        bundle2.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            bundle3 = bundle != null ? bundle.deepCopy() : null;
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
        } else {
            bundle3 = new Bundle(bundle);
        }
        if (bundle3.getBoolean(NEW_BUNDLE)) {
            bundle3 = new Bundle(bundle3);
        }
        bundle3.putInt(GWHIRL_REQUEST_PARAMETER, 1);
        bundle3.putString(HOUSE_ADS_PARAMETER, bundle2.getString(HOUSE_ADS_PARAMETER));
        if (!TextUtils.isEmpty(bundle2.getString(AD_JSON_PARAMETER))) {
            bundle3.putString(AD_PARAMETER, bundle2.getString(AD_JSON_PARAMETER));
        }
        bundle3.putBoolean(EXTRA_PARAMETER_DISABLE_REFRESH, true);
        return bundle3;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }
    }
}
