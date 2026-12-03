package com.vungle.ads.internal.model;

import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.gb1;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.rz0;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b3 {
    public static final a3 Companion = new a3();
    public boolean a;
    public String b;
    public Integer c;
    public float d;
    public String e;
    public int f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public float l;
    public int m;
    public boolean n;
    public int o;
    public boolean p;
    public String q;
    public String r;
    public Long s;
    public Long t;
    public Long u;
    public Long v;
    public String w;

    public /* synthetic */ b3(int i, boolean z, String str, Integer num, float f, String str2, int i2, String str3, String str4, String str5, String str6, String str7, float f2, int i3, boolean z2, int i4, boolean z3, String str8, String str9, Long l, Long l2, Long l3, Long l4, String str10) {
        if ((i & 1) == 0) {
            this.a = false;
        } else {
            this.a = z;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        } else {
            this.d = f;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        if ((i & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) == 0) {
            this.h = null;
        } else {
            this.h = str4;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str5;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str6;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str7;
        }
        if ((i & 2048) == 0) {
            this.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        } else {
            this.l = f2;
        }
        if ((i & CodedOutputStream.DEFAULT_BUFFER_SIZE) == 0) {
            this.m = 1;
        } else {
            this.m = i3;
        }
        if ((i & 8192) == 0) {
            this.n = false;
        } else {
            this.n = z2;
        }
        if ((i & 16384) == 0) {
            this.o = 1;
        } else {
            this.o = i4;
        }
        if ((32768 & i) == 0) {
            this.p = false;
        } else {
            this.p = z3;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = str8;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = str9;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = l;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = l2;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = l3;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = l4;
        }
        if ((i & 4194304) == 0) {
            this.w = null;
        } else {
            this.w = str10;
        }
    }

    public static final void a(b3 b3Var, yx yxVar, ns1 ns1Var) {
        Float fValueOf = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        b3Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || b3Var.a) {
            yxVar.n(ns1Var, 0, b3Var.a);
        }
        if (yxVar.e(ns1Var, 1) || b3Var.b != null) {
            yxVar.x(ns1Var, 1, nr2.a, b3Var.b);
        }
        if (yxVar.e(ns1Var, 2) || b3Var.c != null) {
            yxVar.x(ns1Var, 2, rz0.a, b3Var.c);
        }
        if (yxVar.e(ns1Var, 3) || !vz0.a(Float.valueOf(b3Var.d), fValueOf)) {
            yxVar.F(ns1Var, 3, b3Var.d);
        }
        if (yxVar.e(ns1Var, 4) || b3Var.e != null) {
            yxVar.x(ns1Var, 4, nr2.a, b3Var.e);
        }
        if (yxVar.e(ns1Var, 5) || b3Var.f != 0) {
            yxVar.i(ns1Var, 5, b3Var.f);
        }
        if (yxVar.e(ns1Var, 6) || b3Var.g != null) {
            yxVar.x(ns1Var, 6, nr2.a, b3Var.g);
        }
        if (yxVar.e(ns1Var, 7) || b3Var.h != null) {
            yxVar.x(ns1Var, 7, nr2.a, b3Var.h);
        }
        if (yxVar.e(ns1Var, 8) || b3Var.i != null) {
            yxVar.x(ns1Var, 8, nr2.a, b3Var.i);
        }
        if (yxVar.e(ns1Var, 9) || b3Var.j != null) {
            yxVar.x(ns1Var, 9, nr2.a, b3Var.j);
        }
        if (yxVar.e(ns1Var, 10) || b3Var.k != null) {
            yxVar.x(ns1Var, 10, nr2.a, b3Var.k);
        }
        if (yxVar.e(ns1Var, 11) || !vz0.a(Float.valueOf(b3Var.l), fValueOf)) {
            yxVar.F(ns1Var, 11, b3Var.l);
        }
        if (yxVar.e(ns1Var, 12) || b3Var.m != 1) {
            yxVar.i(ns1Var, 12, b3Var.m);
        }
        if (yxVar.e(ns1Var, 13) || b3Var.n) {
            yxVar.n(ns1Var, 13, b3Var.n);
        }
        if (yxVar.e(ns1Var, 14) || b3Var.o != 1) {
            yxVar.i(ns1Var, 14, b3Var.o);
        }
        if (yxVar.e(ns1Var, 15) || b3Var.p) {
            yxVar.n(ns1Var, 15, b3Var.p);
        }
        if (yxVar.e(ns1Var, 16) || b3Var.q != null) {
            yxVar.x(ns1Var, 16, nr2.a, b3Var.q);
        }
        if (yxVar.e(ns1Var, 17) || b3Var.r != null) {
            yxVar.x(ns1Var, 17, nr2.a, b3Var.r);
        }
        if (yxVar.e(ns1Var, 18) || b3Var.s != null) {
            yxVar.x(ns1Var, 18, gb1.a, b3Var.s);
        }
        if (yxVar.e(ns1Var, 19) || b3Var.t != null) {
            yxVar.x(ns1Var, 19, gb1.a, b3Var.t);
        }
        if (yxVar.e(ns1Var, 20) || b3Var.u != null) {
            yxVar.x(ns1Var, 20, gb1.a, b3Var.u);
        }
        if (yxVar.e(ns1Var, 21) || b3Var.v != null) {
            yxVar.x(ns1Var, 21, gb1.a, b3Var.v);
        }
        if (!yxVar.e(ns1Var, 22) && b3Var.w == null) {
            return;
        }
        yxVar.x(ns1Var, 22, nr2.a, b3Var.w);
    }

    public final void b(String str) {
        this.b = str;
    }

    public final void c(String str) {
        this.e = str;
    }

    public final void d(String str) {
        this.g = str;
    }

    public final void e(String str) {
        this.h = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3)) {
            return false;
        }
        b3 b3Var = (b3) obj;
        return this.a == b3Var.a && vz0.a(this.b, b3Var.b) && vz0.a(this.c, b3Var.c) && vz0.a(Float.valueOf(this.d), Float.valueOf(b3Var.d)) && vz0.a(this.e, b3Var.e) && this.f == b3Var.f && vz0.a(this.g, b3Var.g) && vz0.a(this.h, b3Var.h) && vz0.a(this.i, b3Var.i) && vz0.a(this.j, b3Var.j) && vz0.a(this.k, b3Var.k) && vz0.a(Float.valueOf(this.l), Float.valueOf(b3Var.l)) && this.m == b3Var.m && this.n == b3Var.n && this.o == b3Var.o && this.p == b3Var.p && vz0.a(this.q, b3Var.q) && vz0.a(this.r, b3Var.r) && vz0.a(this.s, b3Var.s) && vz0.a(this.t, b3Var.t) && vz0.a(this.u, b3Var.u) && vz0.a(this.v, b3Var.v) && vz0.a(this.w, b3Var.w);
    }

    public final void f(String str) {
        this.q = str;
    }

    public final void g(String str) {
        this.w = str;
    }

    public final void h(String str) {
        this.j = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r2v31, types: [boolean] */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode2 = (Float.hashCode(this.d) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        String str2 = this.e;
        int iHashCode3 = (Integer.hashCode(this.f) + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.k;
        int iHashCode8 = (Integer.hashCode(this.m) + ((Float.hashCode(this.l) + ((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31)) * 31)) * 31;
        ?? r2 = this.n;
        int i2 = r2;
        if (r2 != 0) {
            i2 = 1;
        }
        int iHashCode9 = (Integer.hashCode(this.o) + ((iHashCode8 + i2) * 31)) * 31;
        boolean z2 = this.p;
        int i3 = (iHashCode9 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        String str8 = this.q;
        int iHashCode10 = (i3 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.r;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l = this.s;
        int iHashCode12 = (iHashCode11 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.t;
        int iHashCode13 = (iHashCode12 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.u;
        int iHashCode14 = (iHashCode13 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.v;
        int iHashCode15 = (iHashCode14 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str10 = this.w;
        return iHashCode15 + (str10 != null ? str10.hashCode() : 0);
    }

    public final void i(String str) {
        this.i = str;
    }

    public final void j(String str) {
        this.k = str;
    }

    public final String toString() {
        return "VungleExt(isGooglePlayServicesAvailable=" + this.a + ", appSetId=" + this.b + ", appSetIdScope=" + this.c + ", batteryLevel=" + this.d + ", batteryState=" + this.e + ", batterySaverEnabled=" + this.f + ", connectionType=" + this.g + ", connectionTypeDetail=" + this.h + ", locale=" + this.i + ", language=" + this.j + ", timeZone=" + this.k + ", volumeLevel=" + this.l + ", soundEnabled=" + this.m + ", isTv=" + this.n + ", sdCardAvailable=" + this.o + ", isSideloadEnabled=" + this.p + ", gaid=" + this.q + ", amazonAdvertisingId=" + this.r + ", sit=" + this.s + ", oit=" + this.t + ", ort=" + this.u + ", obt=" + this.v + ", gpVersion=" + this.w + ')';
    }

    public b3(boolean z, String str, Integer num, float f, String str2, int i, String str3, String str4, String str5, String str6, String str7, float f2, int i2, boolean z2, int i3, boolean z3, String str8, String str9, Long l, Long l2, Long l3, Long l4, String str10) {
        this.a = z;
        this.b = str;
        this.c = num;
        this.d = f;
        this.e = str2;
        this.f = i;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = str7;
        this.l = f2;
        this.m = i2;
        this.n = z2;
        this.o = i3;
        this.p = z3;
        this.q = str8;
        this.r = str9;
        this.s = l;
        this.t = l2;
        this.u = l3;
        this.v = l4;
        this.w = str10;
    }

    public final void b(float f) {
        this.l = f;
    }

    public final void c(int i) {
        this.m = i;
    }

    public final void d(Long l) {
        this.s = l;
    }

    public final void b(boolean z) {
        this.n = z;
    }

    public final void c(Long l) {
        this.u = l;
    }

    public final void b(int i) {
        this.o = i;
    }

    public final void b(Long l) {
        this.t = l;
    }

    public /* synthetic */ b3() {
        this(false, null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 0, null, null, null, null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1, false, 1, false, null, null, null, null, null, null, null);
    }

    public final void a(boolean z) {
        this.a = z;
    }

    public final void a(Integer num) {
        this.c = num;
    }

    public final void a(float f) {
        this.d = f;
    }

    public final void a(int i) {
        this.f = i;
    }

    public final void a() {
        this.p = false;
    }

    public final void a(String str) {
        this.r = str;
    }

    public final void a(Long l) {
        this.v = l;
    }
}
