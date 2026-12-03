package com.vungle.ads.internal.model;

import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.fpd.FirstPartyData$$serializer;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class t1 {
    public static final s1 Companion = new s1();
    public h1 a;
    public x0 b;
    public a1 c;
    public FirstPartyData d;
    public k1 e;

    public /* synthetic */ t1(int i, h1 h1Var, x0 x0Var, a1 a1Var, FirstPartyData firstPartyData, k1 k1Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = h1Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = x0Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = a1Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = firstPartyData;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = k1Var;
        }
    }

    public static final void a(t1 t1Var, yx yxVar, ns1 ns1Var) {
        t1Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || t1Var.a != null) {
            yxVar.x(ns1Var, 0, f1.a, t1Var.a);
        }
        if (yxVar.e(ns1Var, 1) || t1Var.b != null) {
            yxVar.x(ns1Var, 1, v0.a, t1Var.b);
        }
        if (yxVar.e(ns1Var, 2) || t1Var.c != null) {
            yxVar.x(ns1Var, 2, y0.a, t1Var.c);
        }
        if (yxVar.e(ns1Var, 3) || t1Var.d != null) {
            yxVar.x(ns1Var, 3, FirstPartyData$$serializer.INSTANCE, t1Var.d);
        }
        if (!yxVar.e(ns1Var, 4) && t1Var.e == null) {
            return;
        }
        yxVar.x(ns1Var, 4, i1.a, t1Var.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return vz0.a(this.a, t1Var.a) && vz0.a(this.b, t1Var.b) && vz0.a(this.c, t1Var.c) && vz0.a(this.d, t1Var.d) && vz0.a(this.e, t1Var.e);
    }

    public final int hashCode() {
        h1 h1Var = this.a;
        int iHashCode = (h1Var == null ? 0 : h1Var.hashCode()) * 31;
        x0 x0Var = this.b;
        int iHashCode2 = (iHashCode + (x0Var == null ? 0 : x0Var.a.hashCode())) * 31;
        a1 a1Var = this.c;
        int iHashCode3 = (iHashCode2 + (a1Var == null ? 0 : a1Var.hashCode())) * 31;
        FirstPartyData firstPartyData = this.d;
        int iHashCode4 = (iHashCode3 + (firstPartyData == null ? 0 : firstPartyData.hashCode())) * 31;
        k1 k1Var = this.e;
        return iHashCode4 + (k1Var != null ? k1Var.a.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("User(gdpr=");
        sbA.append(this.a);
        sbA.append(", ccpa=");
        sbA.append(this.b);
        sbA.append(", coppa=");
        sbA.append(this.c);
        sbA.append(", fpd=");
        sbA.append(this.d);
        sbA.append(", iab=");
        sbA.append(this.e);
        sbA.append(')');
        return sbA.toString();
    }

    public t1(h1 h1Var, x0 x0Var, a1 a1Var, FirstPartyData firstPartyData, k1 k1Var) {
        this.a = h1Var;
        this.b = x0Var;
        this.c = a1Var;
        this.d = firstPartyData;
        this.e = k1Var;
    }
}
