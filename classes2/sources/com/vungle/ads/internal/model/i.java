package com.vungle.ads.internal.model;

import com.google.protobuf.CodedOutputStream;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.an;
import defpackage.ej;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.rz0;
import defpackage.vz0;
import defpackage.yx;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class i {
    public static final h Companion = new h();
    public final f0 A;
    public final Boolean B;
    public final Integer C;
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final String f;
    public final Boolean g;
    public final Boolean h;
    public final String i;
    public final String j;
    public final Integer k;
    public final Integer l;
    public final Map m;
    public final String n;
    public final String o;
    public final String p;
    public final List q;
    public final List r;
    public final z s;
    public final String t;
    public final v u;
    public final String v;
    public final String w;
    public final Integer x;
    public final Integer y;
    public final f z;

    public /* synthetic */ i(int i, String str, String str2, String str3, Integer num, Integer num2, String str4, Boolean bool, Boolean bool2, String str5, String str6, Integer num3, Integer num4, Map map, String str7, String str8, String str9, List list, List list2, z zVar, String str10, v vVar, String str11, String str12, Integer num5, Integer num6, f fVar, f0 f0Var, Boolean bool3, Integer num7) {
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
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = bool;
        }
        if ((i & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) == 0) {
            this.h = null;
        } else {
            this.h = bool2;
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
            this.k = num3;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = num4;
        }
        if ((i & CodedOutputStream.DEFAULT_BUFFER_SIZE) == 0) {
            this.m = null;
        } else {
            this.m = map;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str7;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str8;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str9;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = list;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = list2;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = zVar;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = str10;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = vVar;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = str11;
        }
        if ((4194304 & i) == 0) {
            this.w = null;
        } else {
            this.w = str12;
        }
        if ((8388608 & i) == 0) {
            this.x = 0;
        } else {
            this.x = num5;
        }
        if ((16777216 & i) == 0) {
            this.y = 0;
        } else {
            this.y = num6;
        }
        if ((33554432 & i) == 0) {
            this.z = null;
        } else {
            this.z = fVar;
        }
        if ((67108864 & i) == 0) {
            this.A = null;
        } else {
            this.A = f0Var;
        }
        this.B = (134217728 & i) == 0 ? Boolean.FALSE : bool3;
        if ((i & 268435456) == 0) {
            this.C = 0;
        } else {
            this.C = num7;
        }
    }

    public static final void a(i iVar, yx yxVar, ns1 ns1Var) {
        Integer num;
        Integer num2;
        Integer num3;
        iVar.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || iVar.a != null) {
            yxVar.x(ns1Var, 0, nr2.a, iVar.a);
        }
        if (yxVar.e(ns1Var, 1) || iVar.b != null) {
            yxVar.x(ns1Var, 1, nr2.a, iVar.b);
        }
        if (yxVar.e(ns1Var, 2) || iVar.c != null) {
            yxVar.x(ns1Var, 2, nr2.a, iVar.c);
        }
        if (yxVar.e(ns1Var, 3) || iVar.d != null) {
            yxVar.x(ns1Var, 3, rz0.a, iVar.d);
        }
        if (yxVar.e(ns1Var, 4) || iVar.e != null) {
            yxVar.x(ns1Var, 4, rz0.a, iVar.e);
        }
        if (yxVar.e(ns1Var, 5) || iVar.f != null) {
            yxVar.x(ns1Var, 5, nr2.a, iVar.f);
        }
        if (yxVar.e(ns1Var, 6) || iVar.g != null) {
            yxVar.x(ns1Var, 6, an.a, iVar.g);
        }
        if (yxVar.e(ns1Var, 7) || iVar.h != null) {
            yxVar.x(ns1Var, 7, an.a, iVar.h);
        }
        if (yxVar.e(ns1Var, 8) || iVar.i != null) {
            yxVar.x(ns1Var, 8, nr2.a, iVar.i);
        }
        if (yxVar.e(ns1Var, 9) || iVar.j != null) {
            yxVar.x(ns1Var, 9, nr2.a, iVar.j);
        }
        if (yxVar.e(ns1Var, 10) || iVar.k != null) {
            yxVar.x(ns1Var, 10, rz0.a, iVar.k);
        }
        if (yxVar.e(ns1Var, 11) || iVar.l != null) {
            yxVar.x(ns1Var, 11, rz0.a, iVar.l);
        }
        if (yxVar.e(ns1Var, 12) || iVar.m != null) {
            yxVar.x(ns1Var, 12, w.a, iVar.m);
        }
        if (yxVar.e(ns1Var, 13) || iVar.n != null) {
            yxVar.x(ns1Var, 13, nr2.a, iVar.n);
        }
        if (yxVar.e(ns1Var, 14) || iVar.o != null) {
            yxVar.x(ns1Var, 14, nr2.a, iVar.o);
        }
        if (yxVar.e(ns1Var, 15) || iVar.p != null) {
            yxVar.x(ns1Var, 15, nr2.a, iVar.p);
        }
        if (yxVar.e(ns1Var, 16) || iVar.q != null) {
            yxVar.x(ns1Var, 16, new ej(nr2.a), iVar.q);
        }
        if (yxVar.e(ns1Var, 17) || iVar.r != null) {
            yxVar.x(ns1Var, 17, new ej(nr2.a), iVar.r);
        }
        if (yxVar.e(ns1Var, 18) || iVar.s != null) {
            yxVar.x(ns1Var, 18, x.a, iVar.s);
        }
        if (yxVar.e(ns1Var, 19) || iVar.t != null) {
            yxVar.x(ns1Var, 19, nr2.a, iVar.t);
        }
        if (yxVar.e(ns1Var, 20) || iVar.u != null) {
            yxVar.x(ns1Var, 20, t.a, iVar.u);
        }
        if (yxVar.e(ns1Var, 21) || iVar.v != null) {
            yxVar.x(ns1Var, 21, nr2.a, iVar.v);
        }
        if (yxVar.e(ns1Var, 22) || iVar.w != null) {
            yxVar.x(ns1Var, 22, nr2.a, iVar.w);
        }
        if (yxVar.e(ns1Var, 23) || (num3 = iVar.x) == null || num3.intValue() != 0) {
            yxVar.x(ns1Var, 23, rz0.a, iVar.x);
        }
        if (yxVar.e(ns1Var, 24) || (num2 = iVar.y) == null || num2.intValue() != 0) {
            yxVar.x(ns1Var, 24, rz0.a, iVar.y);
        }
        if (yxVar.e(ns1Var, 25) || iVar.z != null) {
            yxVar.x(ns1Var, 25, d.a, iVar.z);
        }
        if (yxVar.e(ns1Var, 26) || iVar.A != null) {
            yxVar.x(ns1Var, 26, d0.a, iVar.A);
        }
        if (yxVar.e(ns1Var, 27) || !vz0.a(iVar.B, Boolean.FALSE)) {
            yxVar.x(ns1Var, 27, an.a, iVar.B);
        }
        if (yxVar.e(ns1Var, 28) || (num = iVar.C) == null || num.intValue() != 0) {
            yxVar.x(ns1Var, 28, rz0.a, iVar.C);
        }
    }

    public final Integer b() {
        return this.l;
    }

    public final Integer c() {
        return this.d;
    }

    public final String d() {
        return this.j;
    }

    public final List e() {
        return this.r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return vz0.a(this.a, iVar.a) && vz0.a(this.b, iVar.b) && vz0.a(this.c, iVar.c) && vz0.a(this.d, iVar.d) && vz0.a(this.e, iVar.e) && vz0.a(this.f, iVar.f) && vz0.a(this.g, iVar.g) && vz0.a(this.h, iVar.h) && vz0.a(this.i, iVar.i) && vz0.a(this.j, iVar.j) && vz0.a(this.k, iVar.k) && vz0.a(this.l, iVar.l) && vz0.a(this.m, iVar.m) && vz0.a(this.n, iVar.n) && vz0.a(this.o, iVar.o) && vz0.a(this.p, iVar.p) && vz0.a(this.q, iVar.q) && vz0.a(this.r, iVar.r) && vz0.a(this.s, iVar.s) && vz0.a(this.t, iVar.t) && vz0.a(this.u, iVar.u) && vz0.a(this.v, iVar.v) && vz0.a(this.w, iVar.w) && vz0.a(this.x, iVar.x) && vz0.a(this.y, iVar.y) && vz0.a(this.z, iVar.z) && vz0.a(this.A, iVar.A) && vz0.a(this.B, iVar.B) && vz0.a(this.C, iVar.C);
    }

    public final Integer f() {
        return this.C;
    }

    public final Integer g() {
        return this.x;
    }

    public final Integer h() {
        return this.y;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.g;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.h;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.k;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.l;
        int iHashCode12 = (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Map map = this.m;
        int iHashCode13 = (iHashCode12 + (map == null ? 0 : map.hashCode())) * 31;
        String str7 = this.n;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.o;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.p;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List list = this.q;
        int iHashCode17 = (iHashCode16 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.r;
        int iHashCode18 = (iHashCode17 + (list2 == null ? 0 : list2.hashCode())) * 31;
        z zVar = this.s;
        int iHashCode19 = (iHashCode18 + (zVar == null ? 0 : zVar.hashCode())) * 31;
        String str10 = this.t;
        int iHashCode20 = (iHashCode19 + (str10 == null ? 0 : str10.hashCode())) * 31;
        v vVar = this.u;
        int iHashCode21 = (iHashCode20 + (vVar == null ? 0 : vVar.hashCode())) * 31;
        String str11 = this.v;
        int iHashCode22 = (iHashCode21 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.w;
        int iHashCode23 = (iHashCode22 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num5 = this.x;
        int iHashCode24 = (iHashCode23 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.y;
        int iHashCode25 = (iHashCode24 + (num6 == null ? 0 : num6.hashCode())) * 31;
        f fVar = this.z;
        int iHashCode26 = (iHashCode25 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        f0 f0Var = this.A;
        int iHashCode27 = (iHashCode26 + (f0Var == null ? 0 : f0Var.hashCode())) * 31;
        Boolean bool3 = this.B;
        int iHashCode28 = (iHashCode27 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num7 = this.C;
        return iHashCode28 + (num7 != null ? num7.hashCode() : 0);
    }

    public final Integer i() {
        return this.k;
    }

    public final v j() {
        return this.u;
    }

    public final Map k() {
        return this.m;
    }

    public final Boolean l() {
        return this.B;
    }

    public final String m() {
        return this.n;
    }

    public final String toString() {
        return "AdUnit(id=" + this.a + ", adType=" + this.b + ", adSource=" + this.c + ", expiry=" + this.d + ", expiryDuration=" + this.e + ", deeplinkUrl=" + this.f + ", clickCoordinatesEnabled=" + this.g + ", adLoadOptimizationEnabled=" + this.h + ", mediationName=" + this.i + ", info=" + this.j + ", sleep=" + this.k + ", errorCode=" + this.l + ", tpat=" + this.m + ", vmURL=" + this.n + ", vmVersion=" + this.o + ", adMarketId=" + this.p + ", notification=" + this.q + ", loadAdUrls=" + this.r + ", viewAbility=" + this.s + ", templateType=" + this.t + ", templateSettings=" + this.u + ", creativeId=" + this.v + ", advAppId=" + this.w + ", showClose=" + this.x + ", showCloseIncentivized=" + this.y + ", adSizeInfo=" + this.z + ", webViewSettings=" + this.A + ", usePreloading=" + this.B + ", maxDownloadRetryAttempts=" + this.C + ')';
    }

    public final String a() {
        return this.f;
    }
}
