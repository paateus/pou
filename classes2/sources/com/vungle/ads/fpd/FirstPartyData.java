package com.vungle.ads.fpd;

import defpackage.d50;
import defpackage.g12;
import defpackage.i92;
import defpackage.j92;
import defpackage.nr2;
import defpackage.o91;
import defpackage.s92;
import defpackage.u31;
import defpackage.v21;
import defpackage.vz0;
import defpackage.y61;
import defpackage.y82;
import defpackage.yx;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@i92
/* loaded from: /content/classes2.dex */
public final class FirstPartyData {
    public static final Companion Companion = new Companion(null);
    public static final v21 g = u31.b(null, FirstPartyData$Companion$JSON$1.INSTANCE, 1, null);
    public final String a;
    public volatile SessionContext b;
    public volatile Demographic c;
    public volatile Location d;
    public volatile Revenue e;
    public Map f;

    public /* synthetic */ FirstPartyData(int i, String str, SessionContext sessionContext, Demographic demographic, Location location, Revenue revenue, Map map, j92 j92Var) {
        this.a = (i & 1) == 0 ? "2.0" : str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = sessionContext;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = demographic;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = location;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = revenue;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = map;
        }
    }

    public static final void write$Self(FirstPartyData firstPartyData, yx yxVar, y82 y82Var) {
        firstPartyData.getClass();
        yxVar.getClass();
        y82Var.getClass();
        if (yxVar.e(y82Var, 0) || !vz0.a(firstPartyData.a, "2.0")) {
            yxVar.v(y82Var, 0, firstPartyData.a);
        }
        if (yxVar.e(y82Var, 1) || firstPartyData.b != null) {
            yxVar.x(y82Var, 1, SessionContext$$serializer.INSTANCE, firstPartyData.b);
        }
        if (yxVar.e(y82Var, 2) || firstPartyData.c != null) {
            yxVar.x(y82Var, 2, Demographic$$serializer.INSTANCE, firstPartyData.c);
        }
        if (yxVar.e(y82Var, 3) || firstPartyData.d != null) {
            yxVar.x(y82Var, 3, Location$$serializer.INSTANCE, firstPartyData.d);
        }
        if (yxVar.e(y82Var, 4) || firstPartyData.e != null) {
            yxVar.x(y82Var, 4, Revenue$$serializer.INSTANCE, firstPartyData.e);
        }
        if (!yxVar.e(y82Var, 5) && firstPartyData.f == null) {
            return;
        }
        nr2 nr2Var = nr2.a;
        yxVar.x(y82Var, 5, new o91(nr2Var, nr2Var), firstPartyData.f);
    }

    public final synchronized void clearAll() {
        try {
            this.b = null;
            this.c = null;
            this.e = null;
            this.d = null;
            Map map = this.f;
            if (map != null) {
                map.clear();
            }
            this.f = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String debug() {
        v21 v21Var = g;
        y61 y61VarB = s92.b(v21Var.a(), g12.k(FirstPartyData.class));
        y61VarB.getClass();
        return v21Var.b(y61VarB, this);
    }

    public final synchronized Map<String, String> getCustomData() {
        Map<String, String> concurrentHashMap;
        concurrentHashMap = this.f;
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this.f = concurrentHashMap;
        }
        return concurrentHashMap;
    }

    public final synchronized Demographic getDemographic() {
        Demographic demographic;
        demographic = this.c;
        if (demographic == null) {
            demographic = new Demographic();
            this.c = demographic;
        }
        return demographic;
    }

    public final synchronized Location getLocation() {
        Location location;
        location = this.d;
        if (location == null) {
            location = new Location();
            this.d = location;
        }
        return location;
    }

    public final synchronized Revenue getRevenue() {
        Revenue revenue;
        revenue = this.e;
        if (revenue == null) {
            revenue = new Revenue();
            this.e = revenue;
        }
        return revenue;
    }

    public final synchronized SessionContext getSessionContext() {
        SessionContext sessionContext;
        sessionContext = this.b;
        if (sessionContext == null) {
            sessionContext = new SessionContext();
            this.b = sessionContext;
        }
        return sessionContext;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final y61 serializer() {
            return FirstPartyData$$serializer.INSTANCE;
        }

        public Companion() {
        }
    }

    public FirstPartyData() {
        this.a = "2.0";
    }
}
