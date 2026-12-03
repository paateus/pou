package com.vungle.ads.internal.model;

import defpackage.ms1;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class j3 {
    public static final i3 Companion = new i3();
    public final String a;
    public final boolean b;
    public final String c;

    public /* synthetic */ j3(int i, String str, boolean z, String str2) {
        if (1 != (i & 1)) {
            ms1.a(i, 1, h3.a.getDescriptor());
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
    }

    public static final void a(j3 j3Var, yx yxVar, ns1 ns1Var) {
        j3Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        yxVar.v(ns1Var, 0, j3Var.a);
        if (yxVar.e(ns1Var, 1) || j3Var.b) {
            yxVar.n(ns1Var, 1, j3Var.b);
        }
        if (!yxVar.e(ns1Var, 2) && j3Var.c == null) {
            return;
        }
        yxVar.x(ns1Var, 2, nr2.a, j3Var.c);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final boolean d() {
        return vz0.a(this.c, "appopen");
    }

    public final boolean e() {
        return vz0.a(this.c, "banner");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j3)) {
            return false;
        }
        j3 j3Var = (j3) obj;
        return vz0.a(this.a, j3Var.a) && this.b == j3Var.b && vz0.a(this.c, j3Var.c);
    }

    public final boolean f() {
        return vz0.a(this.c, "in_line");
    }

    public final boolean g() {
        return vz0.a(this.c, "interstitial");
    }

    public final boolean h() {
        return vz0.a(this.c, "mrec");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        String str = this.c;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final boolean i() {
        return vz0.a(this.c, "native");
    }

    public final boolean j() {
        return vz0.a(this.c, "rewarded");
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Placement(referenceId=");
        sbA.append(this.a);
        sbA.append(", headerBidding=");
        sbA.append(this.b);
        sbA.append(", type=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }

    public j3(String str, String str2, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    public /* synthetic */ j3(String str) {
        this(str, null, false);
    }

    public final boolean a() {
        return this.b;
    }
}
