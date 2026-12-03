package com.vungle.ads.internal.signals;

import defpackage.ms1;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class m {
    public static final l Companion = new l();
    public final Long a;
    public final long b;
    public String c;
    public final long d;
    public String e;
    public long f;
    public int g;
    public long h;
    public long i;

    public /* synthetic */ m(int i, String str, long j, String str2, long j2, int i2) {
        if (2 != (i & 2)) {
            ms1.a(i, 2, k.a.getDescriptor());
        }
        this.a = 0L;
        this.b = 0L;
        if ((i & 1) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        this.d = j;
        if ((i & 4) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 8) == 0) {
            this.f = 0L;
        } else {
            this.f = j2;
        }
        if ((i & 16) == 0) {
            this.g = 0;
        } else {
            this.g = i2;
        }
        this.h = 0L;
        this.i = 0L;
        this.d = a(0L, 0L);
    }

    public static final void a(m mVar, yx yxVar, ns1 ns1Var) {
        mVar.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || mVar.c != null) {
            yxVar.x(ns1Var, 0, nr2.a, mVar.c);
        }
        yxVar.j(ns1Var, 1, mVar.d);
        if (yxVar.e(ns1Var, 2) || mVar.e != null) {
            yxVar.x(ns1Var, 2, nr2.a, mVar.e);
        }
        if (yxVar.e(ns1Var, 3) || mVar.f != 0) {
            yxVar.j(ns1Var, 3, mVar.f);
        }
        if (!yxVar.e(ns1Var, 4) && mVar.g == 0) {
            return;
        }
        yxVar.i(ns1Var, 4, mVar.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return vz0.a(this.a, mVar.a) && this.b == mVar.b;
    }

    public final int hashCode() {
        Long l = this.a;
        return Long.hashCode(this.b) + ((l == null ? 0 : l.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("SignaledAd(lastAdLoadTime=");
        sbA.append(this.a);
        sbA.append(", loadAdTime=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }

    public m(Long l, long j) {
        this.a = l;
        this.b = j;
        this.d = a(l, j);
    }

    public final void a(String str) {
        this.e = str;
    }

    public final void a(int i) {
        this.g = i;
    }

    public final void a(long j) {
        this.h = j;
    }

    public static long a(Long l, long j) {
        if (l == null) {
            return -1L;
        }
        long jLongValue = j - l.longValue();
        if (jLongValue < 0) {
            return -1L;
        }
        return jLongValue;
    }
}
