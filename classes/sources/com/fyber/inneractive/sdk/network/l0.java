package com.fyber.inneractive.sdk.network;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l0 {
    public static final h0 g = new h0();
    public final PriorityBlockingQueue a = new PriorityBlockingQueue(100, new k0());
    public volatile boolean b = false;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final ThreadPoolExecutor d = new ThreadPoolExecutor(6, 6, 1000, TimeUnit.SECONDS, new LinkedBlockingQueue(100), g);
    public final i0 e = new i0(this);
    public final j1 f = new j1();

    public static void b(l lVar, o0 o0Var, t0 t0Var) {
        try {
            if (t0Var.a || o0Var == null) {
                return;
            }
            t0Var.a(o0Var.a, null, false, a(lVar));
        } catch (Exception e) {
            IAlog.a("failed notifying the listener request complete for url: %s msg: %s", t0Var.r(), e.getMessage());
            if (t0Var.a) {
                return;
            }
            t0Var.a(null, e, false, a(lVar));
        }
    }

    public final o0 a(t0 t0Var, l lVar) throws Exception {
        if (lVar != null) {
            try {
                if (!t0Var.a) {
                    int i = lVar.a;
                    if (i != 200 && (i < 300 || i >= 304)) {
                        if (i == 304) {
                            t0Var.a(null, new g(), false, a(lVar));
                            return null;
                        }
                        t0Var.a(null, new k1(lVar.b, lVar.a), false, a(lVar));
                        return null;
                    }
                    return t0Var.a(lVar, lVar.d, i);
                }
            } catch (t1 e) {
                IAlog.a("failed parsing network request but will retry url: %s msg: %s", t0Var.r(), e.getMessage());
                if (c(t0Var)) {
                    throw e;
                }
                throw new s1(e);
            } catch (Exception e2) {
                IAlog.a("failed parsing network request url: %s msg: %s", t0Var.r(), e2.getMessage());
                throw e2;
            }
        }
        return null;
    }

    public final boolean c(t0 t0Var) {
        if (!t0Var.u()) {
            return false;
        }
        t0Var.f = i1.QUEUED_FOR_RETRY;
        p0 p0Var = t0Var.d;
        if (p0Var != null) {
            p0Var.a("sdkRequestEndedButWillBeRetried");
        }
        long jG = t0Var.g();
        IAlog.e("retryNetworkRequest queue up in main thread - %s with delay of %d", t0Var.getClass().getName(), Long.valueOf(jG));
        this.c.postDelayed(new j0(this, t0Var), jG);
        return true;
    }

    public final void b(t0 t0Var) {
        j1 j1Var = this.f;
        j1Var.getClass();
        String str = t0Var.g;
        IAlog.a("%s : NetworkRequestWatchdog : finalize request: %s", IAlog.a(j1Var), str);
        n1 n1Var = (n1) j1Var.a.get(str);
        if (n1Var != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(n1Var.d);
        }
        j1Var.a.remove(str);
    }

    public final void a(t0 t0Var) {
        p0 p0Var;
        if (this.a.offer(t0Var)) {
            i1 i1Var = i1.QUEUED;
            t0Var.f = i1Var;
            if (i1Var != i1.QUEUED_FOR_RETRY || (p0Var = t0Var.d) == null) {
                return;
            }
            p0Var.a("sdkRequestEndedButWillBeRetried");
            return;
        }
        IAlog.a("Request queue is full! current request is dropped! %s", t0Var.r());
    }

    public static void a(l lVar, o0 o0Var, t0 t0Var) {
        try {
            if (t0Var.a || t0Var.h() == null || o0Var == null || lVar == null || lVar.a != 200) {
                return;
            }
            t0Var.a(o0Var, t0Var.h(), lVar.e);
        } catch (Exception e) {
            IAlog.a("Failed cache network response data for url: %s msg: %s", t0Var.r(), e.getMessage());
        }
    }

    public static HashMap a(l lVar) {
        if (lVar != null) {
            return com.fyber.inneractive.sdk.util.s.a(lVar.d);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final l a(t0 t0Var, a aVar) throws Exception {
        String str;
        try {
            if (t0Var.a) {
                return null;
            }
            if (aVar != null) {
                str = aVar.a;
            } else {
                str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            a();
            return t0Var.a(str);
        } catch (b e) {
            e = e;
            IAlog.a("failed sending network request for url: %s msg: %s", t0Var.r(), e.getMessage());
            if (this.c(t0Var)) {
                throw new t1(e);
            }
            throw new s1(e);
        } catch (t1 e2) {
            IAlog.a("failed sending network request but will retry url: %s msg: %s", t0Var.r(), e2.getMessage());
            if (this.c(t0Var)) {
                throw e2;
            }
            throw new s1(e2);
        } catch (SocketTimeoutException e3) {
            e = e3;
            IAlog.a("failed sending network request for url: %s msg: %s", t0Var.r(), e.getMessage());
            if (this.c(t0Var)) {
            }
        } catch (UnknownHostException e4) {
            e = e4;
            IAlog.a("failed sending network request for url: %s msg: %s", t0Var.r(), e.getMessage());
            if (this.c(t0Var)) {
            }
        } catch (Exception e5) {
            IAlog.a("failed sending network request for url: %s msg: %s", t0Var.r(), e5.getMessage());
            throw e5;
        }
    }

    public static void a() throws b {
        Boolean boolC = ((com.fyber.inneractive.sdk.config.global.features.l) IAConfigManager.Q.N.a(com.fyber.inneractive.sdk.config.global.features.l.class)).c("should_use_is_network_connected");
        if (boolC != null ? boolC.booleanValue() : false) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) com.fyber.inneractive.sdk.util.o.a.getSystemService("connectivity");
                NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
                if (com.fyber.inneractive.sdk.util.o.a("android.permission.ACCESS_NETWORK_STATE") && activeNetworkInfo != null) {
                    if (activeNetworkInfo.isConnectedOrConnecting()) {
                        return;
                    }
                }
                throw new b("No network connection");
            } catch (Throwable unused) {
                IAlog.b("Error retrieved when trying to get the network state - Perhaps you forgot to declare android.permission.ACCESS_NETWORK_STATE in your Android manifest file.", new Object[0]);
            }
        }
    }
}
