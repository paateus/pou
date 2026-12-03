package com.vungle.ads.internal.model;

import defpackage.nr2;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class o {
    public static final n Companion = new n();
    public final String a;
    public final String b;

    public /* synthetic */ o(int i, String str, String str2) {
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
    }

    public static final void a(o oVar, yx yxVar, ns1 ns1Var) {
        oVar.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || oVar.a != null) {
            yxVar.x(ns1Var, 0, nr2.a, oVar.a);
        }
        if (!yxVar.e(ns1Var, 1) && oVar.b == null) {
            return;
        }
        yxVar.x(ns1Var, 1, nr2.a, oVar.b);
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return vz0.a(this.a, oVar.a) && vz0.a(this.b, oVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CacheableReplacement(url=");
        sbA.append(this.a);
        sbA.append(", extension=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }

    public final String a() {
        return this.b;
    }
}
