package com.fyber.inneractive.sdk.util;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public enum b1 {
    UNKNOWN(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED),
    ETHERNET("3g"),
    WIFI("wifi"),
    MOBILE_3G("3g"),
    MOBILE_4G("4g"),
    MOBILE_5G("5g"),
    CELLULAR("Cellular");

    final String key;

    b1(String str) {
        this.key = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006e A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b1 a() {
        b1 b1Var;
        NetworkInfo activeNetworkInfo;
        int type = (!o.a("android.permission.ACCESS_NETWORK_STATE") || (activeNetworkInfo = ((ConnectivityManager) o.a.getSystemService("connectivity")).getActiveNetworkInfo()) == null) ? 8 : activeNetworkInfo.getType();
        if (type == 9) {
            return ETHERNET;
        }
        if (type != 0) {
            if (type == 1) {
                return WIFI;
            }
            if (type != 2 && type != 3 && type != 4 && type != 5) {
                return UNKNOWN;
            }
        }
        com.fyber.inneractive.sdk.config.cellular.a aVar = IAConfigManager.Q.O;
        if (aVar == null || aVar.a == null) {
            int iH = k.h();
            if (iH == 0) {
                b1Var = UNKNOWN;
            } else if (iH == 3) {
                b1Var = MOBILE_3G;
            } else if (iH == 18) {
                b1Var = WIFI;
            } else if (iH == 20) {
                b1Var = MOBILE_5G;
            } else if (iH != 5 && iH != 6) {
                switch (iH) {
                    default:
                        switch (iH) {
                            case 12:
                            case 14:
                            case 15:
                                break;
                            case 13:
                                b1Var = MOBILE_4G;
                                break;
                            default:
                                b1Var = CELLULAR;
                                break;
                        }
                    case 8:
                    case 9:
                    case 10:
                        break;
                }
            }
        } else {
            b1Var = aVar.b;
        }
        return b1Var == UNKNOWN ? k.h() == 13 ? MOBILE_4G : MOBILE_3G : b1Var;
    }

    public final String b() {
        return this.key;
    }
}
