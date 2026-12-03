package com.vungle.ads.internal.task;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.vz0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class r implements g {
    public static final Handler g = new Handler(Looper.getMainLooper());
    public static final String h = r.class.getSimpleName();
    public final d a;
    public final Executor b;
    public final m c;
    public final CopyOnWriteArrayList d;
    public final q e;
    public long f;

    public r(d dVar, com.vungle.ads.internal.executor.j jVar, h hVar) {
        dVar.getClass();
        jVar.getClass();
        this.a = dVar;
        this.b = jVar;
        this.c = hVar;
        this.f = Long.MAX_VALUE;
        this.d = new CopyOnWriteArrayList();
        this.e = new q(new WeakReference(this));
    }

    public final synchronized void a(e eVar) {
        try {
            eVar.getClass();
            e eVarA = eVar.a();
            if (eVarA != null) {
                String strD = eVarA.d();
                long jB = eVarA.b();
                eVarA.g();
                if (eVarA.f()) {
                    Iterator it = this.d.iterator();
                    while (it.hasNext()) {
                        p pVar = (p) it.next();
                        e eVarA2 = pVar.a();
                        if (vz0.a(eVarA2 != null ? eVarA2.d() : null, strD)) {
                            boolean z = u.a;
                            String str = h;
                            str.getClass();
                            t.a(str, "replacing pending job with new " + strD);
                            this.d.remove(pVar);
                        }
                    }
                }
                this.d.add(new p(SystemClock.uptimeMillis() + jB, eVarA));
                a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a() {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            Iterator it = this.d.iterator();
            long jMin = Long.MAX_VALUE;
            while (it.hasNext()) {
                p pVar = (p) it.next();
                long j = pVar.a;
                if (jUptimeMillis >= j) {
                    this.d.remove(pVar);
                    e eVar = pVar.b;
                    if (eVar != null) {
                        this.b.execute(new f(eVar, this.a, this, this.c));
                    }
                } else {
                    jMin = Math.min(jMin, j);
                }
            }
            if (jMin != Long.MAX_VALUE && jMin != this.f) {
                Handler handler = g;
                handler.removeCallbacks(this.e);
                handler.postAtTime(this.e, h, jMin);
            }
            this.f = jMin;
        } catch (Throwable th) {
            throw th;
        }
    }
}
