package com.fyber.inneractive.sdk.config.cellular;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import com.fyber.inneractive.sdk.util.b1;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    public final ExecutorService a = Executors.newSingleThreadExecutor();
    public h b;
    public final TelephonyManager c;

    public b(TelephonyManager telephonyManager, h hVar) {
        this.c = telephonyManager;
        this.b = hVar;
    }

    public final void a() {
        this.b = null;
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null) {
            telephonyManager.unregisterTelephonyCallback(this);
        }
        this.a.shutdownNow();
    }

    public final void b() {
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null) {
            telephonyManager.registerTelephonyCallback(this.a, this);
        }
    }

    public final void c() {
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null) {
            telephonyManager.unregisterTelephonyCallback(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0034 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        b1 b1Var;
        int networkType = telephonyDisplayInfo.getNetworkType();
        int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
        if (overrideNetworkType == 2 || overrideNetworkType == 3 || overrideNetworkType == 5) {
            b1Var = b1.MOBILE_5G;
        } else if (networkType == 0) {
            b1Var = b1.UNKNOWN;
        } else if (networkType == 3) {
            b1Var = b1.MOBILE_3G;
        } else if (networkType == 18) {
            b1Var = b1.WIFI;
        } else if (networkType == 20) {
            b1Var = b1.MOBILE_5G;
        } else if (networkType != 5 && networkType != 6) {
            switch (networkType) {
                default:
                    switch (networkType) {
                        case 12:
                        case 14:
                        case 15:
                            break;
                        case 13:
                            b1Var = b1.MOBILE_4G;
                            break;
                        default:
                            b1Var = b1.CELLULAR;
                            break;
                    }
                case 8:
                case 9:
                case 10:
                    break;
            }
        }
        h hVar = this.b;
        if (hVar != null) {
            hVar.a(b1Var);
        }
    }
}
