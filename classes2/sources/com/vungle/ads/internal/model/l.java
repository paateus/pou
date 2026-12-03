package com.vungle.ads.internal.model;

import defpackage.ej;
import defpackage.h80;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l {
    public static final k Companion = new k();
    public final Double a;
    public final List b;
    public final List c;

    public /* synthetic */ l(int i, Double d, List list, List list2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list2;
        }
    }

    public static final void a(l lVar, yx yxVar, ns1 ns1Var) {
        lVar.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || lVar.a != null) {
            yxVar.x(ns1Var, 0, h80.a, lVar.a);
        }
        if (yxVar.e(ns1Var, 1) || lVar.b != null) {
            yxVar.x(ns1Var, 1, new ej(nr2.a), lVar.b);
        }
        if (!yxVar.e(ns1Var, 2) && lVar.c == null) {
            return;
        }
        yxVar.x(ns1Var, 2, new ej(nr2.a), lVar.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return vz0.a(this.a, lVar.a) && vz0.a(this.b, lVar.b) && vz0.a(this.c, lVar.c);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.c;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CSBResponse(price=");
        sbA.append(this.a);
        sbA.append(", nurls=");
        sbA.append(this.b);
        sbA.append(", lurls=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }
}
