package com.fyber.inneractive.sdk.flow;

import android.content.Context;
import com.fyber.inneractive.sdk.util.h1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a0 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ h1 c;
    public final /* synthetic */ com.fyber.inneractive.sdk.util.g d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ com.fyber.inneractive.sdk.click.o f;
    public final /* synthetic */ d0 g;

    public a0(d0 d0Var, Context context, String str, h1 h1Var, com.fyber.inneractive.sdk.util.g gVar, boolean z, com.fyber.inneractive.sdk.click.o oVar) {
        this.g = d0Var;
        this.a = context;
        this.b = str;
        this.c = h1Var;
        this.d = gVar;
        this.e = z;
        this.f = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.g.a(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
