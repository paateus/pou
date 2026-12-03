package com.google.ads.mediation.unity;

import ads_mobile_sdk.fh;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAds$UnityAdsInitializationError;
import com.unity3d.ads.metadata.MetaData;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.UnityBannerSize;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class UnityAdsAdapterUtils {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum AdEvent {
        LOADED,
        OPENED,
        CLICKED,
        CLOSED,
        LEFT_APPLICATION,
        IMPRESSION,
        VIDEO_START,
        REWARD,
        VIDEO_COMPLETE
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum ConsentResult {
        UNKNOWN,
        TRUE,
        FALSE
    }

    private UnityAdsAdapterUtils() {
    }

    public static AdError a(int i, String str) {
        return new AdError(i, str, UnityMediationAdapter.SDK_ERROR_DOMAIN);
    }

    public static boolean areValidIds(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? false : true;
    }

    public static AdError b(UnityAds$UnityAdsInitializationError unityAds$UnityAdsInitializationError, String str) {
        return a(f(unityAds$UnityAdsInitializationError), str);
    }

    public static AdError c(UnityAds.UnityAdsLoadError unityAdsLoadError, String str) {
        return a(g(unityAdsLoadError), str);
    }

    public static AdError d(UnityAds.UnityAdsShowError unityAdsShowError, String str) {
        return a(h(unityAdsShowError), str);
    }

    public static AdFormat e(RtbSignalData rtbSignalData) {
        Iterator<MediationConfiguration> it = rtbSignalData.getConfigurations().iterator();
        if (it.hasNext()) {
            return it.next().getFormat();
        }
        return null;
    }

    public static int f(UnityAds$UnityAdsInitializationError unityAds$UnityAdsInitializationError) {
        int i = 1.b[unityAds$UnityAdsInitializationError.ordinal()];
        if (i == 1) {
            return fh.e1;
        }
        if (i == 2) {
            return fh.f1;
        }
        if (i != 3) {
            return AdSize.MEDIUM_RECTANGLE_WIDTH;
        }
        return 303;
    }

    public static int g(UnityAds.UnityAdsLoadError unityAdsLoadError) {
        int i = 1.c[unityAdsLoadError.ordinal()];
        if (i == 1) {
            return 401;
        }
        if (i == 2) {
            return 402;
        }
        if (i == 3) {
            return 403;
        }
        if (i != 4) {
            return i != 5 ? 400 : 405;
        }
        return 404;
    }

    public static UnityBannerSize getUnityBannerSize(Context context, AdSize adSize, boolean z, MediationUtilsWrapper mediationUtilsWrapper) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AdSize.BANNER);
        arrayList.add(AdSize.LEADERBOARD);
        AdSize adSizeFindClosestSize = mediationUtilsWrapper.findClosestSize(context, adSize, arrayList);
        if (adSizeFindClosestSize != null) {
            return new UnityBannerSize(adSizeFindClosestSize.getWidth(), adSizeFindClosestSize.getHeight());
        }
        if (z) {
            return new UnityBannerSize(adSize.getWidth(), adSize.getHeight());
        }
        return null;
    }

    public static int h(UnityAds.UnityAdsShowError unityAdsShowError) {
        switch (1.d[unityAdsShowError.ordinal()]) {
            case 1:
                return 501;
            case 2:
                return 502;
            case 3:
                return 503;
            case 4:
                return 504;
            case 5:
                return 505;
            case 6:
                return 506;
            case 7:
                return 507;
            case 8:
                return 508;
            default:
                return 500;
        }
    }

    public static int i(BannerErrorInfo bannerErrorInfo) {
        int i = 1.a[bannerErrorInfo.errorCode.ordinal()];
        if (i == 1) {
            return fh.d1;
        }
        if (i == 2) {
            return 202;
        }
        if (i != 3) {
            return i != 4 ? 200 : 204;
        }
        return 203;
    }

    public static ConsentResult j(Context context, int i) throws NumberFormatException {
        String string = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        int i2 = -1;
        try {
            i2 = defaultSharedPreferences.getInt("IABTCF_gdprApplies", -1);
        } catch (ClassCastException e) {
            Log.w(UnityMediationAdapter.TAG, "Could not parse IABTCF_gdprApplies as an integer. Did your CMP write it correctly?", e);
        }
        if (i2 != 1) {
            return ConsentResult.UNKNOWN;
        }
        try {
            string = defaultSharedPreferences.getString("IABTCF_AddtlConsent", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        } catch (ClassCastException e2) {
            Log.w(UnityMediationAdapter.TAG, "Could not parse IABTCF_AddtlConsent as a string. Did your CMP write it correctly?", e2);
        }
        if (TextUtils.isEmpty(string)) {
            return ConsentResult.UNKNOWN;
        }
        String strValueOf = String.valueOf(i);
        String[] strArrSplit = string.split("~");
        try {
            int i3 = Integer.parseInt(strArrSplit[0]);
            if (i3 == 1) {
                String str = UnityMediationAdapter.TAG;
                Log.w(str, "The IABTCF_AddtlConsent string uses version 1 of Google\u2019s Additional Consent spec. Version 1 does not report vendors to whom the user denied consent. To detect vendors that the user denied consent, upgrade to a CMP that supports version 2 of Google's Additional Consent technical specification.");
                if (strArrSplit.length == 1) {
                    return ConsentResult.UNKNOWN;
                }
                if (strArrSplit.length == 2) {
                    return Arrays.asList(strArrSplit[1].split("\\.")).contains(strValueOf) ? ConsentResult.TRUE : ConsentResult.UNKNOWN;
                }
                Log.w(str, String.format("Could not parse the IABTCF_AddtlConsent string: \"%s\". String had more parts than expected. Did your CMP write IABTCF_AddtlConsent correctly?", string));
                return ConsentResult.UNKNOWN;
            }
            if (i3 < 2) {
                Log.w(UnityMediationAdapter.TAG, String.format("Could not parse the IABTCF_AddtlConsent string: \"%s\". Spec version was unexpected. Did your CMP write IABTCF_AddtlConsent correctly?", string));
                return ConsentResult.UNKNOWN;
            }
            if (strArrSplit.length < 3) {
                Log.w(UnityMediationAdapter.TAG, String.format("Could not parse the IABTCF_AddtlConsent string: \"%s\". String had less parts than expected. Did your CMP write IABTCF_AddtlConsent correctly?", string));
                return ConsentResult.UNKNOWN;
            }
            String[] strArrSplit2 = strArrSplit[2].split("\\.");
            if (strArrSplit2[0].equals("dv")) {
                return Arrays.asList(strArrSplit[1].split("\\.")).contains(strValueOf) ? ConsentResult.TRUE : Arrays.asList(strArrSplit2).contains(strValueOf) ? ConsentResult.FALSE : ConsentResult.UNKNOWN;
            }
            Log.w(UnityMediationAdapter.TAG, String.format("Could not parse the IABTCF_AddtlConsent string: \"%s\". Expected disclosed vendors part to have the string \"dv.\". Did your CMP write IABTCF_AddtlConsent correctly?", string));
            return ConsentResult.UNKNOWN;
        } catch (Exception e3) {
            Log.w(UnityMediationAdapter.TAG, "Could not parse the IABTCF_AddtlConsent spec version. Did your CMP write it correctly?", e3);
            return ConsentResult.UNKNOWN;
        }
    }

    public static boolean k(RequestConfiguration requestConfiguration) {
        int tagForChildDirectedTreatment = requestConfiguration.getTagForChildDirectedTreatment();
        int tagForUnderAgeOfConsent = requestConfiguration.getTagForUnderAgeOfConsent();
        if (tagForChildDirectedTreatment == 1 || tagForUnderAgeOfConsent == 1) {
            return false;
        }
        return tagForChildDirectedTreatment == 0 || tagForUnderAgeOfConsent == 0;
    }

    public static void setUnityAdsPrivacy(RequestConfiguration requestConfiguration, MetaData metaData) {
        if (k(requestConfiguration)) {
            metaData.set("user.nonbehavioral", Boolean.FALSE);
        } else {
            metaData.set("user.nonbehavioral", Boolean.TRUE);
        }
        metaData.commit();
    }
}
