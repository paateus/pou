package com.vungle.ads.internal.model;

import defpackage.ms1;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class p3 {
    public static final o3 Companion = new o3();
    public final c3 a;
    public final t1 b;
    public final n1 c;
    public final m3 d;
    public final int e;

    public /* synthetic */ p3(int i, c3 c3Var, t1 t1Var, n1 n1Var, m3 m3Var, int i2) {
        if (17 != (i & 17)) {
            ms1.a(i, 17, n3.a.getDescriptor());
        }
        this.a = c3Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = t1Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = n1Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = m3Var;
        }
        this.e = i2;
    }

    public static final void a(p3 p3Var, yx yxVar, ns1 ns1Var) {
        p3Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        yxVar.B(ns1Var, 0, x2.a, p3Var.a);
        if (yxVar.e(ns1Var, 1) || p3Var.b != null) {
            yxVar.x(ns1Var, 1, r1.a, p3Var.b);
        }
        if (yxVar.e(ns1Var, 2) || p3Var.c != null) {
            yxVar.x(ns1Var, 2, l1.a, p3Var.c);
        }
        if (yxVar.e(ns1Var, 3) || p3Var.d != null) {
            yxVar.x(ns1Var, 3, k3.a, p3Var.d);
        }
        yxVar.i(ns1Var, 4, p3Var.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        return vz0.a(this.a, p3Var.a) && vz0.a(this.b, p3Var.b) && vz0.a(this.c, p3Var.c) && vz0.a(this.d, p3Var.d) && this.e == p3Var.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        t1 t1Var = this.b;
        int iHashCode2 = (iHashCode + (t1Var == null ? 0 : t1Var.hashCode())) * 31;
        n1 n1Var = this.c;
        int iHashCode3 = (iHashCode2 + (n1Var == null ? 0 : n1Var.hashCode())) * 31;
        m3 m3Var = this.d;
        return Integer.hashCode(this.e) + ((iHashCode3 + (m3Var != null ? m3Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("RtbToken(device=");
        sbA.append(this.a);
        sbA.append(", user=");
        sbA.append(this.b);
        sbA.append(", ext=");
        sbA.append(this.c);
        sbA.append(", request=");
        sbA.append(this.d);
        sbA.append(", ordinalView=");
        sbA.append(this.e);
        sbA.append(')');
        return sbA.toString();
    }

    public p3(c3 c3Var, t1 t1Var, n1 n1Var, m3 m3Var, int i) {
        c3Var.getClass();
        this.a = c3Var;
        this.b = t1Var;
        this.c = n1Var;
        this.d = m3Var;
        this.e = i;
    }
}
