package com.vungle.ads.internal.model;

import defpackage.ms1;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class s3 {
    public static final r3 Companion = new r3();
    public final String a;
    public String b;

    public /* synthetic */ s3(int i, String str, String str2) {
        if (1 != (i & 1)) {
            ms1.a(i, 1, q3.a.getDescriptor());
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
    }

    public static final void a(s3 s3Var, yx yxVar, ns1 ns1Var) {
        s3Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        yxVar.v(ns1Var, 0, s3Var.a);
        if (!yxVar.e(ns1Var, 1) && vz0.a(s3Var.b, "")) {
            return;
        }
        yxVar.v(ns1Var, 1, s3Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != null && vz0.a(s3.class, obj.getClass())) {
            s3 s3Var = (s3) obj;
            if (vz0.a(this.a, s3Var.a) && vz0.a(this.b, s3Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("UnclosedAd(eventId=");
        sbA.append(this.a);
        sbA.append(", sessionId=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }

    public s3(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public /* synthetic */ s3(String str) {
        this(str, "");
    }

    public final void a(String str) {
        str.getClass();
        this.b = str;
    }
}
