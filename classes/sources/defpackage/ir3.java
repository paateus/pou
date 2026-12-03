package defpackage;

import ads_mobile_sdk.ds1;
import android.os.Bundle;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.mediation.MediationExtrasReceiver;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ir3 {
    public static Bundle a(BaseRequest baseRequest, MediationExtrasReceiver mediationExtrasReceiver) {
        baseRequest.getClass();
        mediationExtrasReceiver.getClass();
        Bundle bundle = (Bundle) baseRequest.r().get(mediationExtrasReceiver.getClass().getName());
        return bundle == null ? new Bundle() : bundle;
    }

    public static Bundle b(JsonObject jsonObject) {
        jsonObject.getClass();
        Bundle bundle = new Bundle();
        for (String str : jsonObject.J()) {
            try {
                ds1 ds1Var = ds1.a;
                str.getClass();
                str.getClass();
                String strR = jsonObject.E(str).r();
                strR.getClass();
                bundle.putString(str, strR);
            } catch (IllegalStateException unused) {
            }
        }
        bundle.remove("max_ad_content_rating");
        return bundle;
    }

    public static NativeAdOptions c(NativeRequest nativeRequest) throws ok1 {
        int i;
        int i2;
        nativeRequest.getClass();
        NativeAdOptions.Builder builder = new NativeAdOptions.Builder();
        int i3 = da4.c[nativeRequest.getMediaAspectRatio().ordinal()];
        int i4 = 0;
        if (i3 == 1) {
            i = 0;
        } else if (i3 == 2) {
            i = 1;
        } else if (i3 == 3) {
            i = 2;
        } else if (i3 == 4) {
            i = 3;
        } else {
            if (i3 != 5) {
                iq3.a();
                return null;
            }
            i = 4;
        }
        builder.setMediaAspectRatio(i);
        int i5 = da4.b[nativeRequest.i().ordinal()];
        if (i5 == 1) {
            i2 = 0;
        } else if (i5 == 2) {
            i2 = 1;
        } else if (i5 == 3) {
            i2 = 2;
        } else {
            if (i5 != 4) {
                iq3.a();
                return null;
            }
            i2 = 3;
        }
        builder.setAdChoicesPlacement(i2);
        NativeAd.SwipeGestureDirection swipeGestureDirectionE = nativeRequest.e();
        int i6 = swipeGestureDirectionE == null ? -1 : da4.a[swipeGestureDirectionE.ordinal()];
        if (i6 == 1) {
            i4 = 1;
        } else if (i6 == 2) {
            i4 = 2;
        } else if (i6 == 3) {
            i4 = 4;
        } else if (i6 == 4) {
            i4 = 8;
        }
        builder.enableCustomClickGestureDirection(i4, nativeRequest.n());
        builder.setRequestCustomMuteThisAd(nativeRequest.k());
        VideoOptions videoOptionsG = nativeRequest.g();
        com.google.android.gms.ads.VideoOptions videoOptionsBuild = videoOptionsG != null ? new VideoOptions.Builder().setStartMuted(videoOptionsG.c()).setClickToExpandRequested(videoOptionsG.a()).setCustomControlsRequested(videoOptionsG.b()).build() : null;
        if (videoOptionsBuild != null) {
            builder.setVideoOptions(videoOptionsBuild);
        }
        return builder.build();
    }

    public static String d(JsonObject jsonObject, RequestConfiguration requestConfiguration) {
        jsonObject.getClass();
        requestConfiguration.getClass();
        if (!jsonObject.I("max_ad_content_rating")) {
            return requestConfiguration.e().e();
        }
        ds1 ds1Var = ds1.a;
        String strR = jsonObject.E("max_ad_content_rating").r();
        strR.getClass();
        return strR;
    }
}
