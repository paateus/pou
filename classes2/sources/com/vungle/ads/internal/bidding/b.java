package com.vungle.ads.internal.bidding;

import com.iab.omid.library.vungle.internal.l;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b {
    public final String a;
    public final String b;

    public b(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return vz0.a(this.a, bVar.a) && vz0.a(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbA = l.a("BiddingTokenInfo(bidToken=");
        sbA.append(this.a);
        sbA.append(", errorMessage=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
