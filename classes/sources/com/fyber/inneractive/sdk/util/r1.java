package com.fyber.inneractive.sdk.util;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r1 implements Runnable {
    public final /* synthetic */ u1 a;

    public r1(u1 u1Var) {
        this.a = u1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u1 u1Var = this.a;
        u1Var.getClass();
        r.a.execute(new t1(u1Var));
    }
}
