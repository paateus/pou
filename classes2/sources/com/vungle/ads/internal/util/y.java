package com.vungle.ads.internal.util;

import android.os.Handler;
import android.os.Looper;
import com.vungle.ads.internal.util.y;
import defpackage.lm0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class y {
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static void a(final lm0 lm0Var) {
        lm0Var.getClass();
        if (a()) {
            lm0Var.invoke();
        } else {
            a.post(new Runnable() { // from class: td4
                @Override // java.lang.Runnable
                public final void run() {
                    y.b(lm0Var);
                }
            });
        }
    }

    public static final void b(lm0 lm0Var) {
        lm0Var.getClass();
        lm0Var.invoke();
    }

    public static boolean a() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            return false;
        }
        return mainLooper.isCurrentThread();
    }
}
