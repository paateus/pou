package com.vungle.ads.internal.model;

import defpackage.nr2;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class i2 {
    public static final h2 Companion = new h2();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public /* synthetic */ i2(int i, String str, String str2, String str3, String str4, String str5) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
    }

    public static final void a(i2 i2Var, yx yxVar, ns1 ns1Var) {
        i2Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || i2Var.a != null) {
            yxVar.x(ns1Var, 0, nr2.a, i2Var.a);
        }
        if (yxVar.e(ns1Var, 1) || i2Var.b != null) {
            yxVar.x(ns1Var, 1, nr2.a, i2Var.b);
        }
        if (yxVar.e(ns1Var, 2) || i2Var.c != null) {
            yxVar.x(ns1Var, 2, nr2.a, i2Var.c);
        }
        if (yxVar.e(ns1Var, 3) || i2Var.d != null) {
            yxVar.x(ns1Var, 3, nr2.a, i2Var.d);
        }
        if (!yxVar.e(ns1Var, 4) && i2Var.e == null) {
            return;
        }
        yxVar.x(ns1Var, 4, nr2.a, i2Var.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return vz0.a(this.a, i2Var.a) && vz0.a(this.b, i2Var.b) && vz0.a(this.c, i2Var.c) && vz0.a(this.d, i2Var.d) && vz0.a(this.e, i2Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Endpoints(adsEndpoint=");
        sbA.append(this.a);
        sbA.append(", riEndpoint=");
        sbA.append(this.b);
        sbA.append(", errorLogsEndpoint=");
        sbA.append(this.c);
        sbA.append(", metricsEndpoint=");
        sbA.append(this.d);
        sbA.append(", csbEndpoint=");
        sbA.append(this.e);
        sbA.append(')');
        return sbA.toString();
    }
}
