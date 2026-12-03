package com.vungle.ads.internal.network;

import com.vungle.ads.TpatError;
import com.vungle.ads.internal.model.d3;
import com.vungle.ads.internal.network.r;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.a71;
import defpackage.g12;
import defpackage.i12;
import defpackage.j03;
import defpackage.l32;
import defpackage.n32;
import defpackage.s92;
import defpackage.u92;
import defpackage.v21;
import defpackage.vz0;
import defpackage.y61;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class r {
    public final VungleApiClient a;
    public final Executor b;
    public final com.vungle.ads.internal.signals.j c;
    public final FilePreferences d;
    public final Object e;

    public r(VungleApiClient vungleApiClient, com.vungle.ads.internal.executor.j jVar, com.vungle.ads.internal.executor.j jVar2, PathProvider pathProvider, com.vungle.ads.internal.signals.j jVar3) {
        vungleApiClient.getClass();
        jVar.getClass();
        jVar2.getClass();
        pathProvider.getClass();
        this.a = vungleApiClient;
        this.b = jVar2;
        this.c = jVar3;
        this.d = FilePreferences.d.a(jVar, pathProvider, "vngFailedTpats");
        this.e = new Object();
    }

    public static final void a(r rVar, q qVar, String str, boolean z) {
        boolean zBooleanValue;
        String str2;
        d3 d3VarA;
        rVar.getClass();
        qVar.getClass();
        str.getClass();
        rVar.getClass();
        Boolean bool = qVar.e;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            String str3 = qVar.i;
            zBooleanValue = vz0.a(str3, "checkpoint.0") || vz0.a(str3, "clickUrl") || vz0.a(str3, "impression") || vz0.a(str3, "load_ad");
        }
        int i = 0;
        while (true) {
            str2 = str;
            d3VarA = rVar.a.a(str2, qVar.b(), qVar.a(), qVar.d(), qVar.c());
            if (!zBooleanValue || d3VarA == null || !d3VarA.b() || (i = i + 1) >= qVar.e()) {
                break;
            } else {
                str = str2;
            }
        }
        if (d3VarA != null) {
            Sdk.SDKError.Reason reason = i >= qVar.e() ? Sdk.SDKError.Reason.TPAT_RETRY_FAILED : Sdk.SDKError.Reason.TPAT_ERROR;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("tpat key: ");
            sbA.append(qVar.i);
            sbA.append(", error: ");
            sbA.append(d3VarA.a);
            sbA.append(", errorIsTerminal: ");
            sbA.append(d3VarA.b);
            sbA.append(" url: ");
            sbA.append(str2);
            String string = sbA.toString();
            boolean z2 = u.a;
            t.b("TpatSender", string);
            new TpatError(reason, string).setLogEntry$vungle_ads_release(qVar.j).logErrorNoReturnValue$vungle_ads_release();
        }
        if (qVar.f()) {
            if (d3VarA == null || !d3VarA.a()) {
                if (d3VarA != null || z) {
                    synchronized (rVar.e) {
                        try {
                            Map mapA = rVar.a();
                            d dVar = (d) mapA.get(qVar.i());
                            int iA = dVar != null ? dVar.a() : 0;
                            if (d3VarA == null && iA > 0) {
                                mapA.remove(qVar.i());
                                rVar.a(mapA);
                            } else if (d3VarA != null && iA >= qVar.g()) {
                                mapA.remove(qVar.i());
                                rVar.a(mapA);
                                Sdk.SDKError.Reason reason2 = Sdk.SDKError.Reason.TPAT_RETRY_FAILED;
                                String str4 = "tpat key: " + qVar.i + ", error: " + d3VarA.a + ", errorIsTerminal: " + d3VarA.b + " url: " + str2;
                                boolean z3 = u.a;
                                t.b("TpatSender", str4);
                                new TpatError(reason2, str4).setLogEntry$vungle_ads_release(qVar.j).logErrorNoReturnValue$vungle_ads_release();
                            } else if (d3VarA != null) {
                                d dVar2 = (d) mapA.get(qVar.i());
                                mapA.put(qVar.i(), dVar2 != null ? d.a(dVar2, iA + 1) : new d(qVar.d(), qVar.b(), qVar.a(), 1, qVar.g(), qVar.h()));
                                rVar.a(mapA);
                            }
                            j03 j03Var = j03.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }

    public final void b() {
        for (Map.Entry entry : a().entrySet()) {
            String str = (String) entry.getKey();
            d dVar = (d) entry.getValue();
            p pVar = new p(str);
            pVar.g = true;
            pVar.e = Boolean.FALSE;
            pVar.c = dVar.b;
            pVar.d = dVar.c;
            pVar.h = dVar.e;
            p pVarA = pVar.a(dVar.a);
            pVarA.i = dVar.f;
            a(pVarA.a(), true);
        }
    }

    public final void a(final q qVar, final boolean z) {
        qVar.getClass();
        final String strI = qVar.i();
        strI.getClass();
        com.vungle.ads.internal.signals.j jVar = this.c;
        String strD = jVar != null ? jVar.d() : null;
        if (strD == null) {
            strD = "";
        }
        if (strD.length() > 0) {
            String strQuote = Pattern.quote("{{{session_id}}}");
            strQuote.getClass();
            strI = new i12(strQuote).g(strI, strD);
        }
        this.b.execute(new Runnable() { // from class: h54
            @Override // java.lang.Runnable
            public final void run() {
                r.a(this.a, qVar, strI, z);
            }
        });
    }

    public final Map a() {
        Object objB;
        String string = this.d.getString("FAILED_TPATS");
        if (string != null) {
            try {
                l32.a aVar = l32.b;
                v21.a aVar2 = v21.d;
                u92 u92VarA = aVar2.a();
                a71.a aVar3 = a71.c;
                y61 y61VarB = s92.b(u92VarA, g12.d(g12.m(Map.class, aVar3.a(g12.k(String.class)), aVar3.a(g12.k(d.class)))));
                y61VarB.getClass();
                objB = l32.b((Map) aVar2.c(y61VarB, string));
            } catch (Throwable th) {
                l32.a aVar4 = l32.b;
                objB = l32.b(n32.a(th));
            }
            Throwable thE = l32.e(objB);
            if (thE != null) {
                boolean z = u.a;
                t.b("TpatSender", "Failed to decode stored tpats: " + thE);
            }
            if (l32.e(objB) != null) {
                objB = new LinkedHashMap();
            }
            Map map = (Map) objB;
            if (map != null) {
                return map;
            }
        }
        return new LinkedHashMap();
    }

    public final void a(Map map) {
        Object objB;
        try {
            l32.a aVar = l32.b;
            FilePreferences filePreferences = this.d;
            v21.a aVar2 = v21.d;
            u92 u92VarA = aVar2.a();
            a71.a aVar3 = a71.c;
            y61 y61VarB = s92.b(u92VarA, g12.d(g12.m(Map.class, aVar3.a(g12.k(String.class)), aVar3.a(g12.k(d.class)))));
            y61VarB.getClass();
            filePreferences.a("FAILED_TPATS", aVar2.b(y61VarB, map)).b();
            objB = l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar4 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.e(objB) != null) {
            boolean z = u.a;
            t.b("TpatSender", "Failed to encode the about to storing tpats: " + map);
        }
    }
}
