package defpackage;

import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.a;
import com.android.billingclient.api.m;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzp;
import defpackage.bh4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bh4 implements BillingClientStateListener {
    public final /* synthetic */ zzp a;
    public final /* synthetic */ a b;

    public bh4(a aVar, zzp zzpVar) {
        this.a = zzpVar;
        Objects.requireNonNull(aVar);
        this.b = aVar;
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingServiceDisconnected() {
        zzc.m("BillingClient", "Reconnection attempt failed.");
        try {
            this.a.b(m.j);
        } catch (Throwable th) {
            zzc.o("BillingClient", "Exception setting completer.", th);
        }
        a aVar = this.b;
        if (aVar.K != null) {
            aVar.A0(new Runnable() { // from class: com.android.billingclient.api.zzbt
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.zza.b.K.onBillingServiceDisconnected();
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Exception calling onBillingServiceDisconnected.", th2);
                    }
                }
            });
        }
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingSetupFinished(final BillingResult billingResult) {
        zzc.m("BillingClient", "Reconnection finished with result: " + billingResult.getResponseCode());
        try {
            this.a.b(billingResult);
        } catch (Throwable th) {
            zzc.o("BillingClient", "Exception setting completer.", th);
        }
        a aVar = this.b;
        if (aVar.K != null) {
            aVar.A0(new Runnable() { // from class: com.android.billingclient.api.zzbu
                @Override // java.lang.Runnable
                public final void run() {
                    bh4 bh4Var = this.zza;
                    try {
                        bh4Var.b.K.onBillingSetupFinished(billingResult);
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Exception calling onBillingSetupFinished.", th2);
                    }
                }
            });
        }
    }
}
