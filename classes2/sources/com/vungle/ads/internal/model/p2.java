package com.vungle.ads.internal.model;

import defpackage.ns1;
import defpackage.rz0;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class p2 {
    public static final n2 Companion = new n2();
    public final Integer a;

    public /* synthetic */ p2(int i, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
    }

    public static final void a(p2 p2Var, yx yxVar, ns1 ns1Var) {
        p2Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (!yxVar.e(ns1Var, 0) && p2Var.a == null) {
            return;
        }
        yxVar.x(ns1Var, 0, rz0.a, p2Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p2) && vz0.a(this.a, ((p2) obj).a);
    }

    public final int hashCode() {
        Integer num = this.a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("IABSettings(tcfStatus=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }
}
