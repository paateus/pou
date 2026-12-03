package com.vungle.ads.internal.model;

import defpackage.an;
import defpackage.ns1;
import defpackage.rz0;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class f0 {
    public static final e0 Companion = new e0();
    public final Boolean a;
    public final Boolean b;
    public final Integer c;

    public /* synthetic */ f0(int i, Boolean bool, Boolean bool2, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
    }

    public static final void a(f0 f0Var, yx yxVar, ns1 ns1Var) {
        f0Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || f0Var.a != null) {
            yxVar.x(ns1Var, 0, an.a, f0Var.a);
        }
        if (yxVar.e(ns1Var, 1) || f0Var.b != null) {
            yxVar.x(ns1Var, 1, an.a, f0Var.b);
        }
        if (!yxVar.e(ns1Var, 2) && f0Var.c == null) {
            return;
        }
        yxVar.x(ns1Var, 2, rz0.a, f0Var.c);
    }

    public final Boolean b() {
        return this.b;
    }

    public final Integer c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return vz0.a(this.a, f0Var.a) && vz0.a(this.b, f0Var.b) && vz0.a(this.c, f0Var.c);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("WebViewSettings(allowFileAccessFromFileUrls=");
        sbA.append(this.a);
        sbA.append(", allowUniversalAccessFromFileUrls=");
        sbA.append(this.b);
        sbA.append(", layerType=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }

    public final Boolean a() {
        return this.a;
    }
}
