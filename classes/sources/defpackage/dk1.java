package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class dk1 extends mz {
    public static final String j = wa1.f("NetworkStateTracker");
    public final ConnectivityManager g;
    public b h;
    public a i;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            wa1.c().a(dk1.j, "Network broadcast received", new Throwable[0]);
            dk1 dk1Var = dk1.this;
            dk1Var.d(dk1Var.g());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends ConnectivityManager.NetworkCallback {
        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            wa1.c().a(dk1.j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            dk1 dk1Var = dk1.this;
            dk1Var.d(dk1Var.g());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            wa1.c().a(dk1.j, "Network connection lost", new Throwable[0]);
            dk1 dk1Var = dk1.this;
            dk1Var.d(dk1Var.g());
        }
    }

    public dk1(Context context, ou2 ou2Var) {
        super(context, ou2Var);
        this.g = (ConnectivityManager) this.b.getSystemService("connectivity");
        if (j()) {
            this.h = new b();
        } else {
            this.i = new a();
        }
    }

    public static boolean j() {
        return true;
    }

    @Override // defpackage.mz
    public void e() {
        if (!j()) {
            wa1.c().a(j, "Registering broadcast receiver", new Throwable[0]);
            this.b.registerReceiver(this.i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            wa1.c().a(j, "Registering network callback", new Throwable[0]);
            this.g.registerDefaultNetworkCallback(this.h);
        } catch (IllegalArgumentException | SecurityException e) {
            wa1.c().b(j, "Received exception while registering network callback", e);
        }
    }

    @Override // defpackage.mz
    public void f() {
        if (!j()) {
            wa1.c().a(j, "Unregistering broadcast receiver", new Throwable[0]);
            this.b.unregisterReceiver(this.i);
            return;
        }
        try {
            wa1.c().a(j, "Unregistering network callback", new Throwable[0]);
            this.g.unregisterNetworkCallback(this.h);
        } catch (IllegalArgumentException | SecurityException e) {
            wa1.c().b(j, "Received exception while unregistering network callback", e);
        }
    }

    public ck1 g() {
        NetworkInfo activeNetworkInfo = this.g.getActiveNetworkInfo();
        boolean z = false;
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zI = i();
        boolean zA = dz.a(this.g);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z = true;
        }
        return new ck1(z2, zI, zA, z);
    }

    @Override // defpackage.mz
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public ck1 b() {
        return g();
    }

    public boolean i() {
        try {
            NetworkCapabilities networkCapabilities = this.g.getNetworkCapabilities(this.g.getActiveNetwork());
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(16)) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException e) {
            wa1.c().b(j, "Unable to validate active network", e);
            return false;
        }
    }
}
