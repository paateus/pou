package com.vungle.ads.internal.model;

import defpackage.an;
import defpackage.ns1;
import defpackage.rz0;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class s2 {
    public static final r2 Companion = new r2();
    public final Integer a;
    public final Boolean b;

    public /* synthetic */ s2(int i, Integer num, Boolean bool) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
    }

    public static final void a(s2 s2Var, yx yxVar, ns1 ns1Var) {
        s2Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || s2Var.a != null) {
            yxVar.x(ns1Var, 0, rz0.a, s2Var.a);
        }
        if (!yxVar.e(ns1Var, 1) && s2Var.b == null) {
            return;
        }
        yxVar.x(ns1Var, 1, an.a, s2Var.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        return vz0.a(this.a, s2Var.a) && vz0.a(this.b, s2Var.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("LogMetricsSettings(errorLogLevel=");
        sbA.append(this.a);
        sbA.append(", metricsEnabled=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
