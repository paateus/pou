package com.vungle.ads.internal.model;

import defpackage.ms1;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class h1 {
    public static final g1 Companion = new g1();
    public final String a;
    public final String b;
    public final long c;
    public final String d;

    public /* synthetic */ h1(int i, String str, String str2, long j, String str3) {
        if (15 != (i & 15)) {
            ms1.a(i, 15, f1.a.getDescriptor());
        }
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
    }

    public static final void a(h1 h1Var, yx yxVar, ns1 ns1Var) {
        h1Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        yxVar.v(ns1Var, 0, h1Var.a);
        yxVar.v(ns1Var, 1, h1Var.b);
        yxVar.j(ns1Var, 2, h1Var.c);
        yxVar.v(ns1Var, 3, h1Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return vz0.a(this.a, h1Var.a) && vz0.a(this.b, h1Var.b) && this.c == h1Var.c && vz0.a(this.d, h1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("GDPR(consentStatus=");
        sbA.append(this.a);
        sbA.append(", consentSource=");
        sbA.append(this.b);
        sbA.append(", consentTimestamp=");
        sbA.append(this.c);
        sbA.append(", consentMessageVersion=");
        sbA.append(this.d);
        sbA.append(')');
        return sbA.toString();
    }

    public h1(long j, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
    }
}
