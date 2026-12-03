package com.vungle.ads.internal.model;

import defpackage.ms1;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class u1 {
    public static final e1 Companion = new e1();
    public final c3 a;
    public final m0 b;
    public final t1 c;
    public n1 d;
    public q1 e;

    public /* synthetic */ u1(int i, c3 c3Var, m0 m0Var, t1 t1Var, n1 n1Var, q1 q1Var) {
        if (1 != (i & 1)) {
            ms1.a(i, 1, r0.a.getDescriptor());
        }
        this.a = c3Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = m0Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = t1Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = n1Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = q1Var;
        }
    }

    public static final void a(u1 u1Var, yx yxVar, ns1 ns1Var) {
        u1Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        yxVar.B(ns1Var, 0, x2.a, u1Var.a);
        if (yxVar.e(ns1Var, 1) || u1Var.b != null) {
            yxVar.x(ns1Var, 1, k0.a, u1Var.b);
        }
        if (yxVar.e(ns1Var, 2) || u1Var.c != null) {
            yxVar.x(ns1Var, 2, r1.a, u1Var.c);
        }
        if (yxVar.e(ns1Var, 3) || u1Var.d != null) {
            yxVar.x(ns1Var, 3, l1.a, u1Var.d);
        }
        if (!yxVar.e(ns1Var, 4) && u1Var.e == null) {
            return;
        }
        yxVar.x(ns1Var, 4, o1.a, u1Var.e);
    }

    public final n1 b() {
        return this.d;
    }

    public final q1 c() {
        return this.e;
    }

    public final t1 d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return vz0.a(this.a, u1Var.a) && vz0.a(this.b, u1Var.b) && vz0.a(this.c, u1Var.c) && vz0.a(this.d, u1Var.d) && vz0.a(this.e, u1Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        m0 m0Var = this.b;
        int iHashCode2 = (iHashCode + (m0Var == null ? 0 : m0Var.hashCode())) * 31;
        t1 t1Var = this.c;
        int iHashCode3 = (iHashCode2 + (t1Var == null ? 0 : t1Var.hashCode())) * 31;
        n1 n1Var = this.d;
        int iHashCode4 = (iHashCode3 + (n1Var == null ? 0 : n1Var.hashCode())) * 31;
        q1 q1Var = this.e;
        return iHashCode4 + (q1Var != null ? q1Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CommonRequestBody(device=");
        sbA.append(this.a);
        sbA.append(", app=");
        sbA.append(this.b);
        sbA.append(", user=");
        sbA.append(this.c);
        sbA.append(", ext=");
        sbA.append(this.d);
        sbA.append(", request=");
        sbA.append(this.e);
        sbA.append(')');
        return sbA.toString();
    }

    public u1(c3 c3Var, m0 m0Var, t1 t1Var, n1 n1Var, q1 q1Var) {
        c3Var.getClass();
        this.a = c3Var;
        this.b = m0Var;
        this.c = t1Var;
        this.d = n1Var;
        this.e = q1Var;
    }

    public /* synthetic */ u1(c3 c3Var, m0 m0Var, t1 t1Var) {
        this(c3Var, m0Var, t1Var, null, null);
    }

    public final c3 a() {
        return this.a;
    }

    public final void a(n1 n1Var) {
        this.d = n1Var;
    }

    public final void a(q1 q1Var) {
        this.e = q1Var;
    }
}
