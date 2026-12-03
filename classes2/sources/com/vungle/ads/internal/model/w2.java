package com.vungle.ads.internal.model;

import com.google.protobuf.CodedOutputStream;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.an;
import defpackage.ej;
import defpackage.gb1;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.o91;
import defpackage.rz0;
import defpackage.vz0;
import defpackage.yx;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class w2 {
    public static final c2 Companion = new c2();
    public final b2 a;
    public final f2 b;
    public final i2 c;
    public final s2 d;
    public final List e;
    public final v2 f;
    public final String g;
    public final Boolean h;
    public final Boolean i;
    public final Integer j;
    public final Boolean k;
    public final Integer l;
    public final Boolean m;
    public final Boolean n;
    public final Boolean o;
    public Long p;
    public y1 q;
    public Boolean r;
    public final Boolean s;
    public final Map t;

    public /* synthetic */ w2(int i, b2 b2Var, f2 f2Var, i2 i2Var, s2 s2Var, List list, v2 v2Var, String str, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Integer num2, Boolean bool4, Boolean bool5, Boolean bool6, Long l, y1 y1Var, Boolean bool7, Boolean bool8, Map map) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = b2Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = f2Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = i2Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = s2Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = list;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = v2Var;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str;
        }
        if ((i & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) == 0) {
            this.h = Boolean.TRUE;
        } else {
            this.h = bool;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = bool2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = bool3;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = num2;
        }
        if ((i & CodedOutputStream.DEFAULT_BUFFER_SIZE) == 0) {
            this.m = null;
        } else {
            this.m = bool4;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = bool5;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = bool6;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = l;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = y1Var;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = bool7;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = bool8;
        }
        if ((i & 524288) == 0) {
            this.t = null;
        } else {
            this.t = map;
        }
    }

    public static final void a(w2 w2Var, yx yxVar, ns1 ns1Var) {
        w2Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || w2Var.a != null) {
            yxVar.x(ns1Var, 0, z1.a, w2Var.a);
        }
        if (yxVar.e(ns1Var, 1) || w2Var.b != null) {
            yxVar.x(ns1Var, 1, d2.a, w2Var.b);
        }
        if (yxVar.e(ns1Var, 2) || w2Var.c != null) {
            yxVar.x(ns1Var, 2, g2.a, w2Var.c);
        }
        if (yxVar.e(ns1Var, 3) || w2Var.d != null) {
            yxVar.x(ns1Var, 3, q2.a, w2Var.d);
        }
        if (yxVar.e(ns1Var, 4) || w2Var.e != null) {
            yxVar.x(ns1Var, 4, new ej(h3.a), w2Var.e);
        }
        if (yxVar.e(ns1Var, 5) || w2Var.f != null) {
            yxVar.x(ns1Var, 5, t2.a, w2Var.f);
        }
        if (yxVar.e(ns1Var, 6) || w2Var.g != null) {
            yxVar.x(ns1Var, 6, nr2.a, w2Var.g);
        }
        if (yxVar.e(ns1Var, 7) || !vz0.a(w2Var.h, Boolean.TRUE)) {
            yxVar.x(ns1Var, 7, an.a, w2Var.h);
        }
        if (yxVar.e(ns1Var, 8) || w2Var.i != null) {
            yxVar.x(ns1Var, 8, an.a, w2Var.i);
        }
        if (yxVar.e(ns1Var, 9) || w2Var.j != null) {
            yxVar.x(ns1Var, 9, rz0.a, w2Var.j);
        }
        if (yxVar.e(ns1Var, 10) || w2Var.k != null) {
            yxVar.x(ns1Var, 10, an.a, w2Var.k);
        }
        if (yxVar.e(ns1Var, 11) || w2Var.l != null) {
            yxVar.x(ns1Var, 11, rz0.a, w2Var.l);
        }
        if (yxVar.e(ns1Var, 12) || w2Var.m != null) {
            yxVar.x(ns1Var, 12, an.a, w2Var.m);
        }
        if (yxVar.e(ns1Var, 13) || w2Var.n != null) {
            yxVar.x(ns1Var, 13, an.a, w2Var.n);
        }
        if (yxVar.e(ns1Var, 14) || w2Var.o != null) {
            yxVar.x(ns1Var, 14, an.a, w2Var.o);
        }
        if (yxVar.e(ns1Var, 15) || w2Var.p != null) {
            yxVar.x(ns1Var, 15, gb1.a, w2Var.p);
        }
        if (yxVar.e(ns1Var, 16) || w2Var.q != null) {
            yxVar.x(ns1Var, 16, w1.a, w2Var.q);
        }
        if (yxVar.e(ns1Var, 17) || w2Var.r != null) {
            yxVar.x(ns1Var, 17, an.a, w2Var.r);
        }
        if (yxVar.e(ns1Var, 18) || w2Var.s != null) {
            yxVar.x(ns1Var, 18, an.a, w2Var.s);
        }
        if (!yxVar.e(ns1Var, 19) && w2Var.t == null) {
            return;
        }
        yxVar.x(ns1Var, 19, new o91(nr2.a, rz0.a), w2Var.t);
    }

    public final f2 b() {
        return this.b;
    }

    public final i2 c() {
        return this.c;
    }

    public final List d() {
        return this.e;
    }

    public final Map e() {
        return this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w2)) {
            return false;
        }
        w2 w2Var = (w2) obj;
        return vz0.a(this.a, w2Var.a) && vz0.a(this.b, w2Var.b) && vz0.a(this.c, w2Var.c) && vz0.a(this.d, w2Var.d) && vz0.a(this.e, w2Var.e) && vz0.a(this.f, w2Var.f) && vz0.a(this.g, w2Var.g) && vz0.a(this.h, w2Var.h) && vz0.a(this.i, w2Var.i) && vz0.a(this.j, w2Var.j) && vz0.a(this.k, w2Var.k) && vz0.a(this.l, w2Var.l) && vz0.a(this.m, w2Var.m) && vz0.a(this.n, w2Var.n) && vz0.a(this.o, w2Var.o) && vz0.a(this.p, w2Var.p) && vz0.a(this.q, w2Var.q) && vz0.a(this.r, w2Var.r) && vz0.a(this.s, w2Var.s) && vz0.a(this.t, w2Var.t);
    }

    public final int hashCode() {
        b2 b2Var = this.a;
        int iHashCode = (b2Var == null ? 0 : b2Var.hashCode()) * 31;
        f2 f2Var = this.b;
        int iHashCode2 = (iHashCode + (f2Var == null ? 0 : f2Var.hashCode())) * 31;
        i2 i2Var = this.c;
        int iHashCode3 = (iHashCode2 + (i2Var == null ? 0 : i2Var.hashCode())) * 31;
        s2 s2Var = this.d;
        int iHashCode4 = (iHashCode3 + (s2Var == null ? 0 : s2Var.hashCode())) * 31;
        List list = this.e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        v2 v2Var = this.f;
        int iHashCode6 = (iHashCode5 + (v2Var == null ? 0 : v2Var.hashCode())) * 31;
        String str = this.g;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.h;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.i;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.j;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool3 = this.k;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num2 = this.l;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool4 = this.m;
        int iHashCode13 = (iHashCode12 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.n;
        int iHashCode14 = (iHashCode13 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.o;
        int iHashCode15 = (iHashCode14 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Long l = this.p;
        int iHashCode16 = (iHashCode15 + (l == null ? 0 : l.hashCode())) * 31;
        y1 y1Var = this.q;
        int iHashCode17 = (iHashCode16 + (y1Var == null ? 0 : y1Var.hashCode())) * 31;
        Boolean bool7 = this.r;
        int iHashCode18 = (iHashCode17 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.s;
        int iHashCode19 = (iHashCode18 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Map map = this.t;
        return iHashCode19 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "ConfigPayload(cleverCache=" + this.a + ", configSettings=" + this.b + ", endpoints=" + this.c + ", logMetricsSettings=" + this.d + ", placements=" + this.e + ", userPrivacy=" + this.f + ", configExtension=" + this.g + ", disableAdId=" + this.h + ", isReportIncentivizedEnabled=" + this.i + ", sessionTimeout=" + this.j + ", waitForConnectivityForTPAT=" + this.k + ", signalSessionTimeout=" + this.l + ", signalsDisabled=" + this.m + ", fpdEnabled=" + this.n + ", rtaDebugging=" + this.o + ", configLastValidatedTimestamp=" + this.p + ", autoRedirect=" + this.q + ", enableOT=" + this.r + ", prewarmWebView=" + this.s + ", vmTemplates=" + this.t + ')';
    }

    public final String a() {
        return this.g;
    }
}
