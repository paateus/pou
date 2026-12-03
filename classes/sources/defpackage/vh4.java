package defpackage;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzc;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class vh4 {
    public static synchronized double a(final Context context) {
        return ((Double) e(new uh4(context) { // from class: com.android.billingclient.api.zzer
            @Override // defpackage.uh4
            public final Object zza() {
                return Double.valueOf(2.0d);
            }
        }, Double.valueOf(2.0d))).doubleValue();
    }

    public static synchronized long b(final Context context) {
        return ((Long) e(new uh4(context) { // from class: com.android.billingclient.api.zzeq
            @Override // defpackage.uh4
            public final Object zza() {
                return 3L;
            }
        }, 3L)).longValue();
    }

    public static synchronized long c(final Context context) {
        return ((Long) e(new uh4(context) { // from class: com.android.billingclient.api.zzeo
            @Override // defpackage.uh4
            public final Object zza() {
                return 100L;
            }
        }, 100L)).longValue();
    }

    public static synchronized long d(final Context context) {
        return ((Long) e(new uh4(context) { // from class: com.android.billingclient.api.zzep
            @Override // defpackage.uh4
            public final Object zza() {
                return 60000L;
            }
        }, 60000L)).longValue();
    }

    public static Object e(uh4 uh4Var, Object obj) {
        try {
            return uh4Var.zza();
        } catch (Exception e) {
            zzc.n("RuntimeFlags", "Fail to get the runtime flags: ".concat(e.toString()));
            return obj;
        }
    }
}
