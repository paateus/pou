package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.PathProvider;
import defpackage.jq0;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ServiceLocator {
    private static volatile ServiceLocator INSTANCE;
    public static final q1 d = new q1();
    public final Context a;
    public final HashMap b;
    public final HashMap c;

    public ServiceLocator(Context context) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = new HashMap();
        this.c = new HashMap();
        b();
    }

    public final Object a(Class cls) {
        for (Class cls2 : this.b.keySet()) {
            if (cls2.isAssignableFrom(cls)) {
                Object obj = this.c.get(cls2);
                if (obj != null) {
                    return obj;
                }
                r1 r1Var = (r1) this.b.get(cls2);
                if (r1Var == null) {
                    kn.a("Unknown class");
                    return null;
                }
                Object objA = r1Var.a();
                if (r1Var.a) {
                    this.c.put(cls2, objA);
                }
                return objA;
            }
        }
        jq0.a("Unknown dependency for ", cls);
        return null;
    }

    public final void b() {
        this.b.put(com.vungle.ads.internal.task.d.class, new z1(this));
        this.b.put(com.vungle.ads.internal.task.g.class, new a2(this));
        this.b.put(VungleApiClient.class, new b2(this));
        this.b.put(com.vungle.ads.internal.platform.f.class, new c2(this));
        this.b.put(com.vungle.ads.internal.executor.a.class, new d2());
        this.b.put(com.vungle.ads.internal.omsdk.c.class, new e2(this));
        this.b.put(com.vungle.ads.internal.omsdk.d.class, new f2());
        this.b.put(FilePreferences.class, new g2(this));
        this.b.put(com.vungle.ads.internal.locale.a.class, new h2());
        this.b.put(com.vungle.ads.internal.bidding.e.class, new s1(this));
        this.b.put(PathProvider.class, new t1(this));
        this.b.put(com.vungle.ads.internal.downloader.n.class, new u1(this));
        this.b.put(com.vungle.ads.internal.downloader.t.class, new v1(this));
        this.b.put(com.vungle.ads.internal.util.k.class, new w1());
        this.b.put(com.vungle.ads.internal.signals.j.class, new x1(this));
        this.b.put(com.vungle.ads.internal.network.r.class, new y1(this));
    }

    public final synchronized boolean c() {
        HashMap map;
        map = this.c;
        for (Class cls : this.b.keySet()) {
            if (cls.isAssignableFrom(com.vungle.ads.internal.downloader.t.class)) {
            }
        }
        throw new IllegalArgumentException("Unknown dependency for " + com.vungle.ads.internal.downloader.t.class);
        return map.containsKey(cls);
    }

    public final synchronized <T> T getService(Class<T> cls) {
        cls.getClass();
        return (T) a(cls);
    }

    public /* synthetic */ ServiceLocator(Context context, int i) {
        this(context);
    }
}
