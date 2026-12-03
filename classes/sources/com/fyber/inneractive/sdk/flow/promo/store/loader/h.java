package com.fyber.inneractive.sdk.flow.promo.store.loader;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.model.vast.v;
import com.fyber.inneractive.sdk.network.l0;
import com.fyber.inneractive.sdk.network.t0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h {
    public final v a;
    public CountDownLatch b;
    public final c c;
    public final com.fyber.inneractive.sdk.flow.promo.store.model.c d;
    public final int f;
    public final ArrayList e = new ArrayList();
    public int g = 0;
    public boolean h = false;
    public boolean i = false;

    public h(v vVar, c cVar) {
        this.a = vVar;
        this.f = vVar.f.size();
        this.c = cVar;
        this.d = new com.fyber.inneractive.sdk.flow.promo.store.model.c(vVar);
    }

    public final void a(com.fyber.inneractive.sdk.flow.promo.store.events.a aVar, boolean z, String str, String str2) {
        g gVar;
        this.b.countDown();
        if (this.i) {
            return;
        }
        if (z) {
            this.i = true;
            this.h = true;
            a();
            if (TextUtils.isEmpty(str)) {
                str = "Something went wrong during promo's resources download";
            }
            c cVar = this.c;
            if (cVar != null) {
                com.fyber.inneractive.sdk.flow.promo.store.b bVar = (com.fyber.inneractive.sdk.flow.promo.store.b) cVar;
                if (aVar == null) {
                    aVar = com.fyber.inneractive.sdk.flow.promo.store.events.a.DOWNLOAD_RESOURCE_ERROR;
                }
                bVar.a(aVar.name(), str, str2);
                return;
            }
            return;
        }
        if (this.b.getCount() != 0 || this.h) {
            return;
        }
        this.i = true;
        Collections.sort(this.d.a);
        this.e.clear();
        c cVar2 = this.c;
        if (cVar2 != null) {
            com.fyber.inneractive.sdk.flow.promo.store.model.c cVar3 = this.d;
            com.fyber.inneractive.sdk.flow.promo.store.b bVar2 = (com.fyber.inneractive.sdk.flow.promo.store.b) cVar2;
            IAlog.a("%s: onPromoLoadSucceed", com.fyber.inneractive.sdk.flow.promo.store.b.m);
            if (bVar2.k.get()) {
                return;
            }
            com.fyber.inneractive.sdk.flow.promo.store.controller.b bVar3 = new com.fyber.inneractive.sdk.flow.promo.store.controller.b(cVar3, bVar2, bVar2, bVar2, bVar2.b, bVar2.a);
            bVar2.h = bVar3;
            bVar2.j = cVar3.i;
            com.fyber.inneractive.sdk.flow.promo.store.controller.c cVar4 = bVar3.c;
            if (cVar4 == null || (gVar = cVar4.e) == null) {
                return;
            }
            r.a.execute(new f(gVar, new e(gVar)));
        }
    }

    public final void a() {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t0 t0Var = (t0) obj;
            l0 l0Var = IAConfigManager.Q.s;
            String str = t0Var.g;
            l0Var.getClass();
            t0Var.c();
        }
        this.e.clear();
    }
}
