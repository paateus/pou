package com.vungle.ads.internal.network;

import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class p {
    public final String a;
    public g b;
    public Map c;
    public String d;
    public Boolean e;
    public int f;
    public boolean g;
    public int h;
    public String i;
    public com.vungle.ads.internal.util.s j;

    public p(String str) {
        str.getClass();
        this.a = str;
        this.b = g.GET;
        this.f = 3;
        this.g = true;
        this.h = 5;
    }

    public final q a() {
        return new q(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }

    public final void b() {
        this.b = g.GET;
    }

    public final void c() {
        this.b = g.POST;
    }

    public final p d() {
        this.e = Boolean.TRUE;
        return this;
    }

    public final p b(String str) {
        this.i = str;
        return this;
    }

    public final p a(Map map) {
        this.c = map;
        return this;
    }

    public final p a(String str) {
        this.d = str;
        return this;
    }

    public final p a(boolean z) {
        this.g = z;
        return this;
    }

    public final p a(com.vungle.ads.internal.util.s sVar) {
        this.j = sVar;
        return this;
    }

    public final p a(g gVar) {
        gVar.getClass();
        this.b = gVar;
        return this;
    }
}
