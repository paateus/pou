package com.fyber.inneractive.sdk.flow.promo.store;

import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.promo.store.loader.c;
import com.fyber.inneractive.sdk.flow.promo.store.loader.h;
import com.fyber.inneractive.sdk.model.vast.v;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.response.e;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.o;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b extends com.fyber.inneractive.sdk.flow.promo.a implements c {
    public static final String m = IAlog.a(b.class);
    public final h i;
    public int j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;

    public b(v vVar, e eVar, InneractiveAdRequest inneractiveAdRequest) {
        super(inneractiveAdRequest, eVar);
        this.j = 0;
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.i = new h(vVar, this);
        this.c = vVar.c;
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.a
    public final void a(boolean z) throws JSONException {
        super.a(z);
        if (z && this.l.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            Integer numValueOf = Integer.valueOf(this.j);
            try {
                jSONObject.put("screenshots", numValueOf);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", "screenshots", numValueOf);
            }
            u uVar = u.VAST_EVENT_SP_IMPRESSION;
            InneractiveAdRequest inneractiveAdRequest = this.a;
            e eVar = this.b;
            String str = this.c;
            w wVar = new w(uVar, inneractiveAdRequest, eVar);
            try {
                jSONObject.put("templateURL", str);
            } catch (Exception unused2) {
                IAlog.f("Got exception adding param to json object: %s, %s", "templateURL", str);
            }
            wVar.f.put(jSONObject);
            wVar.a((String) null);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.a
    public final com.fyber.inneractive.sdk.flow.promo.observer.c d() {
        return new com.fyber.inneractive.sdk.flow.promo.observer.c(f(), this.g, com.fyber.inneractive.sdk.flow.promo.observer.b.STORE, 1);
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.a
    public final void e() {
        this.k.compareAndSet(false, true);
        this.i.a();
        super.e();
        this.f = null;
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.a
    public final void g() {
        com.fyber.inneractive.sdk.flow.promo.controller.a aVar = this.h;
        if (aVar != null) {
            com.fyber.inneractive.sdk.flow.promo.store.controller.b bVar = (com.fyber.inneractive.sdk.flow.promo.store.controller.b) aVar;
            com.fyber.inneractive.sdk.flow.promo.store.ui.c cVar = bVar.d;
            if (cVar != null) {
                if (cVar.b != null && cVar.a != null) {
                    cVar.d.setAnimationListener(cVar.i);
                    cVar.a.setAnimation(cVar.d);
                    cVar.a.setVisibility(8);
                }
                View view = cVar.a;
                if (view != null) {
                    view.setAnimation(null);
                    com.fyber.inneractive.sdk.util.v.a(cVar.a);
                }
                ViewGroup viewGroup = cVar.b;
                if (viewGroup != null) {
                    viewGroup.removeAllViewsInLayout();
                    com.fyber.inneractive.sdk.util.v.a(cVar.b);
                }
                cVar.a = null;
                cVar.b = null;
                com.fyber.inneractive.sdk.flow.promo.store.ui.b bVar2 = cVar.e;
                if (bVar2 != null) {
                    try {
                        o.a.unregisterReceiver(bVar2);
                    } catch (Exception unused) {
                    }
                    cVar.e.a.clear();
                    cVar.e = null;
                }
                cVar.f = null;
                bVar.d = null;
            }
            com.fyber.inneractive.sdk.flow.promo.store.controller.c cVar2 = bVar.c;
            if (cVar2 != null) {
                cVar2.d();
                bVar.c = null;
            }
            bVar.i = null;
            bVar.e = null;
            bVar.f = null;
            bVar.h = null;
            this.h = null;
        }
    }
}
