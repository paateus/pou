package com.vungle.ads.internal.model;

import defpackage.ms1;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class d1 {
    public static final c1 Companion = new c1();
    public final double a;
    public final int b;
    public final boolean c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public /* synthetic */ d1(int i, double d, int i2, boolean z, String str, String str2, String str3, String str4) {
        if (63 != (i & 63)) {
            ms1.a(i, 63, b1.a.getDescriptor());
        }
        this.a = d;
        this.b = i2;
        this.c = z;
        this.d = str;
        this.e = str2;
        this.f = str3;
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
    }

    public static final void a(d1 d1Var, yx yxVar, ns1 ns1Var) {
        d1Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        yxVar.q(ns1Var, 0, d1Var.a);
        yxVar.i(ns1Var, 1, d1Var.b);
        yxVar.n(ns1Var, 2, d1Var.c);
        yxVar.v(ns1Var, 3, d1Var.d);
        yxVar.v(ns1Var, 4, d1Var.e);
        yxVar.v(ns1Var, 5, d1Var.f);
        if (!yxVar.e(ns1Var, 6) && d1Var.g == null) {
            return;
        }
        yxVar.x(ns1Var, 6, nr2.a, d1Var.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return vz0.a(Double.valueOf(this.a), Double.valueOf(d1Var.a)) && this.b == d1Var.b && this.c == d1Var.c && vz0.a(this.d, d1Var.d) && vz0.a(this.e, d1Var.e) && vz0.a(this.f, d1Var.f) && vz0.a(this.g, d1Var.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.b) + (Double.hashCode(this.a) * 31)) * 31;
        boolean z = this.c;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iHashCode2 = (this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + i) * 31)) * 31)) * 31)) * 31;
        String str = this.g;
        return iHashCode2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CSBParam(bidfloor=");
        sbA.append(this.a);
        sbA.append(", phase=");
        sbA.append(this.b);
        sbA.append(", isVXWinner=");
        sbA.append(this.c);
        sbA.append(", parentAuctionId=");
        sbA.append(this.d);
        sbA.append(", creativeId=");
        sbA.append(this.e);
        sbA.append(", adUnitId=");
        sbA.append(this.f);
        sbA.append(", ext=");
        sbA.append(this.g);
        sbA.append(')');
        return sbA.toString();
    }

    public d1(double d, int i, boolean z, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = d;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }
}
