package com.fyber.inneractive.sdk.ignite;

import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g implements x {
    public final /* synthetic */ j a;

    public g(j jVar) {
        this.a = jVar;
    }

    @Override // com.fyber.inneractive.sdk.ignite.x
    public final void a(String str, int i, double d) {
        if (i == 1) {
            for (s sVar : this.a.h.values()) {
                if (sVar.b.equals(str)) {
                    ConcurrentHashMap concurrentHashMap = this.a.h;
                    String str2 = sVar.a;
                    concurrentHashMap.put(str2, new s(str2, sVar.b, true));
                }
            }
        }
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            x xVar = (x) it.next();
            if (xVar != null) {
                xVar.a(str, i, d);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.ignite.x
    public final void b(String str) {
        IAlog.a("%sonInstallSuccess", "IgniteAdapter: ");
        this.a.d(str);
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            x xVar = (x) it.next();
            if (xVar != null) {
                xVar.b(str);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.ignite.x
    public final void c(String str) {
        IAlog.a("%sonCancelError: %s, %s", "IgniteAdapter: ", null, str);
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            x xVar = (x) it.next();
            if (xVar != null) {
                xVar.c(str);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.ignite.x
    public final void a(String str, String str2) {
        IAlog.a("%sonInstallScheduled", "IgniteAdapter: ");
        if (str != null && str2 != null) {
            this.a.h.put(str2, new s(str2, str, false));
        }
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            x xVar = (x) it.next();
            if (xVar != null) {
                xVar.a(str, str2);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.ignite.x
    public final void a(String str) {
        IAlog.a("%sonInstallStart", "IgniteAdapter: ");
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            x xVar = (x) it.next();
            if (xVar != null) {
                xVar.a(str);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.ignite.x
    public final void a(String str, String str2, String str3) {
        IAlog.a("%sonInstallError: %s, %s", "IgniteAdapter: ", str3, str2);
        this.a.d(str);
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            x xVar = (x) it.next();
            if (xVar != null) {
                xVar.a(str, str2, str3);
            }
        }
    }
}
