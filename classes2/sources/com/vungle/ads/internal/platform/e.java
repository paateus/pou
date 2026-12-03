package com.vungle.ads.internal.platform;

import android.content.Context;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.ProxyInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.es2;
import defpackage.l32;
import defpackage.n32;
import defpackage.oj;
import defpackage.v82;
import defpackage.vz0;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.Locale;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class e {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a() {
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        String lowerCase4;
        String lowerCase5;
        String str = Build.FINGERPRINT;
        String str2 = "";
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (lowerCase == null) {
                lowerCase = "";
            }
        }
        String str3 = Build.MODEL;
        if (str3 != null) {
            lowerCase2 = str3.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (lowerCase2 == null) {
                lowerCase2 = "";
            }
        }
        String str4 = Build.PRODUCT;
        if (str4 != null) {
            lowerCase3 = str4.toLowerCase(Locale.ROOT);
            lowerCase3.getClass();
            if (lowerCase3 == null) {
                lowerCase3 = "";
            }
        }
        String str5 = Build.BRAND;
        if (str5 != null) {
            lowerCase4 = str5.toLowerCase(Locale.ROOT);
            lowerCase4.getClass();
            if (lowerCase4 == null) {
                lowerCase4 = "";
            }
        }
        String str6 = Build.MANUFACTURER;
        if (str6 != null) {
            lowerCase5 = str6.toLowerCase(Locale.ROOT);
            lowerCase5.getClass();
            if (lowerCase5 == null) {
                lowerCase5 = "";
            }
        }
        String str7 = Build.BOARD;
        if (str7 != null) {
            String lowerCase6 = str7.toLowerCase(Locale.ROOT);
            lowerCase6.getClass();
            if (lowerCase6 != null) {
                str2 = lowerCase6;
            }
        }
        String[] strArr = Build.SUPPORTED_ABIS;
        strArr.getClass();
        String lowerCase7 = oj.Z(strArr, null, null, null, 0, null, null, 63, null).toLowerCase(Locale.ROOT);
        lowerCase7.getClass();
        return es2.R(lowerCase, "generic", false, 2, null) || es2.R(lowerCase, "emulator", false, 2, null) || es2.R(lowerCase2, "google_sdk", false, 2, null) || es2.R(lowerCase2, "emulator", false, 2, null) || es2.R(lowerCase3, ServiceProvider.NAMED_SDK, false, 2, null) || es2.R(lowerCase3, "vbox", false, 2, null) || es2.R(lowerCase4, "generic", false, 2, null) || es2.R(lowerCase5, "genymotion", false, 2, null) || es2.R(str2, "nox", false, 2, null) || es2.R(lowerCase7, "x86", false, 2, null);
    }

    public static String b(Context context) {
        Object objB;
        context.getClass();
        if (Build.VERSION.SDK_INT < 28) {
            return "n/a";
        }
        try {
            l32.a aVar = l32.b;
            String string = Settings.Global.getString(context.getContentResolver(), "private_dns_mode");
            if (string == null) {
                string = "opportunistic";
            }
            if (vz0.a(string, "hostname")) {
                String string2 = Settings.Global.getString(context.getContentResolver(), "private_dns_specifier");
                if (string2 == null) {
                    string2 = "";
                }
                string = "hostname(" + string2 + ')';
            }
            objB = l32.b(string);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.g(objB)) {
            objB = "unknown";
        }
        return (String) objB;
    }

    public static int c(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        return ((SensorManager) systemService).getSensorList(-1).size();
    }

    public static boolean d(Context context) {
        context.getClass();
        return Settings.canDrawOverlays(context);
    }

    public static boolean e(Context context) {
        Object objB;
        boolean zA;
        context.getClass();
        try {
            l32.a aVar = l32.b;
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                zA = false;
            } else {
                LinkProperties linkProperties = connectivityManager.getLinkProperties(activeNetwork);
                zA = a(linkProperties != null ? linkProperties.getHttpProxy() : null);
            }
            objB = l32.b(Boolean.valueOf(zA));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (l32.g(objB)) {
            objB = bool;
        }
        return ((Boolean) objB).booleanValue();
    }

    public static boolean f(Context context) {
        Object objB;
        context.getClass();
        try {
            l32.a aVar = l32.b;
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network[] allNetworks = connectivityManager.getAllNetworks();
            allNetworks.getClass();
            int length = allNetworks.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i < length) {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(allNetworks[i]);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                        z = true;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            objB = l32.b(Boolean.valueOf(z));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (l32.g(objB)) {
            objB = bool;
        }
        return ((Boolean) objB).booleanValue();
    }

    public static boolean a(ProxyInfo proxyInfo) {
        if (proxyInfo == null) {
            return false;
        }
        String host = proxyInfo.getHost();
        return (host != null && host.length() > 0 && proxyInfo.getPort() > 0) || (proxyInfo.getPacFileUrl() != null && !vz0.a(proxyInfo.getPacFileUrl(), Uri.EMPTY));
    }

    public static String a(Context context) {
        Object objB;
        String string;
        context.getClass();
        try {
            l32.a aVar = l32.b;
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                string = "none";
            } else {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities == null) {
                    string = "unknown";
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (networkCapabilities.hasTransport(1)) {
                        sb.append("wifi");
                    } else if (networkCapabilities.hasTransport(0)) {
                        sb.append("cellular");
                    } else if (networkCapabilities.hasTransport(3)) {
                        sb.append("ethernet");
                    } else {
                        sb.append("other");
                    }
                    if (networkCapabilities.hasTransport(4)) {
                        sb.append("+vpn");
                    }
                    if (connectivityManager.isActiveNetworkMetered()) {
                        sb.append("+metered");
                    }
                    string = sb.toString();
                }
            }
            objB = l32.b(string);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        return (String) (l32.g(objB) ? "unknown" : objB);
    }

    public static String a(Throwable th) {
        boolean z;
        if (th == null) {
            return "none";
        }
        Iterator it = v82.g(th, d.a).iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((Throwable) it.next()) instanceof CertificateException) {
                z = true;
                break;
            }
        }
        boolean z2 = th instanceof SSLHandshakeException;
        if (z2 && z) {
            return "SSL_CERT_ERROR";
        }
        if (z2) {
            return "SSL_HANDSHAKE";
        }
        if (th instanceof SSLPeerUnverifiedException) {
            return "SSL_PEER_UNVERIFIED";
        }
        if (th instanceof SSLException) {
            return "SSL_ERROR";
        }
        if (th instanceof UnknownHostException) {
            return "DNS_FAILURE";
        }
        if (th instanceof ConnectException) {
            return "CONNECT_FAILURE";
        }
        if (th instanceof SocketTimeoutException) {
            return "TIMEOUT";
        }
        if (th instanceof SocketException) {
            SocketException socketException = (SocketException) th;
            String message = socketException.getMessage();
            if (message != null && es2.P(message, "reset", true)) {
                return "CONNECTION_RESET";
            }
            String message2 = socketException.getMessage();
            if (message2 != null && es2.P(message2, "abort", true)) {
                return "CONNECTION_ABORT";
            }
            String message3 = socketException.getMessage();
            return (message3 == null || !es2.P(message3, "closed", true)) ? "SOCKET_ERROR" : "CONNECTION_CLOSED";
        }
        return th.getClass().getSimpleName();
    }
}
