package com.fyber.inneractive.sdk.web;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d0 extends BroadcastReceiver {
    public Context a;
    public int b = -1;
    public final /* synthetic */ h0 c;

    public d0(h0 h0Var) {
        this.c = h0Var;
    }

    public final void a() {
        try {
            h0 h0Var = this.c;
            h0Var.getClass();
            IAlog.a("%sunregister screen broadcast receiver called", IAlog.a(h0Var));
            if (this.a != null) {
                h0 h0Var2 = this.c;
                h0Var2.getClass();
                IAlog.a("%sunregistering broadcast receiver", IAlog.a(h0Var2));
                this.a.unregisterReceiver(this);
                this.a = null;
            }
        } catch (Throwable th) {
            IAlog.f("IAmraidWebViewControllerBase: OrientationBroadcastReceiver: unregister: exception: %s", th.toString());
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int iA;
        if (this.a == null || !"android.intent.action.CONFIGURATION_CHANGED".equals(intent.getAction()) || (iA = com.fyber.inneractive.sdk.util.o.a()) == this.b) {
            return;
        }
        this.b = iA;
        h0 h0Var = this.c;
        m mVar = h0Var.b;
        if (mVar != null) {
            mVar.getViewTreeObserver().removeOnPreDrawListener(h0Var.n0);
            h0Var.b.getViewTreeObserver().addOnPreDrawListener(h0Var.n0);
        }
    }
}
