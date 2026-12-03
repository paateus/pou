package com.unity3d.coherence;

import android.content.Context;
import defpackage.bv;
import defpackage.gv;
import defpackage.sj;
import defpackage.yi1;
import defpackage.yx0;
import defpackage.zi1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a {
    public static volatile a e;
    public final sj a;
    public final yx0 b;
    public final gv c;
    public final long d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.unity3d.coherence.a$a, reason: collision with other inner class name */
    public class RunnableC0017a implements Runnable {
        public final /* synthetic */ long a;

        public RunnableC0017a(long j) {
            this.a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                CoherenceBridge.warmPlugins(this.a);
            } catch (Throwable unused) {
            }
        }
    }

    public a(Context context, int i) {
        long jInit = CoherenceBridge.init(new Coherence(context, context.getSharedPreferences("com.unity3d.coherence.prefs", 0)), context, "0.2.0", i);
        if (jInit == 0) {
            pz3.a("native initialization returned null (source=", i, ")");
            throw null;
        }
        this.d = jInit;
        this.b = new zi1(this);
        this.a = new b(this);
        this.c = new yi1(this);
        f(jInit);
    }

    public static a d() {
        a aVar = e;
        if (aVar != null) {
            return aVar;
        }
        t72.a("CoherenceLibrary not initialized \u2014 call CoherenceLibrary.init(CoherenceInitConfig) first");
        return null;
    }

    public static void e(bv bvVar) {
        if (bvVar == null) {
            kn.a("config must not be null");
            return;
        }
        if (e == null) {
            synchronized (a.class) {
                try {
                    if (e == null) {
                        e = new a(bvVar.a(), bvVar.b());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void f(long j) {
        try {
            Thread thread = new Thread(new RunnableC0017a(j), "udl-warm");
            thread.setDaemon(true);
            thread.start();
        } catch (Throwable unused) {
        }
    }

    public long a() {
        return this.d;
    }

    public sj b() {
        return this.a;
    }

    public gv c() {
        return this.c;
    }
}
