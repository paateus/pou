package com.vungle.ads.internal.signals;

import com.vungle.ads.internal.model.q3;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ej;
import defpackage.ms1;
import defpackage.ns1;
import defpackage.vz0;
import defpackage.yx;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c {
    public static final b Companion = new b();
    public final int a;
    public final String b;
    public long c;
    public List d;
    public long e;
    public int f;
    public List g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    public /* synthetic */ c(int i, int i2, String str, long j, List list, long j2, int i3, List list2, int i4, int i5, int i6, int i7, int i8) {
        if (1 != (i & 1)) {
            ms1.a(i, 1, a.a.getDescriptor());
        }
        this.a = i2;
        if ((i & 2) == 0) {
            String string = UUID.randomUUID().toString();
            string.getClass();
            this.b = string;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = System.currentTimeMillis() / 1000;
        } else {
            this.c = j;
        }
        if ((i & 8) == 0) {
            this.d = new ArrayList();
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = 0L;
        } else {
            this.e = j2;
        }
        if ((i & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i3;
        }
        if ((i & 64) == 0) {
            this.g = new ArrayList();
        } else {
            this.g = list2;
        }
        if ((i & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) == 0) {
            this.h = 0;
        } else {
            this.h = i4;
        }
        if ((i & 256) == 0) {
            this.i = 0;
        } else {
            this.i = i5;
        }
        if ((i & 512) == 0) {
            this.j = 0;
        } else {
            this.j = i6;
        }
        if ((i & 1024) == 0) {
            this.k = 0;
        } else {
            this.k = i7;
        }
        if ((i & 2048) == 0) {
            this.l = 0;
        } else {
            this.l = i8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(c cVar, yx yxVar, ns1 ns1Var) {
        cVar.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        yxVar.i(ns1Var, 0, cVar.a);
        if (yxVar.e(ns1Var, 1)) {
            yxVar.v(ns1Var, 1, cVar.b);
        } else {
            String str = cVar.b;
            String string = UUID.randomUUID().toString();
            string.getClass();
            if (!vz0.a(str, string)) {
            }
        }
        if (yxVar.e(ns1Var, 2) || cVar.c != System.currentTimeMillis() / 1000) {
            yxVar.j(ns1Var, 2, cVar.c);
        }
        if (yxVar.e(ns1Var, 3) || !vz0.a(cVar.d, new ArrayList())) {
            yxVar.B(ns1Var, 3, new ej(k.a), cVar.d);
        }
        if (yxVar.e(ns1Var, 4) || cVar.e != 0) {
            yxVar.j(ns1Var, 4, cVar.e);
        }
        if (yxVar.e(ns1Var, 5) || cVar.f != 0) {
            yxVar.i(ns1Var, 5, cVar.f);
        }
        if (yxVar.e(ns1Var, 6) || !vz0.a(cVar.g, new ArrayList())) {
            yxVar.B(ns1Var, 6, new ej(q3.a), cVar.g);
        }
        if (yxVar.e(ns1Var, 7) || cVar.h != 0) {
            yxVar.i(ns1Var, 7, cVar.h);
        }
        if (yxVar.e(ns1Var, 8) || cVar.i != 0) {
            yxVar.i(ns1Var, 8, cVar.i);
        }
        if (yxVar.e(ns1Var, 9) || cVar.j != 0) {
            yxVar.i(ns1Var, 9, cVar.j);
        }
        if (yxVar.e(ns1Var, 10) || cVar.k != 0) {
            yxVar.i(ns1Var, 10, cVar.k);
        }
        if (!yxVar.e(ns1Var, 11) && cVar.l == 0) {
            return;
        }
        yxVar.i(ns1Var, 11, cVar.l);
    }

    public final List b() {
        return this.d;
    }

    public final List c() {
        return this.g;
    }

    public final void d(int i) {
        this.k = i;
    }

    public final void e(int i) {
        this.i = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.a == ((c) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("SessionData(sessionCount=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }

    public final void b(int i) {
        this.l = i;
    }

    public final void c(int i) {
        this.j = i;
    }

    public c(int i) {
        this.a = i;
        String string = UUID.randomUUID().toString();
        string.getClass();
        this.b = string;
        this.c = System.currentTimeMillis() / 1000;
        this.d = new ArrayList();
        this.g = new ArrayList();
    }

    public final String a() {
        return this.b;
    }

    public final void a(ArrayList arrayList) {
        arrayList.getClass();
        this.g = arrayList;
    }

    public final void a(int i) {
        this.h = i;
    }
}
