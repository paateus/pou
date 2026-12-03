package com.fyber.inneractive.sdk.config.cellular;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.b1;
import com.fyber.inneractive.sdk.util.k;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f extends ConnectivityManager.NetworkCallback {
    public h a;
    public final ConnectivityManager b;

    public f(ConnectivityManager connectivityManager, h hVar) {
        this.a = hVar;
        this.b = connectivityManager;
    }

    public final void a() {
        this.a = null;
        ConnectivityManager connectivityManager = this.b;
        if (connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(this);
            } catch (Throwable th) {
                IAlog.a("failed to unregister network callback", th, new Object[0]);
            }
        }
    }

    public final void b() {
        ConnectivityManager connectivityManager = this.b;
        if (connectivityManager != null) {
            try {
                connectivityManager.registerDefaultNetworkCallback(this);
            } catch (Throwable th) {
                IAlog.a("failed to register network callback", th, new Object[0]);
            }
        }
    }

    public final void c() {
        ConnectivityManager connectivityManager = this.b;
        if (connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(this);
            } catch (Throwable th) {
                IAlog.a("failed to unregister network callback", th, new Object[0]);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003b A[FALL_THROUGH] */
    @Override // android.net.ConnectivityManager.NetworkCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        b1 b1Var = b1.UNKNOWN;
        if (networkCapabilities.hasTransport(3)) {
            b1Var = b1.ETHERNET;
        } else if (networkCapabilities.hasTransport(0)) {
            int iH = k.h();
            if (iH != 0) {
                if (iH == 3) {
                    b1Var = b1.MOBILE_3G;
                } else if (iH == 18) {
                    b1Var = b1.WIFI;
                } else if (iH == 20) {
                    b1Var = b1.MOBILE_5G;
                } else if (iH != 5 && iH != 6) {
                    switch (iH) {
                        default:
                            switch (iH) {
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
            }
        } else if (networkCapabilities.hasTransport(1)) {
            b1Var = b1.WIFI;
        }
        h hVar = this.a;
        if (hVar != null) {
            hVar.a(b1Var);
        }
    }
}
