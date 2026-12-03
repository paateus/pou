package com.vungle.ads.internal.model;

import defpackage.ms1;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class m0 {
    public static final l0 Companion = new l0();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ m0(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            ms1.a(i, 7, k0.a.getDescriptor());
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static final void a(m0 m0Var, yx yxVar, ns1 ns1Var) {
        m0Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        yxVar.v(ns1Var, 0, m0Var.a);
        yxVar.v(ns1Var, 1, m0Var.b);
        yxVar.v(ns1Var, 2, m0Var.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return vz0.a(this.a, m0Var.a) && vz0.a(this.b, m0Var.b) && vz0.a(this.c, m0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AppNode(bundle=");
        sbA.append(this.a);
        sbA.append(", ver=");
        sbA.append(this.b);
        sbA.append(", appId=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }

    public m0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
