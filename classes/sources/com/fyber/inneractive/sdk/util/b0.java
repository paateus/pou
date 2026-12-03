package com.fyber.inneractive.sdk.util;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b0 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public boolean b;
    public Context c;
    public y d;

    public static void a(b0 b0Var, Context context, Intent intent) {
        boolean zIsKeyguardLocked;
        synchronized (b0Var) {
            try {
                zIsKeyguardLocked = ((KeyguardManager) context.getSystemService("keyguard")).isKeyguardLocked();
            } catch (Exception unused) {
                IAlog.a("%sFailed to get lock screen status", IAlog.a(b0Var));
                zIsKeyguardLocked = false;
            }
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                b0Var.b = true;
            } else if (("android.intent.action.SCREEN_ON".equals(intent.getAction()) && !zIsKeyguardLocked) || "android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                b0Var.b = false;
            }
            IAlog.a("%sNew screen state is locked: %s. number of listeners: %d", IAlog.a(b0Var), Boolean.valueOf(b0Var.b), Integer.valueOf(b0Var.a.size()));
            Iterator it = b0Var.a.iterator();
            while (it.hasNext()) {
                a0 a0Var = (a0) it.next();
                boolean z = b0Var.b;
                com.fyber.inneractive.sdk.renderers.p pVar = (com.fyber.inneractive.sdk.renderers.p) a0Var;
                pVar.getClass();
                IAlog.a("%sgot onLockScreenStateChanged with: %s", IAlog.a(pVar), Boolean.valueOf(z));
                if (z) {
                    pVar.d(false);
                    com.fyber.inneractive.sdk.renderers.d dVar = pVar.y;
                    if (dVar != null && dVar.g) {
                        dVar.g = false;
                        r.b.removeCallbacks(dVar.j);
                    }
                } else {
                    pVar.N();
                    com.fyber.inneractive.sdk.renderers.d dVar2 = pVar.y;
                    if (dVar2 != null && !dVar2.h && !dVar2.g && dVar2.f != 0) {
                        dVar2.f = 0L;
                        dVar2.g = true;
                        dVar2.a();
                    }
                }
            }
        }
    }

    public static void a() {
        b0 b0Var = z.a;
        synchronized (b0Var) {
            if (b0Var.c != null) {
                IAlog.a("%sremoving screen state receiver and destroying singleton", IAlog.a(b0Var));
                try {
                    b0Var.c.unregisterReceiver(b0Var.d);
                } catch (Exception unused) {
                }
                b0Var.c = null;
                b0Var.d = null;
                b0Var.a.clear();
            }
        }
    }
}
