package com.vungle.ads.internal.model;

import defpackage.an;
import defpackage.gb1;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class y1 {
    public static final x1 Companion = new x1();
    public final Boolean a;
    public final Long b;

    public /* synthetic */ y1(int i, Boolean bool, Long l) {
        this.a = (i & 1) == 0 ? Boolean.FALSE : bool;
        if ((i & 2) == 0) {
            this.b = Long.MAX_VALUE;
        } else {
            this.b = l;
        }
    }

    public static final void a(y1 y1Var, yx yxVar, ns1 ns1Var) {
        Long l;
        y1Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || !vz0.a(y1Var.a, Boolean.FALSE)) {
            yxVar.x(ns1Var, 0, an.a, y1Var.a);
        }
        if (yxVar.e(ns1Var, 1) || (l = y1Var.b) == null || l.longValue() != Long.MAX_VALUE) {
            yxVar.x(ns1Var, 1, gb1.a, y1Var.b);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return vz0.a(this.a, y1Var.a) && vz0.a(this.b, y1Var.b);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AutoRedirect(allowAutoRedirect=");
        sbA.append(this.a);
        sbA.append(", afterClickDuration=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
