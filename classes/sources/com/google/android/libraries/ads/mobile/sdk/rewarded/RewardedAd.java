package com.google.android.libraries.ads.mobile.sdk.rewarded;

import ads_mobile_sdk.cm1;
import ads_mobile_sdk.j53;
import ads_mobile_sdk.mi0;
import ads_mobile_sdk.o03;
import ads_mobile_sdk.p63;
import ads_mobile_sdk.u63;
import ads_mobile_sdk.vf0;
import ads_mobile_sdk.zz0;
import android.app.Activity;
import com.google.android.libraries.ads.mobile.sdk.common.Ad;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import defpackage.ec3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface RewardedAd extends Ad {
    public static final Companion s = Companion.a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }

        public final void a(AdRequest adRequest, AdLoadCallback adLoadCallback) {
            adRequest.getClass();
            adLoadCallback.getClass();
            u63.d.getClass();
            adRequest.getClass();
            adLoadCallback.getClass();
            ec3.a.getClass();
            cm1 cm1Var = (cm1) ((vf0) zz0.a()).q3.get();
            vf0 vf0Var = ((vf0) zz0.a()).c;
            adRequest.getClass();
            j53 j53Var = j53.j;
            Boolean bool = Boolean.FALSE;
            cm1Var.a(new p63((o03) new mi0(vf0Var, adRequest, adRequest, j53Var, bool, bool).i.get(), adLoadCallback, null));
        }
    }

    static void a(AdRequest adRequest, AdLoadCallback adLoadCallback) {
        s.a(adRequest, adLoadCallback);
    }

    void setAdEventCallback(RewardedAdEventCallback rewardedAdEventCallback);

    void show(Activity activity, OnUserEarnedRewardListener onUserEarnedRewardListener);
}
