package com.fyber.inneractive.sdk.flow.promo;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.response.e;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class a implements com.fyber.inneractive.sdk.flow.promo.store.loader.b, com.fyber.inneractive.sdk.flow.promo.controller.listener.a {
    public final InneractiveAdRequest a;
    public final e b;
    public String c;
    public com.fyber.inneractive.sdk.flow.promo.store.loader.b f;
    public com.fyber.inneractive.sdk.flow.promo.controller.a h;
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public final AtomicReference e = new AtomicReference(new com.fyber.inneractive.sdk.flow.promo.store.a());
    public boolean g = false;

    public a(InneractiveAdRequest inneractiveAdRequest, e eVar) {
        this.b = eVar;
        this.a = inneractiveAdRequest;
    }

    public final void a(String str, String str2, String str3) {
        IAlog.b("PromoManager: reportStorePromoError: %s, msg: %s", str, str2);
        if (((com.fyber.inneractive.sdk.flow.promo.store.a) this.e.getAndSet(null)) != null) {
            InneractiveAdRequest inneractiveAdRequest = this.a;
            e eVar = this.b;
            HashMap map = new HashMap(1);
            if (!TextUtils.isEmpty(str2)) {
                map.put("error", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                map.put("failedURL", str3);
            }
            com.fyber.inneractive.sdk.network.events.a.a(t.ERROR_STORE_PROMO_FAILURE, str, (String) null, inneractiveAdRequest, eVar, map, (Boolean) null);
        }
    }

    public abstract com.fyber.inneractive.sdk.flow.promo.observer.c d();

    public void e() {
        g();
        this.d.clear();
    }

    public final boolean f() {
        com.fyber.inneractive.sdk.flow.promo.controller.a aVar = this.h;
        return aVar != null && aVar.e();
    }

    public abstract void g();

    public void a(boolean z) {
        if (z) {
            this.g = false;
        }
        com.fyber.inneractive.sdk.flow.promo.observer.c cVarD = d();
        IAlog.a("PromoManager: notifyObservers: %s isShown: %s isClicked: %s", cVarD.c, Boolean.valueOf(cVarD.a), Boolean.valueOf(cVarD.b));
        a(cVarD);
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.listener.a
    public final void a(com.fyber.inneractive.sdk.network.events.b bVar, String str, String str2) {
        a(bVar.name(), str, str2);
    }

    public final void a(com.fyber.inneractive.sdk.flow.promo.observer.c cVar) {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((com.fyber.inneractive.sdk.flow.promo.observer.a) it.next()).a(cVar);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.store.loader.b
    public final void a(h1 h1Var) {
        this.g = true;
        com.fyber.inneractive.sdk.flow.promo.store.loader.b bVar = this.f;
        if (bVar != null) {
            bVar.a(h1Var);
        }
        com.fyber.inneractive.sdk.flow.promo.observer.c cVarD = d();
        IAlog.a("PromoManager: notifyObservers: %s isShown: %s isClicked: %s", cVarD.c, Boolean.valueOf(cVarD.a), Boolean.valueOf(cVarD.b));
        a(cVarD);
    }
}
