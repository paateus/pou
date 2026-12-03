package com.fyber.inneractive.sdk.config;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.v1;
import com.fyber.inneractive.sdk.util.x1;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ e a;

    public c(e eVar) {
        this.a = eVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (this.a.f.hasMessages(123) || this.a.b.get()) {
            return;
        }
        this.a.f.sendEmptyMessageDelayed(123, 3000L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        com.fyber.inneractive.sdk.config.global.r rVar;
        com.fyber.inneractive.sdk.cache.session.g gVar;
        this.a.f.removeMessages(123);
        e eVar = this.a;
        if (eVar.b.compareAndSet(true, false)) {
            if (eVar.c) {
                IAlog.a("onActivityResumed: restartSession", new Object[0]);
                eVar.c = false;
                c1 c1Var = eVar.e;
                if (c1Var != null) {
                    com.fyber.inneractive.sdk.cache.session.e eVar2 = c1Var.a;
                    if (eVar2 != null) {
                        com.fyber.inneractive.sdk.cache.session.i iVar = eVar2.a;
                        for (com.fyber.inneractive.sdk.cache.session.enums.c cVar : com.fyber.inneractive.sdk.cache.session.enums.c.values()) {
                            if (cVar != com.fyber.inneractive.sdk.cache.session.enums.c.NONE && (gVar = (com.fyber.inneractive.sdk.cache.session.g) iVar.a.get(cVar)) != null && gVar.a != 0) {
                                eVar2.a(cVar, gVar);
                            }
                        }
                        com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar2, com.fyber.inneractive.sdk.cache.session.enums.a.NEW_SESSION, com.fyber.inneractive.sdk.cache.session.enums.c.NONE));
                    }
                    eVar.e.d.put("SESSION_STAMP", Long.toString(SystemClock.elapsedRealtime()));
                    eVar.e.c.clear();
                }
            }
            x1 x1Var = eVar.d;
            if (x1Var != null) {
                x1Var.d = false;
                x1Var.f = 0L;
                v1 v1Var = x1Var.c;
                if (v1Var != null) {
                    v1Var.removeMessages(1932593528);
                }
            }
        }
        for (com.fyber.inneractive.sdk.util.a1 a1Var : this.a.a) {
            if (a1Var.c) {
                a1Var.c = false;
                e eVar3 = IAConfigManager.Q.x.b;
                if (eVar3 != null) {
                    eVar3.a.remove(a1Var);
                }
                String strA = com.fyber.inneractive.sdk.util.c0.a(System.currentTimeMillis(), a1Var.b, 0L);
                a1Var.b = 0L;
                com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.TIME_SPENT_IN_PLAY_STORE;
                com.fyber.inneractive.sdk.flow.z zVar = a1Var.a;
                InneractiveAdRequest inneractiveAdRequest = zVar == null ? null : zVar.a;
                com.fyber.inneractive.sdk.response.e eVar4 = zVar == null ? null : zVar.b;
                JSONArray jSONArrayB = (zVar == null || (rVar = zVar.c) == null) ? null : rVar.b();
                com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar4);
                wVar.c = uVar;
                wVar.a = inneractiveAdRequest;
                wVar.d = jSONArrayB;
                wVar.a("appstore_time", strA);
                wVar.a((String) null);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
