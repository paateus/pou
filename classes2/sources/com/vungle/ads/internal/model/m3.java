package com.vungle.ads.internal.model;

import defpackage.nr2;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class m3 {
    public static final l3 Companion = new l3();
    public final String a;

    public /* synthetic */ m3(int i, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
    }

    public static final void a(m3 m3Var, yx yxVar, ns1 ns1Var) {
        m3Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (!yxVar.e(ns1Var, 0) && m3Var.a == null) {
            return;
        }
        yxVar.x(ns1Var, 0, nr2.a, m3Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m3) && vz0.a(this.a, ((m3) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("RtbRequest(sdkUserAgent=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }

    public m3(String str) {
        this.a = str;
    }
}
