package com.vungle.ads.internal.model;

import defpackage.ms1;
import defpackage.ns1;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class u0 {
    public static final t0 Companion = new t0();
    public final int a;
    public final int b;

    public /* synthetic */ u0(int i, int i2, int i3) {
        if (3 != (i & 3)) {
            ms1.a(i, 3, s0.a.getDescriptor());
        }
        this.a = i2;
        this.b = i3;
    }

    public static final void a(u0 u0Var, yx yxVar, ns1 ns1Var) {
        u0Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        yxVar.i(ns1Var, 0, u0Var.a);
        yxVar.i(ns1Var, 1, u0Var.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.a == u0Var.a && this.b == u0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AdSizeParam(width=");
        sbA.append(this.a);
        sbA.append(", height=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }

    public u0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
