package com.fyber.inneractive.sdk.flow.nativead;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.network.u0;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h implements c, s {
    public CountDownLatch a;
    public final e b;
    public final List d;
    public ArrayList c = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public b g = b.UNINITIALIZED;

    public h(ArrayList arrayList, e eVar) {
        this.d = arrayList;
        this.b = eVar;
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.s
    public final void a(g gVar, Exception exc, com.fyber.inneractive.sdk.response.nativead.f fVar) throws NumberFormatException, IOException {
        if (gVar != null) {
            this.f.add(gVar);
        } else {
            this.e.add(fVar);
        }
        CountDownLatch countDownLatch = this.a;
        if (countDownLatch == null) {
            return;
        }
        countDownLatch.countDown();
        if (this.a.getCount() == 0) {
            this.g = b.LOADED;
            c();
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.c
    public final void b() throws NumberFormatException, IOException {
        com.fyber.inneractive.sdk.response.nativead.c cVar;
        String str;
        if (this.d.isEmpty()) {
            this.g = b.FAILED;
            c();
            return;
        }
        Iterator it = this.d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.fyber.inneractive.sdk.response.nativead.f fVar = (com.fyber.inneractive.sdk.response.nativead.f) it.next();
            if (fVar == null || (cVar = fVar.d) == null || (str = cVar.a) == null || str.trim().isEmpty()) {
                IAlog.f("%sImage asset not downloadable. imageAssetId: %s, imageObject: %s", IAlog.a(this), Integer.valueOf(fVar.a), fVar.d);
                this.e.add(fVar);
            } else {
                ArrayList arrayList = this.c;
                if (arrayList != null) {
                    arrayList.add(new u0(new t(fVar, this), IAConfigManager.Q.v.a, new com.fyber.inneractive.sdk.cache.e(fVar.d.a)));
                }
            }
        }
        ArrayList arrayList2 = this.c;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            this.g = b.FAILED;
            c();
            return;
        }
        this.g = b.LOADING;
        this.a = new CountDownLatch(this.c.size());
        ArrayList arrayList3 = this.c;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            IAConfigManager.Q.s.a((u0) obj);
        }
    }

    public final void c() throws NumberFormatException, IOException {
        e eVar = this.b;
        if (eVar != null) {
            ArrayList arrayList = this.f;
            ArrayList arrayList2 = this.e;
            if (!arrayList.isEmpty()) {
                eVar.a.d.addAll(arrayList);
            }
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    com.fyber.inneractive.sdk.response.nativead.f fVar = (com.fyber.inneractive.sdk.response.nativead.f) obj;
                    IAlog.f("%sFailed to load image asset. id: %s, imageObj: %s", f.m, Integer.valueOf(fVar.a), fVar.d);
                }
            }
            eVar.a.a();
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.c
    public final void destroy() {
        ArrayList arrayList = this.c;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((u0) obj).a = true;
            }
            this.c.clear();
        }
        this.c = null;
        this.g = b.DESTROYED;
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.c
    public final boolean a() {
        return this.g == b.LOADING;
    }
}
