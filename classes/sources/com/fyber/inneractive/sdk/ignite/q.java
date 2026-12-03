package com.fyber.inneractive.sdk.ignite;

import android.content.Context;
import defpackage.bs3;
import defpackage.fp3;
import defpackage.fq3;
import defpackage.rm3;
import defpackage.sn3;
import defpackage.zx0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q extends zx0 {
    public q(Context context, p pVar, com.fyber.inneractive.sdk.ignite.events.wrappers.a aVar, boolean z, boolean z2, boolean z3, j jVar) {
        q qVar;
        sn3 fq3Var;
        super(pVar, aVar);
        rm3 rm3Var = new rm3(context);
        if (z && z2) {
            qVar = this;
            fq3Var = new fq3(new fp3(rm3Var, jVar), true, z3, jVar, qVar);
        } else {
            qVar = this;
            fq3Var = z ? new fq3(rm3Var, false, z3, jVar, qVar) : z2 ? new fp3(rm3Var, jVar) : new bs3(rm3Var, jVar);
        }
        qVar.a = fq3Var;
    }
}
