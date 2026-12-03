package com.google.android.gms.internal.consent_sdk;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzcz {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final Executor b = new zzcy("Google consent worker");

    public static void a() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        t72.a("Method must be call on main thread.");
    }
}
