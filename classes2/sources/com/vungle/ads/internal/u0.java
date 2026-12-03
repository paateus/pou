package com.vungle.ads.internal;

import com.vungle.ads.internal.model.j3;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class u0 {
    public final com.vungle.ads.internal.model.i0 a;
    public final j3 b;
    public final com.vungle.ads.internal.presenter.z c;

    public u0(com.vungle.ads.internal.model.i0 i0Var, j3 j3Var, com.vungle.ads.internal.presenter.z zVar) {
        i0Var.getClass();
        j3Var.getClass();
        this.a = i0Var;
        this.b = j3Var;
        this.c = zVar;
    }

    public final com.vungle.ads.internal.model.i0 a() {
        return this.a;
    }

    public final j3 b() {
        return this.b;
    }

    public final com.vungle.ads.internal.presenter.z c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return vz0.a(this.a, u0Var.a) && vz0.a(this.b, u0Var.b) && vz0.a(this.c, u0Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        com.vungle.ads.internal.presenter.z zVar = this.c;
        return iHashCode + (zVar == null ? 0 : zVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("PendingData(adPayload=");
        sbA.append(this.a);
        sbA.append(", placement=");
        sbA.append(this.b);
        sbA.append(", presenterDelegate=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }
}
