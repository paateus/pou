package ads_mobile_sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.common.base.Splitter;
import defpackage.d94;
import defpackage.ng1;
import defpackage.z94;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ca2 implements defpackage.j34 {
    public final Context a;
    public final o20 b;
    public final d94 c;
    public final z94 d;
    public final Set e;
    public ConnectivityManager f;
    public w92 g;
    public final ng1 h;
    public boolean i;
    public long j;
    public un3 k;
    public final AtomicBoolean l;
    public final AtomicInteger m;
    public final AtomicInteger n;

    public ca2(Context context, o20 o20Var, d94 d94Var, z94 z94Var, Set set) {
        context.getClass();
        o20Var.getClass();
        d94Var.getClass();
        z94Var.getClass();
        set.getClass();
        this.a = context;
        this.b = o20Var;
        this.c = d94Var;
        this.d = z94Var;
        this.e = set;
        this.h = tg1.b(false, 1, (Object) null);
        this.i = true;
        this.j = s80.N(s80.b.c(), u80.s(1, defpackage.w80.e));
        this.l = new AtomicBoolean(true);
        this.m = new AtomicInteger(0);
        this.n = new AtomicInteger(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0216 A[LOOP:0: B:98:0x0210->B:100:0x0216, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0171 A[Catch: all -> 0x0177, TRY_LEAVE, TryCatch #0 {all -> 0x0177, blocks: (B:62:0x0169, B:64:0x0171, B:69:0x0179, B:71:0x019d, B:77:0x01aa), top: B:107:0x0169 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0179 A[Catch: all -> 0x0177, TRY_ENTER, TryCatch #0 {all -> 0x0177, blocks: (B:62:0x0169, B:64:0x0171, B:69:0x0179, B:71:0x019d, B:77:0x01aa), top: B:107:0x0169 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ea A[Catch: all -> 0x01ef, TryCatch #2 {all -> 0x01ef, blocks: (B:85:0x01db, B:87:0x01ea, B:91:0x01f2, B:93:0x01fb, B:95:0x0201), top: B:109:0x01db }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fb A[Catch: all -> 0x01ef, TryCatch #2 {all -> 0x01ef, blocks: (B:85:0x01db, B:87:0x01ea, B:91:0x01f2, B:93:0x01fb, B:95:0x0201), top: B:109:0x01db }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, Network network, NetworkCapabilities networkCapabilities, boolean z, r10 r10Var) {
        x92 x92Var;
        ng1 ng1Var;
        NetworkCapabilities networkCapabilities2;
        long j2;
        ca2 ca2Var;
        boolean z2;
        Network network2;
        ng1 ng1Var2;
        ng1 ng1Var3;
        long j3;
        un3 un3Var;
        ca2 ca2Var2;
        Iterator it;
        ng1 ng1Var4;
        if (r10Var instanceof x92) {
            x92Var = (x92) r10Var;
            int i = x92Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                x92Var.i = i - Integer.MIN_VALUE;
            } else {
                x92Var = new x92(this, r10Var);
            }
        }
        Object obj = x92Var.g;
        Object objF = xz0.f();
        int i2 = x92Var.i;
        boolean z3 = true;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.h;
                x92Var.a = this;
                x92Var.b = network;
                x92Var.c = networkCapabilities;
                x92Var.d = ng1Var;
                x92Var.e = j;
                x92Var.f = z;
                x92Var.i = 1;
                if (ng1Var.c(null, x92Var) != objF) {
                    networkCapabilities2 = networkCapabilities;
                    j2 = j;
                    ca2Var = this;
                    z2 = z;
                    network2 = network;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    boolean z4 = x92Var.f;
                    j3 = x92Var.e;
                    ng1Var2 = (ng1) x92Var.c;
                    un3Var = (un3) x92Var.b;
                    ca2Var2 = x92Var.a;
                    n32.b(obj);
                    z3 = z4;
                    try {
                        if (s80.o(j3, ca2Var2.j) > 0) {
                            return j03.a;
                        }
                        ca2Var2.j = j3;
                        ca2Var2.k = un3Var;
                        Splitter splitter = f01.a;
                        f01.a(new ba2(j3));
                        ca2Var2.m.set(un3Var.a());
                        ca2Var2.n.set(un3Var.b());
                        if (z3 == ca2Var2.i) {
                            return j03.a;
                        }
                        f01.b("Device is now ".concat(z3 ? "online" : "offline"), null);
                        ca2Var2.i = z3;
                        ca2Var2.l.set(z3);
                        j03 j03Var = j03.a;
                        it = ca2Var2.e.iterator();
                        while (it.hasNext()) {
                        }
                        return j03.a;
                    } finally {
                    }
                }
                if (i2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j3 = x92Var.e;
                ng1Var3 = (ng1) x92Var.b;
                ca2 ca2Var3 = x92Var.a;
                n32.b(obj);
                ca2Var = ca2Var3;
                ng1Var4 = ng1Var3;
                try {
                    ca2Var.j = j3;
                    ca2Var.i = true;
                    ca2Var.l.set(true);
                    AtomicInteger atomicInteger = ca2Var.m;
                    un3 un3Var2 = ca2Var.k;
                    atomicInteger.set(un3Var2 == null ? un3Var2.a() : 0);
                    AtomicInteger atomicInteger2 = ca2Var.n;
                    un3 un3Var3 = ca2Var.k;
                    atomicInteger2.set(un3Var3 == null ? un3Var3.b() : -1);
                    j03 j03Var2 = j03.a;
                    ng1Var4.b(null);
                    ca2Var2 = ca2Var;
                    it = ca2Var2.e.iterator();
                    while (it.hasNext()) {
                        xs3.a(ca2Var2.b, new z92(z3, (defpackage.d04) it.next(), j3, null));
                    }
                    return j03.a;
                } catch (Throwable th) {
                    ng1Var4.b(null);
                    throw th;
                }
            }
            z2 = x92Var.f;
            j2 = x92Var.e;
            ng1Var = x92Var.d;
            networkCapabilities2 = (NetworkCapabilities) x92Var.c;
            network2 = (Network) x92Var.b;
            ca2Var = x92Var.a;
            n32.b(obj);
            if (s80.o(j2, ca2Var.j) <= 0) {
                return j03.a;
            }
            boolean z5 = ca2Var.i;
            ng1Var2.b(null);
            Splitter splitter2 = f01.a;
            f01.a(new y92(j2, z5));
            defpackage.wx3 wx3Var = o21.f;
            if (defpackage.wx3.h(ca2Var.a, "android.permission.ACCESS_NETWORK_STATE")) {
                if (networkCapabilities2 == null) {
                    if (network2 != null) {
                        ConnectivityManager connectivityManager = ca2Var.f;
                        if (connectivityManager == null) {
                            vz0.l("connectivityManager");
                            connectivityManager = null;
                        }
                        networkCapabilities2 = connectivityManager.getNetworkCapabilities(network2);
                    } else if (z2) {
                        ConnectivityManager connectivityManager2 = ca2Var.f;
                        if (connectivityManager2 == null) {
                            vz0.l("connectivityManager");
                            connectivityManager2 = null;
                        }
                        ConnectivityManager connectivityManager3 = ca2Var.f;
                        if (connectivityManager3 == null) {
                            vz0.l("connectivityManager");
                            connectivityManager3 = null;
                        }
                        networkCapabilities2 = connectivityManager2.getNetworkCapabilities(connectivityManager3.getActiveNetwork());
                    } else {
                        networkCapabilities2 = null;
                    }
                }
                boolean z6 = networkCapabilities2 != null && networkCapabilities2.hasCapability(12) && networkCapabilities2.hasCapability(16);
                f01.a(new aa2(j2, z6));
                un3Var = new un3(defpackage.ok3.d(ca2Var.a), defpackage.ok3.b(ca2Var.a, networkCapabilities2), defpackage.ok3.e(ca2Var.a), defpackage.ok3.f(ca2Var.a), defpackage.ok3.g(ca2Var.a), defpackage.ok3.a(ca2Var.a));
                ng1 ng1Var5 = ca2Var.h;
                x92Var.a = ca2Var;
                x92Var.b = un3Var;
                x92Var.c = ng1Var5;
                x92Var.d = null;
                x92Var.e = j2;
                x92Var.f = z6;
                x92Var.i = 2;
                if (ng1Var5.c(null, x92Var) != objF) {
                    z3 = z6;
                    j3 = j2;
                    ca2Var2 = ca2Var;
                    ng1Var2 = ng1Var5;
                    if (s80.o(j3, ca2Var2.j) > 0) {
                    }
                }
            } else {
                ng1Var3 = ca2Var.h;
                x92Var.a = ca2Var;
                x92Var.b = ng1Var3;
                x92Var.c = null;
                x92Var.d = null;
                x92Var.e = j2;
                x92Var.i = 3;
                if (ng1Var3.c(null, x92Var) != objF) {
                    j3 = j2;
                    ng1Var4 = ng1Var3;
                    ca2Var.j = j3;
                    ca2Var.i = true;
                    ca2Var.l.set(true);
                    AtomicInteger atomicInteger3 = ca2Var.m;
                    un3 un3Var22 = ca2Var.k;
                    atomicInteger3.set(un3Var22 == null ? un3Var22.a() : 0);
                    AtomicInteger atomicInteger22 = ca2Var.n;
                    un3 un3Var32 = ca2Var.k;
                    atomicInteger22.set(un3Var32 == null ? un3Var32.b() : -1);
                    j03 j03Var22 = j03.a;
                    ng1Var4.b(null);
                    ca2Var2 = ca2Var;
                    it = ca2Var2.e.iterator();
                    while (it.hasNext()) {
                    }
                    return j03.a;
                }
            }
            return objF;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) {
        p92 p92Var;
        ca2 ca2Var;
        if (r10Var instanceof p92) {
            p92Var = (p92) r10Var;
            int i = p92Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                p92Var.d = i - Integer.MIN_VALUE;
            } else {
                p92Var = new p92(this, r10Var);
            }
        }
        p92 p92Var2 = p92Var;
        Object obj = p92Var2.b;
        Object objF = xz0.f();
        int i2 = p92Var2.d;
        w92 w92Var = null;
        if (i2 == 0) {
            n32.b(obj);
            a aVar = s80.b;
            this.c.getClass();
            long jT = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
            Object systemService = this.a.getSystemService((Class<Object>) ConnectivityManager.class);
            systemService.getClass();
            this.f = (ConnectivityManager) systemService;
            defpackage.wx3 wx3Var = o21.f;
            if (defpackage.wx3.h(this.a, "android.permission.ACCESS_NETWORK_STATE")) {
                this.g = new w92(this);
                try {
                    int i3 = Build.VERSION.SDK_INT;
                    ConnectivityManager connectivityManager = this.f;
                    if (i3 < 31) {
                        if (connectivityManager == null) {
                            vz0.l("connectivityManager");
                            connectivityManager = null;
                        }
                        w92 w92Var2 = this.g;
                        if (w92Var2 == null) {
                            vz0.l("callback");
                        } else {
                            w92Var = w92Var2;
                        }
                        connectivityManager.registerDefaultNetworkCallback(w92Var);
                    } else {
                        if (connectivityManager == null) {
                            vz0.l("connectivityManager");
                            connectivityManager = null;
                        }
                        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(1).addTransportType(0).addTransportType(3).build();
                        w92 w92Var3 = this.g;
                        if (w92Var3 == null) {
                            vz0.l("callback");
                        } else {
                            w92Var = w92Var3;
                        }
                        connectivityManager.registerBestMatchingNetworkCallback(networkRequestBuild, w92Var, new Handler(Looper.getMainLooper()));
                    }
                } catch (Exception e) {
                    ((as3) this.d).a("Failed to register network callbacks.", (Throwable) e);
                }
            }
            p92Var2.a = this;
            p92Var2.d = 1;
            if (a(jT, null, null, true, p92Var2) == objF) {
                return objF;
            }
            ca2Var = this;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ca2Var = p92Var2.a;
            n32.b(obj);
        }
        oa2.a = ca2Var;
        return new q01(j03.a);
    }

    public final boolean c() {
        return this.l.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        o92 o92Var;
        ng1 ng1Var;
        if (r10Var instanceof o92) {
            o92Var = (o92) r10Var;
            int i = o92Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                o92Var.e = i - Integer.MIN_VALUE;
            } else {
                o92Var = new o92(this, r10Var);
            }
        }
        Object obj = o92Var.c;
        Object objF = xz0.f();
        int i2 = o92Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.h;
            o92Var.a = this;
            o92Var.b = ng1Var;
            o92Var.e = 1;
            if (ng1Var.c(null, o92Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = o92Var.b;
            ca2 ca2Var = o92Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = ca2Var;
        }
        try {
            un3 un3Var = this.k;
            return un3Var == null ? new un3(defpackage.ok3.d(this.a), defpackage.ok3.b(this.a, null), defpackage.ok3.e(this.a), defpackage.ok3.f(this.a), defpackage.ok3.g(this.a), defpackage.ok3.a(this.a)) : un3Var;
        } finally {
            ng1Var.b(null);
        }
    }

    public final int a() {
        return this.m.get();
    }

    public final int b() {
        return this.n.get();
    }
}
