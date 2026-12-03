package com.vungle.ads.internal.model;

import defpackage.nr2;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class s {
    public static final r Companion = new r();
    public final String a;
    public final i b;
    public final l c;

    public /* synthetic */ s(int i, String str, i iVar, l lVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = iVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = lVar;
        }
    }

    public static final void a(s sVar, yx yxVar, ns1 ns1Var) {
        sVar.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || sVar.a != null) {
            yxVar.x(ns1Var, 0, nr2.a, sVar.a);
        }
        if (yxVar.e(ns1Var, 1) || sVar.b != null) {
            yxVar.x(ns1Var, 1, g.a, sVar.b);
        }
        if (!yxVar.e(ns1Var, 2) && sVar.c == null) {
            return;
        }
        yxVar.x(ns1Var, 2, j.a, sVar.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return vz0.a(this.a, sVar.a) && vz0.a(this.b, sVar.b) && vz0.a(this.c, sVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        i iVar = this.b;
        int iHashCode2 = (iHashCode + (iVar == null ? 0 : iVar.hashCode())) * 31;
        l lVar = this.c;
        return iHashCode2 + (lVar != null ? lVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("PlacementAdUnit(placementReferenceId=");
        sbA.append(this.a);
        sbA.append(", adMarkup=");
        sbA.append(this.b);
        sbA.append(", csb=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }
}
