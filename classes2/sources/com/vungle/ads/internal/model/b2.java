package com.vungle.ads.internal.model;

import defpackage.gb1;
import defpackage.ns1;
import defpackage.rz0;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b2 {
    public static final a2 Companion = new a2();
    public final Long a;
    public final Integer b;

    public /* synthetic */ b2(int i, Long l, Integer num) {
        this.a = (i & 1) == 0 ? 1000L : l;
        if ((i & 2) == 0) {
            this.b = 3;
        } else {
            this.b = num;
        }
    }

    public static final void a(b2 b2Var, yx yxVar, ns1 ns1Var) {
        Integer num;
        Long l;
        b2Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || (l = b2Var.a) == null || l.longValue() != 1000) {
            yxVar.x(ns1Var, 0, gb1.a, b2Var.a);
        }
        if (yxVar.e(ns1Var, 1) || (num = b2Var.b) == null || num.intValue() != 3) {
            yxVar.x(ns1Var, 1, rz0.a, b2Var.b);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return vz0.a(this.a, b2Var.a) && vz0.a(this.b, b2Var.b);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CleverCache(diskSize=");
        sbA.append(this.a);
        sbA.append(", diskPercentage=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
