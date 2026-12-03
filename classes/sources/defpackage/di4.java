package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import com.android.billingclient.api.DeveloperProvidedBillingListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.UserChoiceBillingListener;
import com.android.billingclient.api.zzdu;
import com.google.android.gms.internal.play_billing.zzcf;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class di4 {
    public final Context a;
    public final PurchasesUpdatedListener b;
    public final UserChoiceBillingListener c;
    public final DeveloperProvidedBillingListener d;
    public final lh4 e;
    public boolean h;
    public zzcf i = zzcf.q();
    public final ci4 f = new ci4(this, true);
    public final ci4 g = new ci4(this, false);

    public di4(Context context, PurchasesUpdatedListener purchasesUpdatedListener, zzdu zzduVar, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, lh4 lh4Var) {
        this.a = context;
        this.b = purchasesUpdatedListener;
        this.c = userChoiceBillingListener;
        this.d = developerProvidedBillingListener;
        this.e = lh4Var;
    }

    public final DeveloperProvidedBillingListener c() {
        return this.d;
    }

    public final PurchasesUpdatedListener e() {
        return this.b;
    }

    public final void h() {
        ci4 ci4Var = this.f;
        Context context = this.a;
        ci4Var.c(context);
        this.g.c(context);
    }

    public final void i(boolean z) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.h = z;
        ci4 ci4Var = this.g;
        Context context = this.a;
        ci4Var.a(context, intentFilter2);
        boolean z2 = this.h;
        ci4 ci4Var2 = this.f;
        if (z2) {
            ci4Var2.b(context, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST");
        } else {
            ci4Var2.a(context, intentFilter);
        }
    }

    public final void j(zzcf zzcfVar) {
        this.i = zzcfVar;
    }
}
