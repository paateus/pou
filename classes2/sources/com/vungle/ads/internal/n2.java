package com.vungle.ads.internal;

import android.content.Context;
import defpackage.j03;
import defpackage.nm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class n2 extends t71 implements nm0 {
    public final /* synthetic */ t2 a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(t2 t2Var, Context context) {
        super(1);
        this.a = t2Var;
        this.b = context;
    }

    @Override // defpackage.nm0
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            ConfigManager.INSTANCE.getClass();
            ConfigManager.c();
        }
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleInitializer", "Config fetch result: " + zBooleanValue);
        if (zBooleanValue && this.a.a.get()) {
            t2 t2Var = this.a;
            Context context = this.b;
            t2Var.getClass();
            t2.a(context);
        }
        return j03.a;
    }
}
