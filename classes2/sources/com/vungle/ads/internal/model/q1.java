package com.vungle.ads.internal.model;

import defpackage.ej;
import defpackage.gb1;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class q1 {
    public static final p1 Companion = new p1();
    public final List a;
    public u0 b;
    public final Long c;
    public final String d;
    public final String e;
    public final String f;
    public final d1 g;

    public /* synthetic */ q1(int i, List list, u0 u0Var, Long l, String str, String str2, String str3, d1 d1Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = u0Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = d1Var;
        }
    }

    public static final void a(q1 q1Var, yx yxVar, ns1 ns1Var) {
        q1Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || q1Var.a != null) {
            yxVar.x(ns1Var, 0, new ej(nr2.a), q1Var.a);
        }
        if (yxVar.e(ns1Var, 1) || q1Var.b != null) {
            yxVar.x(ns1Var, 1, s0.a, q1Var.b);
        }
        if (yxVar.e(ns1Var, 2) || q1Var.c != null) {
            yxVar.x(ns1Var, 2, gb1.a, q1Var.c);
        }
        if (yxVar.e(ns1Var, 3) || q1Var.d != null) {
            yxVar.x(ns1Var, 3, nr2.a, q1Var.d);
        }
        if (yxVar.e(ns1Var, 4) || q1Var.e != null) {
            yxVar.x(ns1Var, 4, nr2.a, q1Var.e);
        }
        if (yxVar.e(ns1Var, 5) || q1Var.f != null) {
            yxVar.x(ns1Var, 5, nr2.a, q1Var.f);
        }
        if (!yxVar.e(ns1Var, 6) && q1Var.g == null) {
            return;
        }
        yxVar.x(ns1Var, 6, b1.a, q1Var.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return vz0.a(this.a, q1Var.a) && vz0.a(this.b, q1Var.b) && vz0.a(this.c, q1Var.c) && vz0.a(this.d, q1Var.d) && vz0.a(this.e, q1Var.e) && vz0.a(this.f, q1Var.f) && vz0.a(this.g, q1Var.g);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        u0 u0Var = this.b;
        int iHashCode2 = (iHashCode + (u0Var == null ? 0 : u0Var.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        d1 d1Var = this.g;
        return iHashCode6 + (d1Var != null ? d1Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("RequestParam(placements=");
        sbA.append(this.a);
        sbA.append(", adSize=");
        sbA.append(this.b);
        sbA.append(", adStartTime=");
        sbA.append(this.c);
        sbA.append(", advAppId=");
        sbA.append(this.d);
        sbA.append(", placementReferenceId=");
        sbA.append(this.e);
        sbA.append(", user=");
        sbA.append(this.f);
        sbA.append(", csb=");
        sbA.append(this.g);
        sbA.append(')');
        return sbA.toString();
    }

    public q1(List list, u0 u0Var, Long l, String str, String str2, String str3, d1 d1Var) {
        this.a = list;
        this.b = u0Var;
        this.c = l;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = d1Var;
    }

    public /* synthetic */ q1(List list, Long l, String str, String str2, String str3, d1 d1Var, int i) {
        this((i & 1) != 0 ? null : list, (u0) null, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : d1Var);
    }

    public final List a() {
        return this.a;
    }

    public final void a(u0 u0Var) {
        this.b = u0Var;
    }
}
