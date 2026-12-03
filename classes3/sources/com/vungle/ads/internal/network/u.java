package com.vungle.ads.internal.network;

import defpackage.bm1;
import defpackage.h32;
import defpackage.pn;
import defpackage.t22;
import defpackage.tq0;
import defpackage.tz0;
import defpackage.u22;
import defpackage.wn;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class u implements tz0 {
    @Override // defpackage.tz0
    public final h32 intercept(tz0.a aVar) {
        aVar.getClass();
        t22 t22VarB = aVar.b();
        u22 u22VarA = t22VarB.a();
        if (u22VarA == null || t22VarB.d("Content-Encoding") != null) {
            return aVar.a(t22VarB);
        }
        t22.a aVarF = t22VarB.i().f("Content-Encoding", "gzip");
        String strH = t22VarB.h();
        pn pnVar = new pn();
        wn wnVarC = bm1.c(new tq0(pnVar));
        u22VarA.writeTo(wnVarC);
        wnVarC.close();
        return aVar.a(aVarF.h(strH, new t(u22VarA, pnVar)).b());
    }
}
