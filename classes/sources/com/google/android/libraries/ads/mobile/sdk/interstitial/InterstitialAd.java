package com.google.android.libraries.ads.mobile.sdk.interstitial;

import ads_mobile_sdk.cm1;
import ads_mobile_sdk.ei0;
import ads_mobile_sdk.ho1;
import ads_mobile_sdk.j53;
import ads_mobile_sdk.kz2;
import ads_mobile_sdk.mo1;
import ads_mobile_sdk.vf0;
import ads_mobile_sdk.zz0;
import android.app.Activity;
import com.google.android.libraries.ads.mobile.sdk.common.Ad;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import defpackage.ec3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface InterstitialAd extends Ad {
    public static final Companion r = Companion.a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }

        public final void a(AdRequest adRequest, AdLoadCallback adLoadCallback) {
            adRequest.getClass();
            adLoadCallback.getClass();
            mo1.d.getClass();
            adRequest.getClass();
            adLoadCallback.getClass();
            ec3.a.getClass();
            cm1 cm1Var = (cm1) ((vf0) zz0.a()).q3.get();
            vf0 vf0Var = ((vf0) zz0.a()).c;
            adRequest.getClass();
            j53 j53Var = j53.h;
            Boolean bool = Boolean.FALSE;
            cm1Var.a(new ho1((kz2) new ei0(vf0Var, adRequest, adRequest, j53Var, bool, bool).i.get(), adLoadCallback, null));
        }
    }

    static void a(AdRequest adRequest, AdLoadCallback adLoadCallback) {
        r.a(adRequest, adLoadCallback);
    }

    void setAdEventCallback(InterstitialAdEventCallback interstitialAdEventCallback);

    void show(Activity activity);
}
