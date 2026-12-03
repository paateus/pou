package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ok3 {
    public static final int a(Context context) {
        NetworkInfo activeNetworkInfo;
        context.getClass();
        if (!c(context, "android.permission.ACCESS_NETWORK_STATE") || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService(ConnectivityManager.class)).getActiveNetworkInfo()) == null) {
            return -1;
        }
        return activeNetworkInfo.getDetailedState().ordinal();
    }

    public static final int b(Context context, NetworkCapabilities networkCapabilities) {
        context.getClass();
        if (!c(context, "android.permission.ACCESS_NETWORK_STATE") || networkCapabilities == null) {
            return -1;
        }
        if (networkCapabilities.hasTransport(3)) {
            return 9;
        }
        if (networkCapabilities.hasTransport(1)) {
            return 1;
        }
        return networkCapabilities.hasTransport(0) ? 0 : -1;
    }

    public static final boolean c(Context context, String str) {
        context.getClass();
        str.getClass();
        return context.checkSelfPermission(str) == 0;
    }

    public static final String d(Context context) {
        context.getClass();
        String networkOperator = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getNetworkOperator();
        networkOperator.getClass();
        return networkOperator;
    }

    public static final int e(Context context) {
        context.getClass();
        if (c(context, "android.permission.READ_PHONE_STATE") || (Build.VERSION.SDK_INT >= 33 && c(context, "android.permission.READ_BASIC_PHONE_STATE"))) {
            return ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getDataNetworkType();
        }
        return 0;
    }

    public static final int f(Context context) {
        context.getClass();
        return ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getPhoneType();
    }

    public static final boolean g(Context context) {
        context.getClass();
        if (c(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return ((ConnectivityManager) context.getSystemService(ConnectivityManager.class)).isActiveNetworkMetered();
        }
        return false;
    }
}
