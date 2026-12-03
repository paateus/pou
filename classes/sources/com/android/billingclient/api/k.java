package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k implements ServiceConnection {
    public final /* synthetic */ l a;

    public /* synthetic */ k(l lVar, zzcz zzczVar) {
        Objects.requireNonNull(lVar);
        this.a = lVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.zzc.m("BillingClientTesting", "Billing Override Service connected.");
        l lVar = this.a;
        lVar.Q = com.google.android.gms.internal.play_billing.zzaz.L1(iBinder);
        lVar.P = 2;
        lVar.h2(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.zzc.n("BillingClientTesting", "Billing Override Service disconnected.");
        l lVar = this.a;
        lVar.Q = null;
        lVar.P = 0;
    }
}
