package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzbo;
import com.google.android.gms.internal.play_billing.zzjj;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjn;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjq;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzju;
import com.google.android.gms.internal.play_billing.zzjz;
import defpackage.lh4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final /* synthetic */ class zzdc {
    public static final /* synthetic */ int zza = 0;

    static {
        int i = lh4.a;
    }

    public static String zza(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String str = exc.getClass().getSimpleName() + ":" + zzbo.c(exc.getMessage());
            int i = com.google.android.gms.internal.play_billing.zzc.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static zzjl zzb(zzjs zzjsVar, int i, BillingResult billingResult, String str, zzjz zzjzVar) {
        try {
            zzjq zzjqVarF = zzju.F();
            zzjqVarF.y(billingResult.getResponseCode());
            zzjqVarF.t(billingResult.getDebugMessage());
            if (billingResult.getOnPurchasesUpdatedSubResponseCode() != 0) {
                zzjqVarF.v(billingResult.getOnPurchasesUpdatedSubResponseCode());
            }
            if (zzjsVar != null) {
                zzjqVarF.x(zzjsVar);
            }
            if (str != null) {
                zzjqVarF.s(str);
            }
            zzjj zzjjVarH = zzjl.H();
            zzjjVarH.t(zzjqVarF);
            zzjjVarH.y(i);
            if (!zzjzVar.equals(zzjz.BROADCAST_ACTION_UNSPECIFIED)) {
                zzjjVarH.s(zzjzVar);
            }
            return (zzjl) zzjjVarH.j();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static zzjp zzc(int i, zzjz zzjzVar) {
        try {
            zzjn zzjnVarF = zzjp.F();
            zzjnVarF.x(i);
            if (!zzjzVar.equals(zzjz.BROADCAST_ACTION_UNSPECIFIED)) {
                zzjnVarF.s(zzjzVar);
            }
            return (zzjp) zzjnVarF.j();
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
