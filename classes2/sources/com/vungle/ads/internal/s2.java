package com.vungle.ads.internal;

import com.vungle.ads.InitializationListener;
import defpackage.j03;
import defpackage.lm0;
import defpackage.t71;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class s2 extends t71 implements lm0 {
    public final /* synthetic */ t2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(t2 t2Var) {
        super(0);
        this.a = t2Var;
    }

    @Override // defpackage.lm0
    public final Object invoke() {
        Iterator it = this.a.c.iterator();
        while (it.hasNext()) {
            ((InitializationListener) it.next()).onSuccess();
        }
        this.a.c.clear();
        return j03.a;
    }
}
