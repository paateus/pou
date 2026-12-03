package com.fyber.inneractive.sdk.web;

import android.content.Context;
import android.content.IntentFilter;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p implements Runnable {
    public final /* synthetic */ h0 a;

    public p(h0 h0Var) {
        this.a = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h0 h0Var = this.a;
        if (h0Var.V == null) {
            try {
                IAlog.a("%sregistering orientation broadcast receiver", IAlog.a(h0Var));
                this.a.V = new d0(this.a);
                if (com.fyber.inneractive.sdk.util.o.a(this.a.b) != null) {
                    h0 h0Var2 = this.a;
                    d0 d0Var = h0Var2.V;
                    Context contextA = com.fyber.inneractive.sdk.util.o.a(h0Var2.b);
                    h0 h0Var3 = d0Var.c;
                    h0Var3.getClass();
                    IAlog.a("%sregister screen broadcast receiver", IAlog.a(h0Var3));
                    d0Var.a = contextA;
                    contextA.registerReceiver(d0Var, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"));
                }
            } catch (Exception e) {
                h0 h0Var4 = this.a;
                h0Var4.getClass();
                IAlog.f("%sfailed registering orientation broadcast recevier", IAlog.a(h0Var4));
                if (IAlog.a >= 3) {
                    e.printStackTrace();
                }
            }
        }
    }
}
