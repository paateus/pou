package com.fyber.inneractive.sdk.flow.promo.store.model;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a implements Comparable {
    public final b a;
    public final String b;
    public final int c;

    public a(String str, b bVar) {
        this.b = str;
        this.a = bVar;
        this.c = -1;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.c - ((a) obj).c;
    }

    public a(String str, b bVar, int i) {
        this.b = str;
        this.a = bVar;
        this.c = i;
    }
}
