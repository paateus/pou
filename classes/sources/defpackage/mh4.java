package defpackage;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.zzdc;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzjz;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class mh4 {
    public static void a(zzjs zzjsVar, BillingResult billingResult, lh4 lh4Var, int i, int i2) {
        int i3 = zzdc.zza;
        lh4Var.k(zzdc.zzb(zzjsVar, i, billingResult, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), i2);
    }

    public static void b(zzjs zzjsVar, BillingResult billingResult, lh4 lh4Var, int i, int i2, String str) {
        int i3 = zzdc.zza;
        lh4Var.k(zzdc.zzb(zzjsVar, i, billingResult, str, zzjz.BROADCAST_ACTION_UNSPECIFIED), i2);
    }
}
