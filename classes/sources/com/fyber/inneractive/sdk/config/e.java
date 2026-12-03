package com.fyber.inneractive.sdk.config;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.v1;
import com.fyber.inneractive.sdk.util.x1;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e implements u {
    public x1 d;
    public final c1 e;
    public final d g;
    public final Set a = Collections.newSetFromMap(new ConcurrentHashMap());
    public final AtomicBoolean b = new AtomicBoolean(false);
    public boolean c = false;
    public final Handler f = new Handler(Looper.getMainLooper(), new b(this));

    public e(c1 c1Var) {
        c cVar = new c(this);
        this.g = new d(this);
        this.e = c1Var;
        Application application = com.fyber.inneractive.sdk.util.o.a;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(cVar);
        }
    }

    public final void a() {
        v vVar = IAConfigManager.Q.u;
        if (!vVar.d) {
            vVar.c.add(this);
        }
        x1 x1Var = new x1(TimeUnit.MINUTES, r0.u.b.a("session_duration", 30, 1));
        this.d = x1Var;
        x1Var.e = this.g;
    }

    @Override // com.fyber.inneractive.sdk.config.u
    public final void onGlobalConfigChanged(v vVar, r rVar) {
        x1 x1Var = this.d;
        if (x1Var != null) {
            x1Var.d = false;
            x1Var.f = 0L;
            v1 v1Var = x1Var.c;
            if (v1Var != null) {
                v1Var.removeMessages(1932593528);
            }
            long jA = rVar.a("session_duration", 30, 1);
            long j = this.d.f;
            x1 x1Var2 = new x1(TimeUnit.MINUTES, jA);
            x1Var2.f = j;
            IAlog.a("Visible time counter init - time %d", Long.valueOf(jA));
            this.d = x1Var2;
            x1Var2.e = this.g;
        }
        vVar.c.remove(this);
    }
}
