package ads_mobile_sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.view.View;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ra2 implements defpackage.ah3, defpackage.k34 {
    public final Context a;
    public final ExecutorService b;
    public NetworkCapabilities c = null;
    public Network d = null;

    public ra2(Context context, ExecutorService executorService) {
        this.a = context;
        this.b = executorService;
    }

    @Override // defpackage.ah3
    public final void a(HashMap map) {
        NetworkCapabilities networkCapabilities;
        synchronized (this) {
            networkCapabilities = this.c;
        }
        map.put("ntc", networkCapabilities);
        map.put("nt", Long.valueOf(b()));
    }

    public final long b() {
        synchronized (this) {
            try {
                NetworkCapabilities networkCapabilities = this.c;
                if (networkCapabilities != null) {
                    if (networkCapabilities.hasTransport(4)) {
                        return 2L;
                    }
                    if (this.c.hasTransport(1)) {
                        return 1L;
                    }
                    if (this.c.hasTransport(0)) {
                        return 0L;
                    }
                }
                return -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        try {
            ((ConnectivityManager) Preconditions.r(this.a.getSystemService("connectivity"))).registerDefaultNetworkCallback(new qa2(this));
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.ah3
    public final void a(HashMap map, Context context, View view) {
    }

    @Override // defpackage.k34
    public final ListenableFuture a() {
        return Futures.l(new Runnable() { // from class: v54
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c();
            }
        }, this.b);
    }

    @Override // defpackage.ah3
    public final void b(HashMap map) {
    }
}
