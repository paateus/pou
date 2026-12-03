package com.vungle.ads.internal.model;

import defpackage.an;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l2 {
    public static final k2 Companion = new k2();
    public final Boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public /* synthetic */ l2(int i, Boolean bool, String str, String str2, String str3, String str4, String str5) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
    }

    public static final void a(l2 l2Var, yx yxVar, ns1 ns1Var) {
        l2Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || l2Var.a != null) {
            yxVar.x(ns1Var, 0, an.a, l2Var.a);
        }
        if (yxVar.e(ns1Var, 1) || l2Var.b != null) {
            yxVar.x(ns1Var, 1, nr2.a, l2Var.b);
        }
        if (yxVar.e(ns1Var, 2) || l2Var.c != null) {
            yxVar.x(ns1Var, 2, nr2.a, l2Var.c);
        }
        if (yxVar.e(ns1Var, 3) || l2Var.d != null) {
            yxVar.x(ns1Var, 3, nr2.a, l2Var.d);
        }
        if (yxVar.e(ns1Var, 4) || l2Var.e != null) {
            yxVar.x(ns1Var, 4, nr2.a, l2Var.e);
        }
        if (!yxVar.e(ns1Var, 5) && l2Var.f == null) {
            return;
        }
        yxVar.x(ns1Var, 5, nr2.a, l2Var.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return vz0.a(this.a, l2Var.a) && vz0.a(this.b, l2Var.b) && vz0.a(this.c, l2Var.c) && vz0.a(this.d, l2Var.d) && vz0.a(this.e, l2Var.e) && vz0.a(this.f, l2Var.f);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("GDPRSettings(isCountryDataProtected=");
        sbA.append(this.a);
        sbA.append(", consentTitle=");
        sbA.append(this.b);
        sbA.append(", consentMessage=");
        sbA.append(this.c);
        sbA.append(", consentMessageVersion=");
        sbA.append(this.d);
        sbA.append(", buttonAccept=");
        sbA.append(this.e);
        sbA.append(", buttonDeny=");
        sbA.append(this.f);
        sbA.append(')');
        return sbA.toString();
    }
}
