package com.vungle.ads.internal.model;

import defpackage.gb1;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class f2 {
    public static final e2 Companion = new e2();
    public final Long a;

    public /* synthetic */ f2(int i, Long l) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
    }

    public static final void a(f2 f2Var, yx yxVar, ns1 ns1Var) {
        f2Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (!yxVar.e(ns1Var, 0) && f2Var.a == null) {
            return;
        }
        yxVar.x(ns1Var, 0, gb1.a, f2Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f2) && vz0.a(this.a, ((f2) obj).a);
    }

    public final int hashCode() {
        Long l = this.a;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("ConfigSettings(refreshTime=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }

    public final Long a() {
        return this.a;
    }
}
