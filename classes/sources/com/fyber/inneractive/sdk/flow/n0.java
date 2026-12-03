package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.x1;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n0 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ r0 b;

    public n0(r0 r0Var, long j) {
        this.b = r0Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0 r0Var = this.b;
        if (r0Var.x) {
            r0Var.y = true;
            IAlog.a("%sclose flow paused by an overlay. Deferring close button", IAlog.a(r0Var));
            return;
        }
        boolean zI = r0Var.I();
        r0 r0Var2 = this.b;
        if (zI) {
            r0Var2.n = new m0(this);
            long jA = r0Var2.a(this.a);
            r0 r0Var3 = this.b;
            r0Var3.getClass();
            x1 x1Var = new x1(TimeUnit.MILLISECONDS, jA);
            r0Var3.o = x1Var;
            x1Var.e = new q0(r0Var3);
            x1Var.d = false;
            x1Var.c.sendEmptyMessage(1932593528);
            r0 r0Var4 = this.b;
            r0Var4.getClass();
            IAlog.a("%sad contains custom close. Will show transparent x in %d", IAlog.a(r0Var4), Long.valueOf(jA));
            this.b.l = null;
        } else {
            r0Var2.getClass();
            IAlog.a("%sad does not contain custom close. Showing close button", IAlog.a(r0Var2));
            this.b.e(false);
        }
        Runnable runnable = this.b.l;
        if (runnable != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnable);
            this.b.l = null;
        }
    }
}
