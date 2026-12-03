package com.vungle.ads.internal.model;

import defpackage.nr2;
import defpackage.ns1;
import defpackage.o91;
import defpackage.vz0;
import defpackage.yx;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class v {
    public static final u Companion = new u();
    public final Map a;
    public final Map b;

    public /* synthetic */ v(int i, Map map, Map map2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = map;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = map2;
        }
    }

    public static final void a(v vVar, yx yxVar, ns1 ns1Var) {
        vVar.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || vVar.a != null) {
            nr2 nr2Var = nr2.a;
            yxVar.x(ns1Var, 0, new o91(nr2Var, nr2Var), vVar.a);
        }
        if (!yxVar.e(ns1Var, 1) && vVar.b == null) {
            return;
        }
        yxVar.x(ns1Var, 1, new o91(nr2.a, m.a), vVar.b);
    }

    public final Map b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return vz0.a(this.a, vVar.a) && vz0.a(this.b, vVar.b);
    }

    public final int hashCode() {
        Map map = this.a;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map map2 = this.b;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("TemplateSettings(normalReplacements=");
        sbA.append(this.a);
        sbA.append(", cacheableReplacements=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }

    public final Map a() {
        return this.b;
    }
}
