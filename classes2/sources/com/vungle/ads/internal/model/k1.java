package com.vungle.ads.internal.model;

import defpackage.ms1;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class k1 {
    public static final j1 Companion = new j1();
    public final String a;

    public /* synthetic */ k1(int i, String str) {
        if (1 != (i & 1)) {
            ms1.a(i, 1, i1.a.getDescriptor());
        }
        this.a = str;
    }

    public static final void a(k1 k1Var, yx yxVar, ns1 ns1Var) {
        k1Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        yxVar.v(ns1Var, 0, k1Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k1) && vz0.a(this.a, ((k1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("IAB(tcf=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }

    public k1(String str) {
        str.getClass();
        this.a = str;
    }
}
