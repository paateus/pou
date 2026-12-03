package com.vungle.ads.internal.signals;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.s3;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.g12;
import defpackage.i81;
import defpackage.k81;
import defpackage.s92;
import defpackage.u31;
import defpackage.v21;
import defpackage.y61;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class j {
    public final Context a;
    public final v21 b;
    public long c;
    public long d;
    public long e;
    public int f;
    public long g;
    public c h;
    public ConcurrentHashMap i;
    public final g81 j;
    public com.vungle.ads.internal.session.b k;

    public j(Context context) {
        context.getClass();
        this.a = context;
        this.b = u31.b(null, e.a, 1, null);
        this.d = System.currentTimeMillis();
        this.f = -1;
        this.i = new ConcurrentHashMap();
        k81 k81Var = k81.a;
        this.j = i81.b(k81Var, new g(context));
        e();
        this.g = c().a("vungle_signal_session_creation_time", -1L);
        f();
        this.h = new c(this.f);
        com.vungle.ads.internal.session.b bVar = new com.vungle.ads.internal.session.b(context, this.h.a(), a(i81.b(k81Var, new h(context))), b(i81.b(k81Var, new i(context))));
        this.k = bVar;
        this.h.a(bVar.b());
        boolean z = u.a;
        t.a("SignalManager", new d(this));
        try {
            this.h.a(1 ^ (com.vungle.ads.internal.platform.e.a() ? 1 : 0));
            this.h.e(com.vungle.ads.internal.platform.e.f(context) ? 1 : 0);
            this.h.c(com.vungle.ads.internal.platform.e.d(context) ? 1 : 0);
            this.h.d(com.vungle.ads.internal.platform.e.c(context));
            this.h.b(com.vungle.ads.internal.platform.e.e(context) ? 1 : 0);
        } catch (Exception e) {
            boolean z2 = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to collect device signals: ");
            sbA.append(e.getLocalizedMessage());
            t.b("SignalManager", sbA.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[PHI: r1
      0x0044: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:19:0x004e, B:14:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Context context, m mVar) {
        int i;
        Configuration configuration;
        mVar.getClass();
        this.h.b().clear();
        this.h.b().add(mVar);
        int i2 = 0;
        m mVar2 = (m) this.h.b().get(0);
        if (context == null) {
            context = this.a;
        }
        Resources resources = context.getResources();
        Integer numValueOf = (resources == null || (configuration = resources.getConfiguration()) == null) ? null : Integer.valueOf(configuration.orientation);
        if (numValueOf == null) {
            if (numValueOf != null) {
                i = 1;
                if (numValueOf.intValue() == 1) {
                    i2 = i;
                }
            }
            if (numValueOf == null || numValueOf.intValue() != 0) {
                i2 = -1;
            }
        } else {
            i = 2;
            if (numValueOf.intValue() == 2) {
            }
        }
        mVar2.a(i2);
    }

    public final void b(String str) {
        if (str == null || str.length() == 0 || this.h.d.isEmpty()) {
            return;
        }
        ((m) this.h.d.get(0)).c = str;
    }

    public final FilePreferences c() {
        return (FilePreferences) this.j.getValue();
    }

    public final String d() {
        return this.h.b;
    }

    public final void e() {
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        com.vungle.ads.internal.util.a.a(new f(this));
    }

    public final void f() {
        if (this.f == -1) {
            this.f = c().a("vungle_signal_session_count", 0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.g;
        long j2 = jCurrentTimeMillis - j;
        if (j < 0 || j2 >= 86400000) {
            this.f = 1;
            c().b("vungle_signal_session_creation_time", jCurrentTimeMillis);
            this.g = jCurrentTimeMillis;
        } else {
            this.f++;
        }
        c().b("vungle_signal_session_count", this.f);
        c().b();
    }

    public static final PathProvider b(g81 g81Var) {
        return (PathProvider) g81Var.getValue();
    }

    public final void b(s3 s3Var) {
        s3Var.getClass();
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.t()) {
            return;
        }
        this.k.b(s3Var);
    }

    public final c b() {
        return this.h;
    }

    public static final com.vungle.ads.internal.executor.a a(g81 g81Var) {
        return (com.vungle.ads.internal.executor.a) g81Var.getValue();
    }

    public final synchronized m a(String str) {
        long jCurrentTimeMillis;
        Long l;
        try {
            str.getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
            l = this.i.containsKey(str) ? (Long) this.i.get(str) : null;
            this.i.put(str, Long.valueOf(jCurrentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
        return new m(l, jCurrentTimeMillis);
    }

    public final void a(s3 s3Var) {
        s3Var.getClass();
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.t()) {
            return;
        }
        this.k.a(s3Var);
    }

    public final String a() {
        this.h.e = (System.currentTimeMillis() + this.e) - this.d;
        try {
            StringBuilder sb = new StringBuilder("2:");
            v21 v21Var = this.b;
            c cVar = this.h;
            y61 y61VarB = s92.b(v21Var.a(), g12.k(c.class));
            y61VarB.getClass();
            sb.append(v21Var.b(y61VarB, cVar));
            return sb.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
