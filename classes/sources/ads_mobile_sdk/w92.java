package ads_mobile_sdk;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.SystemClock;
import com.google.common.base.Splitter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w92 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ ca2 a;

    public w92(ca2 ca2Var) {
        this.a = ca2Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        network.getClass();
        a aVar = s80.b;
        this.a.c.getClass();
        long jT = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
        Splitter splitter = f01.a;
        f01.a(new q92(jT, network));
        ca2 ca2Var = this.a;
        o20 o20Var = ca2Var.b;
        r92 r92Var = new r92(ca2Var, jT, network, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(r92Var, null), 2, (Object) null);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        network.getClass();
        networkCapabilities.getClass();
        a aVar = s80.b;
        this.a.c.getClass();
        long jT = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
        Splitter splitter = f01.a;
        f01.a(new s92(jT, network, networkCapabilities));
        ca2 ca2Var = this.a;
        o20 o20Var = ca2Var.b;
        t92 t92Var = new t92(ca2Var, jT, network, networkCapabilities, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(t92Var, null), 2, (Object) null);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        a aVar = s80.b;
        this.a.c.getClass();
        long jT = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
        Splitter splitter = f01.a;
        f01.a(new u92(jT, network));
        ca2 ca2Var = this.a;
        o20 o20Var = ca2Var.b;
        v92 v92Var = new v92(ca2Var, jT, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(v92Var, null), 2, (Object) null);
    }
}
