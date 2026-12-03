package com.vungle.ads.internal.model;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ms1;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.rz0;
import defpackage.vz0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c3 {
    public static final y2 Companion = new y2();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public int f;
    public int g;
    public String h;
    public String i;
    public Integer j;
    public b3 k;

    public /* synthetic */ c3(int i, String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7, Integer num, b3 b3Var) {
        if (119 != (i & Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE)) {
            ms1.a(i, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, x2.a.getDescriptor());
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        this.e = str5;
        this.f = i2;
        this.g = i3;
        if ((i & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) == 0) {
            this.h = null;
        } else {
            this.h = str6;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str7;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = b3Var;
        }
    }

    public static final void a(c3 c3Var, yx yxVar, ns1 ns1Var) {
        c3Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        yxVar.v(ns1Var, 0, c3Var.a);
        yxVar.v(ns1Var, 1, c3Var.b);
        yxVar.v(ns1Var, 2, c3Var.c);
        if (yxVar.e(ns1Var, 3) || c3Var.d != null) {
            yxVar.x(ns1Var, 3, nr2.a, c3Var.d);
        }
        yxVar.v(ns1Var, 4, c3Var.e);
        yxVar.i(ns1Var, 5, c3Var.f);
        yxVar.i(ns1Var, 6, c3Var.g);
        if (yxVar.e(ns1Var, 7) || c3Var.h != null) {
            yxVar.x(ns1Var, 7, nr2.a, c3Var.h);
        }
        if (yxVar.e(ns1Var, 8) || c3Var.i != null) {
            yxVar.x(ns1Var, 8, nr2.a, c3Var.i);
        }
        if (yxVar.e(ns1Var, 9) || c3Var.j != null) {
            yxVar.x(ns1Var, 9, rz0.a, c3Var.j);
        }
        if (!yxVar.e(ns1Var, 10) && c3Var.k == null) {
            return;
        }
        yxVar.x(ns1Var, 10, z2.a, c3Var.k);
    }

    public final void b(int i) {
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c3)) {
            return false;
        }
        c3 c3Var = (c3) obj;
        return vz0.a(this.a, c3Var.a) && vz0.a(this.b, c3Var.b) && vz0.a(this.c, c3Var.c) && vz0.a(this.d, c3Var.d) && vz0.a(this.e, c3Var.e) && this.f == c3Var.f && this.g == c3Var.g && vz0.a(this.h, c3Var.h) && vz0.a(this.i, c3Var.i) && vz0.a(this.j, c3Var.j) && vz0.a(this.k, c3Var.k);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        int iHashCode2 = (Integer.hashCode(this.g) + ((Integer.hashCode(this.f) + ((this.e.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31;
        String str2 = this.h;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.j;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        b3 b3Var = this.k;
        return iHashCode5 + (b3Var != null ? b3Var.hashCode() : 0);
    }

    public final String toString() {
        return "DeviceNode(make=" + this.a + ", model=" + this.b + ", osv=" + this.c + ", carrier=" + this.d + ", os=" + this.e + ", w=" + this.f + ", h=" + this.g + ", ua=" + this.h + ", ifa=" + this.i + ", lmt=" + this.j + ", ext=" + this.k + ')';
    }

    public final void b(String str) {
        this.h = str;
    }

    public c3(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, String str7, Integer num, b3 b3Var) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i;
        this.g = i2;
        this.h = str6;
        this.i = str7;
        this.j = num;
        this.k = b3Var;
    }

    public /* synthetic */ c3(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6) {
        this(str, str2, str3, str4, str5, i, i2, str6, null, null, null);
    }

    public static c3 a(c3 c3Var) {
        String str = c3Var.a;
        String str2 = c3Var.b;
        String str3 = c3Var.c;
        String str4 = c3Var.d;
        String str5 = c3Var.e;
        int i = c3Var.f;
        int i2 = c3Var.g;
        String str6 = c3Var.h;
        String str7 = c3Var.i;
        Integer num = c3Var.j;
        b3 b3Var = c3Var.k;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        return new c3(str, str2, str3, str4, str5, i, i2, str6, str7, num, b3Var);
    }

    public final void a(int i) {
        this.g = i;
    }

    public final void a(String str) {
        this.i = str;
    }

    public final void a(Integer num) {
        this.j = num;
    }

    public final void a(b3 b3Var) {
        this.k = b3Var;
    }
}
