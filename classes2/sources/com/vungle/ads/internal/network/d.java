package com.vungle.ads.internal.network;

import defpackage.ms1;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.o91;
import defpackage.vz0;
import defpackage.yx;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class d {
    public static final c Companion = new c();
    public final g a;
    public final Map b;
    public final String c;
    public int d;
    public int e;
    public String f;

    public /* synthetic */ d(int i, g gVar, Map map, String str, int i2, int i3, String str2) {
        if (16 != (i & 16)) {
            ms1.a(i, 16, b.a.getDescriptor());
        }
        this.a = (i & 1) == 0 ? g.GET : gVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = map;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i2;
        }
        this.e = i3;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
    }

    public static final void a(d dVar, yx yxVar, ns1 ns1Var) {
        dVar.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || dVar.a != g.GET) {
            yxVar.B(ns1Var, 0, e.a, dVar.a);
        }
        if (yxVar.e(ns1Var, 1) || dVar.b != null) {
            nr2 nr2Var = nr2.a;
            yxVar.x(ns1Var, 1, new o91(nr2Var, nr2Var), dVar.b);
        }
        if (yxVar.e(ns1Var, 2) || dVar.c != null) {
            yxVar.x(ns1Var, 2, nr2.a, dVar.c);
        }
        if (yxVar.e(ns1Var, 3) || dVar.d != 0) {
            yxVar.i(ns1Var, 3, dVar.d);
        }
        yxVar.i(ns1Var, 4, dVar.e);
        if (!yxVar.e(ns1Var, 5) && dVar.f == null) {
            return;
        }
        yxVar.x(ns1Var, 5, nr2.a, dVar.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && vz0.a(this.b, dVar.b) && vz0.a(this.c, dVar.c) && this.d == dVar.d && this.e == dVar.e && vz0.a(this.f, dVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (Integer.hashCode(this.e) + ((Integer.hashCode(this.d) + ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31;
        String str2 = this.f;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("FailedTpat(method=");
        sbA.append(this.a);
        sbA.append(", headers=");
        sbA.append(this.b);
        sbA.append(", body=");
        sbA.append(this.c);
        sbA.append(", retryAttempt=");
        sbA.append(this.d);
        sbA.append(", retryCount=");
        sbA.append(this.e);
        sbA.append(", tpatKey=");
        sbA.append(this.f);
        sbA.append(')');
        return sbA.toString();
    }

    public d(g gVar, Map map, String str, int i, int i2, String str2) {
        gVar.getClass();
        this.a = gVar;
        this.b = map;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = str2;
    }

    public static d a(d dVar, int i) {
        g gVar = dVar.a;
        Map map = dVar.b;
        String str = dVar.c;
        int i2 = dVar.e;
        String str2 = dVar.f;
        gVar.getClass();
        return new d(gVar, map, str, i, i2, str2);
    }

    public final int a() {
        return this.d;
    }
}
