package com.vungle.ads.internal.network;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.q1;
import com.vungle.ads.internal.model.u1;
import com.vungle.ads.internal.model.w2;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.bw;
import defpackage.g12;
import defpackage.gp;
import defpackage.i12;
import defpackage.s92;
import defpackage.u31;
import defpackage.v21;
import defpackage.y61;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class e0 {
    public static final v21 c = u31.b(null, b0.a, 1, null);
    public static final i12 d = new i12("[^\\t\\x20-\\x7E]");
    public final gp.a a;
    public final com.vungle.ads.internal.network.converters.b b;

    public e0(am1 am1Var) {
        am1Var.getClass();
        this.a = am1Var;
        this.b = new com.vungle.ads.internal.network.converters.b();
    }

    public static a a(e0 e0Var, String str, String str2, String str3, Map map, int i) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        e0Var.getClass();
        a aVarA = new a().p(str2).a("User-Agent", c0.a(str)).a("Vungle-Version", "7.1.0").a("Content-Type", "application/json");
        if (map != null) {
            a aVar = new a();
            for (Map.Entry entry : map.entrySet()) {
                try {
                    aVar.a((String) entry.getKey(), c0.a((String) entry.getValue()));
                } catch (IllegalArgumentException unused) {
                    boolean z = u.a;
                    t.a("VungleApiImpl", d0.a);
                }
            }
            aVarA.g(aVar.d());
        }
        if (str3 != null) {
            aVarA.a("X-Vungle-Placement-Ref-Id", c0.a(str3));
        }
        String strC = f0.c();
        if (strC != null) {
            aVarA.a("X-VUNGLE-APP-VERSION", c0.a(strC));
        }
        String strB = f0.b();
        if (strB != null) {
            aVarA.a("X-Vungle-App-Id", c0.a(strB));
        }
        return aVarA;
    }

    public final m b(String str, String str2, u22 u22Var) {
        str.getClass();
        str2.getClass();
        u22Var.getClass();
        a aVarA = new a().o(ex0.k.d(str2).j().a()).a("User-Agent", c0.a(str)).a("Vungle-Version", "7.1.0").a("Content-Type", CommonGatewayClient.HEADER_PROTOBUF);
        String strB = f0.b();
        if (strB != null) {
            aVarA.a("X-Vungle-App-Id", c0.a(strB));
        }
        String strC = f0.c();
        if (strC != null) {
            aVarA.a("X-VUNGLE-APP-VERSION", c0.a(strC));
        }
        return new m(this.a.a(aVarA.i(u22Var).b()), this.b);
    }

    public final m c(String str, String str2, u1 u1Var) {
        str.getClass();
        str2.getClass();
        u1Var.getClass();
        try {
            v21 v21Var = c;
            y61 y61VarB = s92.b(v21Var.a(), g12.k(u1.class));
            y61VarB.getClass();
            return new m(this.a.a(a(this, str, str2, null, null, 12).i(u22.Companion.i(v21Var.b(y61VarB, u1Var), (nd1) null)).b()), this.b);
        } catch (Exception unused) {
            return null;
        }
    }

    public final m b(String str, String str2, u1 u1Var) {
        str.getClass();
        str2.getClass();
        u1Var.getClass();
        try {
            v21 v21Var = c;
            y61 y61VarB = s92.b(v21Var.a(), g12.k(u1.class));
            y61VarB.getClass();
            return new m(this.a.a(a(this, str, str2, null, null, 12).i(u22.Companion.i(v21Var.b(y61VarB, u1Var), (nd1) null)).b()), new com.vungle.ads.internal.network.converters.d(g12.k(w2.class)));
        } catch (Exception unused) {
            return null;
        }
    }

    public final m a(String str, String str2, u1 u1Var) {
        List listA;
        str.getClass();
        str2.getClass();
        u1Var.getClass();
        try {
            v21 v21Var = c;
            y61 y61VarB = s92.b(v21Var.a(), g12.k(u1.class));
            y61VarB.getClass();
            String strB = v21Var.b(y61VarB, u1Var);
            q1 q1VarC = u1Var.c();
            return new m(this.a.a(a(this, str, str2, (q1VarC == null || (listA = q1VarC.a()) == null) ? null : (String) bw.W(listA), null, 8).i(u22.Companion.i(strB, (nd1) null)).b()), new com.vungle.ads.internal.network.converters.d(g12.k(i0.class)));
        } catch (Exception unused) {
            return null;
        }
    }

    public final m a(String str, String str2, g gVar, Map map, u22 u22Var) {
        t22 t22VarB;
        str.getClass();
        str2.getClass();
        gVar.getClass();
        a aVarA = a(this, str, str2, null, map, 4);
        int iOrdinal = gVar.ordinal();
        if (iOrdinal == 0) {
            t22VarB = aVarA.c().b();
        } else {
            if (iOrdinal != 1) {
                iq3.a();
                return null;
            }
            if (u22Var == null) {
                u22Var = a.o(u22.Companion, new byte[0], (nd1) null, 0, 0, 6, (Object) null);
            }
            t22VarB = aVarA.i(u22Var).b();
        }
        return new m(this.a.a(t22VarB), this.b);
    }

    public final m a(String str, String str2, u22 u22Var) {
        str.getClass();
        str2.getClass();
        u22Var.getClass();
        a aVarA = new a().o(ex0.k.d(str2).j().a()).a("User-Agent", c0.a(str)).a("Vungle-Version", "7.1.0").a("Content-Type", CommonGatewayClient.HEADER_PROTOBUF);
        String strB = f0.b();
        if (strB != null) {
            aVarA.a("X-Vungle-App-Id", c0.a(strB));
        }
        String strC = f0.c();
        if (strC != null) {
            aVarA.a("X-VUNGLE-APP-VERSION", c0.a(strC));
        }
        return new m(this.a.a(aVarA.i(u22Var).b()), this.b);
    }

    public final m a(u22 u22Var) {
        u22Var.getClass();
        return new m(this.a.a(a(this, "debug", ex0.k.d("https://events.ads.vungle.com/rtadebugging").j().a().toString(), null, null, 12).i(u22Var).b()), this.b);
    }
}
