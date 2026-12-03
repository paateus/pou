package com.vungle.ads.internal.model;

import defpackage.nr2;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class g3 {
    public static final f3 Companion = new f3();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ g3(int i, String str, String str2, String str3) {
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
    }

    public static final void a(g3 g3Var, yx yxVar, ns1 ns1Var) {
        g3Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || g3Var.a != null) {
            yxVar.x(ns1Var, 0, nr2.a, g3Var.a);
        }
        if (yxVar.e(ns1Var, 1) || g3Var.b != null) {
            yxVar.x(ns1Var, 1, nr2.a, g3Var.b);
        }
        if (!yxVar.e(ns1Var, 2) && g3Var.c == null) {
            return;
        }
        yxVar.x(ns1Var, 2, nr2.a, g3Var.c);
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g3)) {
            return false;
        }
        g3 g3Var = (g3) obj;
        return vz0.a(this.a, g3Var.a) && vz0.a(this.b, g3Var.b) && vz0.a(this.c, g3Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("OmSdkData(params=");
        sbA.append(this.a);
        sbA.append(", vendorKey=");
        sbA.append(this.b);
        sbA.append(", vendorURL=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }

    public final String a() {
        return this.a;
    }
}
