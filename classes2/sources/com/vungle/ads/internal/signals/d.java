package com.vungle.ads.internal.signals;

import com.vungle.ads.internal.model.s3;
import defpackage.a71;
import defpackage.g12;
import defpackage.lm0;
import defpackage.s92;
import defpackage.t71;
import defpackage.v21;
import defpackage.y61;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class d extends t71 implements lm0 {
    public final /* synthetic */ j a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar) {
        super(0);
        this.a = jVar;
    }

    @Override // defpackage.lm0
    public final Object invoke() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("unclosedad: ");
        v21 v21Var = this.a.b;
        List listC = this.a.b().c();
        y61 y61VarB = s92.b(v21Var.a(), g12.l(List.class, a71.c.a(g12.k(s3.class))));
        y61VarB.getClass();
        sbA.append(v21Var.b(y61VarB, listC));
        return sbA.toString();
    }
}
