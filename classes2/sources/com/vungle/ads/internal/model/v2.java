package com.vungle.ads.internal.model;

import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class v2 {
    public static final u2 Companion = new u2();
    public final l2 a;
    public final p2 b;

    public /* synthetic */ v2(int i, l2 l2Var, p2 p2Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l2Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = p2Var;
        }
    }

    public static final void a(v2 v2Var, yx yxVar, ns1 ns1Var) {
        v2Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || v2Var.a != null) {
            yxVar.x(ns1Var, 0, j2.a, v2Var.a);
        }
        if (!yxVar.e(ns1Var, 1) && v2Var.b == null) {
            return;
        }
        yxVar.x(ns1Var, 1, m2.a, v2Var.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v2)) {
            return false;
        }
        v2 v2Var = (v2) obj;
        return vz0.a(this.a, v2Var.a) && vz0.a(this.b, v2Var.b);
    }

    public final int hashCode() {
        l2 l2Var = this.a;
        int iHashCode = (l2Var == null ? 0 : l2Var.hashCode()) * 31;
        p2 p2Var = this.b;
        return iHashCode + (p2Var != null ? p2Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("UserPrivacy(gdpr=");
        sbA.append(this.a);
        sbA.append(", iab=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
