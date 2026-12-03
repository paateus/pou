package com.google.android.gms.common;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzo {
    public static volatile com.google.android.gms.common.internal.zzad g;
    public static Context i;
    public static final zzm a = new zzd(zzj.L1("0\u0082\u0005\u00c80\u0082\u0003\u00b0\u00a0\u0003\u0002\u0001\u0002\u0002\u0014\u007f\u00a2f\u00fa\u00a7p\u0085xb\u00b1"));
    public static final zzm b = new zze(zzj.L1("0\u0082\u0006\u00040\u0082\u0003\u00ec\u00a0\u0003\u0002\u0001\u0002\u0002\u0014Q\u00d5\u00db\u0004\u00f7X\u00e7B\u0086<"));
    public static final zzm c = new zzf(zzj.L1("0\u0082\u0005\u00c80\u0082\u0003\u00b0\u00a0\u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bs\u00f9/\u008eQ\u00ed"));
    public static final zzm d = new zzg(zzj.L1("0\u0082\u0006\u00040\u0082\u0003\u00ec\u00a0\u0003\u0002\u0001\u0002\u0002\u0014\u0003\u00a3\u00b2\u00ad\u00d7\u00e1r\u00cak\u00ec"));
    public static final zzm e = new zzh(zzj.L1("0\u0082\u0004C0\u0082\u0003+\u00a0\u0003\u0002\u0001\u0002\u0002\t\u0000\u00c2\u00e0\u0087FdJ0\u008d0"));
    public static final zzm f = new zzi(zzj.L1("0\u0082\u0004\u00a80\u0082\u0003\u0090\u00a0\u0003\u0002\u0001\u0002\u0002\t\u0000\u00d5\u0085\u00b8l}\u00d3N\u00f50"));
    public static final Object h = new Object();

    public static synchronized void a(Context context) {
        if (i != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            i = context.getApplicationContext();
        }
    }

    public static void b() {
        if (g != null) {
            return;
        }
        Preconditions.i(i);
        synchronized (h) {
            try {
                if (g == null) {
                    g = com.google.android.gms.common.internal.zzac.J1(DynamiteModule.d(i, DynamiteModule.f, "com.google.android.gms.googlecertificates").c("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ String c(boolean z, String str, zzj zzjVar) throws NoSuchAlgorithmException {
        String str2 = (z || !d(str, zzjVar, true, false).a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestA = AndroidUtilsLight.a("SHA-256");
        Preconditions.i(messageDigestA);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, Hex.a(messageDigestA.digest(zzjVar.K1())), Boolean.valueOf(z), "12451000.false");
    }

    public static zzy d(final String str, final zzj zzjVar, final boolean z, boolean z2) {
        try {
            b();
            Preconditions.i(i);
            try {
                return g.G1(new zzt(str, zzjVar, z, z2), ObjectWrapper.L1(i.getPackageManager())) ? zzy.a() : new zzx(new Callable() { // from class: com.google.android.gms.common.zzl
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return zzo.c(z, str, zzjVar);
                    }
                }, null);
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return zzy.b("module call", e2);
            }
        } catch (DynamiteModule.LoadingException e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return zzy.b("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }
}
