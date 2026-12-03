package com.vungle.ads.internal.model;

import defpackage.gb1;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class n1 {
    public static final m1 Companion = new m1();
    public final String a;
    public String b;
    public final Long c;

    public /* synthetic */ n1(int i, String str, String str2, Long l) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l;
        }
    }

    public static final void a(n1 n1Var, yx yxVar, ns1 ns1Var) {
        n1Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || n1Var.a != null) {
            yxVar.x(ns1Var, 0, nr2.a, n1Var.a);
        }
        if (yxVar.e(ns1Var, 1) || n1Var.b != null) {
            yxVar.x(ns1Var, 1, nr2.a, n1Var.b);
        }
        if (!yxVar.e(ns1Var, 2) && n1Var.c == null) {
            return;
        }
        yxVar.x(ns1Var, 2, gb1.a, n1Var.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return vz0.a(this.a, n1Var.a) && vz0.a(this.b, n1Var.b) && vz0.a(this.c, n1Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.c;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("RequestExt(configExtension=");
        sbA.append(this.a);
        sbA.append(", signals=");
        sbA.append(this.b);
        sbA.append(", configLastValidatedTimestamp=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }

    public n1(String str, String str2, Long l) {
        this.a = str;
        this.b = str2;
        this.c = l;
    }
}
