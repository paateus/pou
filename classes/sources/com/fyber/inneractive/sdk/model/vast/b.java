package com.fyber.inneractive.sdk.model.vast;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b implements com.fyber.inneractive.sdk.response.i {
    public String a;
    public String b;
    public final PriorityQueue d;
    public o f;
    public final PriorityQueue g;
    public final Comparator h;
    public com.fyber.inneractive.sdk.flow.endcard.k o;
    public v p;
    public final ArrayList e = new ArrayList();
    public int i = 0;
    public int j = 0;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public String n = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    public final HashMap c = new HashMap();

    public b(com.fyber.inneractive.sdk.flow.vast.g gVar, com.fyber.inneractive.sdk.flow.vast.d dVar) {
        this.d = new PriorityQueue(1, gVar);
        this.h = dVar;
        this.g = new PriorityQueue(1, dVar);
    }

    public final void a(x xVar, String str) {
        List arrayList = (List) this.c.get(xVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c.put(xVar, arrayList);
        }
        arrayList.add(str);
    }

    @Override // com.fyber.inneractive.sdk.response.i
    public final List a(x xVar) {
        HashMap map;
        if (xVar == null || (map = this.c) == null) {
            return null;
        }
        return (List) map.get(xVar);
    }
}
