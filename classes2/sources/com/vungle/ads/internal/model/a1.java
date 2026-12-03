package com.vungle.ads.internal.model;

import defpackage.an;
import defpackage.ms1;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a1 {
    public static final z0 Companion = new z0();
    public final Boolean a;

    public /* synthetic */ a1(int i, Boolean bool) {
        if (1 != (i & 1)) {
            ms1.a(i, 1, y0.a.getDescriptor());
        }
        this.a = bool;
    }

    public static final void a(a1 a1Var, yx yxVar, ns1 ns1Var) {
        a1Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        yxVar.x(ns1Var, 0, an.a, a1Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a1) && vz0.a(this.a, ((a1) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("COPPA(isCoppa=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }

    public a1(Boolean bool) {
        this.a = bool;
    }
}
