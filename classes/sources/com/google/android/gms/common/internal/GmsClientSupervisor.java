package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class GmsClientSupervisor {
    public static final Object a = new Object();
    public static int b = 9;
    public static zzq c = null;
    public static HandlerThread d = null;
    public static Executor e = null;
    public static boolean f = false;

    public static int a() {
        return 4225;
    }

    public static GmsClientSupervisor b(Context context) {
        synchronized (a) {
            try {
                if (c == null) {
                    c = new zzq(context.getApplicationContext(), f ? c().getLooper() : context.getMainLooper(), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    public static HandlerThread c() {
        synchronized (a) {
            try {
                HandlerThread handlerThread = d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", b);
                d = handlerThread2;
                handlerThread2.start();
                return d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract ConnectionResult d(zzn zznVar, ServiceConnection serviceConnection, String str, Executor executor);

    public final void e(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z) {
        f(new zzn(str, str2, 4225, z), serviceConnection, str3);
    }

    public abstract void f(zzn zznVar, ServiceConnection serviceConnection, String str);
}
