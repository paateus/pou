package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zza {
    public static zza a;

    public static zza a(Context context) {
        zza zzaVar;
        synchronized (zza.class) {
            try {
                if (a == null) {
                    zzai zzaiVar = new zzai(null);
                    zzaiVar.b((Application) context.getApplicationContext());
                    a = zzaiVar.a();
                }
                zzaVar = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzaVar;
    }

    public abstract zzj b();

    public abstract zzbq c();

    public abstract zzcr d();
}
