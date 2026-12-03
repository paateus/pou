package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzl {
    public final zzam a;
    public final Context b;

    public zzl(Application application, zzam zzamVar) {
        this.a = zzamVar;
        this.b = application.getApplicationContext();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:70:0x007f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0023 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Map map) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str;
        String str2;
        int iIntValue;
        zzam zzamVar = this.a;
        if (zzamVar.d()) {
            zzamVar.b(this.b);
            Integer num = (Integer) map.get("IABTCF_gdprApplies");
            HashMap map2 = new HashMap();
            for (String str3 : map.keySet()) {
                if (!str3.equals("IABTCF_gdprApplies")) {
                    switch (str3.hashCode()) {
                        case -1926457382:
                            if (str3.equals("UMP_CoMoAdPersonalizationPurposeConsentStatus")) {
                                str = "google_analytics_default_allow_ad_personalization_signals";
                                str2 = "AD_PERSONALIZATION";
                                iIntValue = ((Integer) map.get(str3)).intValue();
                                if (iIntValue == -1) {
                                    if (iIntValue != 1) {
                                        if (iIntValue != 2) {
                                            if (iIntValue == 4) {
                                                break;
                                            } else if (iIntValue != 5) {
                                                Log.w("UserMessagingPlatform", "Invalid CoMo consent status: " + iIntValue);
                                                break;
                                            } else {
                                                Object objA = zzamVar.a(str);
                                                if (objA == null) {
                                                    Log.w("UserMessagingPlatform", "No default metadata");
                                                    break;
                                                } else if (objA instanceof Boolean) {
                                                    map2.put(str2, true != ((Boolean) objA).booleanValue() ? "DENIED" : "GRANTED");
                                                    break;
                                                } else if (!(objA instanceof String) || !objA.equals("eu_consent_policy") || ((!str2.equals("AD_PERSONALIZATION") && !str2.equals("AD_USER_DATA")) || num == null)) {
                                                    Log.w("UserMessagingPlatform", "Failed to get the default eu_consent_policy value.");
                                                    break;
                                                } else {
                                                    map2.put(str2, num.intValue() == 1 ? "DENIED" : "GRANTED");
                                                    break;
                                                }
                                            }
                                        } else {
                                            map2.put(str2, "DENIED");
                                            break;
                                        }
                                    } else {
                                        map2.put(str2, "GRANTED");
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                            break;
                        case -142866440:
                            if (!str3.equals("UMP_CoMoAnalyticsStoragePurposeConsentStatus")) {
                                break;
                            } else {
                                str = "google_analytics_default_allow_analytics_storage";
                                str2 = "ANALYTICS_STORAGE";
                                iIntValue = ((Integer) map.get(str3)).intValue();
                                if (iIntValue == -1) {
                                }
                            }
                            break;
                        case 1068702385:
                            if (!str3.equals("UMP_CoMoAdStoragePurposeConsentStatus")) {
                                break;
                            } else {
                                str = "google_analytics_default_allow_ad_storage";
                                str2 = "AD_STORAGE";
                                iIntValue = ((Integer) map.get(str3)).intValue();
                                if (iIntValue == -1) {
                                }
                            }
                            break;
                        case 1479307131:
                            if (!str3.equals("UMP_CoMoAdUserDataPurposeConsentStatus")) {
                                break;
                            } else {
                                str = "google_analytics_default_allow_ad_user_data";
                                str2 = "AD_USER_DATA";
                                iIntValue = ((Integer) map.get(str3)).intValue();
                                if (iIntValue == -1) {
                                }
                            }
                            break;
                    }
                }
            }
            zzamVar.c(map2);
        }
    }
}
