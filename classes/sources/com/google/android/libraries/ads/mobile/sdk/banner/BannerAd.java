package com.google.android.libraries.ads.mobile.sdk.banner;

import android.app.Activity;
import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.common.Ad;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface BannerAd extends Ad {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }
    }

    AdSize getAdSize();

    View getView();

    View getView(Activity activity);

    void setAdEventCallback(BannerAdEventCallback bannerAdEventCallback);
}
