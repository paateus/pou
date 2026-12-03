package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzbo;
import defpackage.lh4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o extends BroadcastReceiver {
    public BillingResult a;
    public boolean b = false;
    public final lh4 c;

    public o(lh4 lh4Var) {
        this.c = lh4Var;
    }

    public final BillingResult a() {
        return this.a;
    }

    public final void b() {
        this.a = null;
    }

    public final boolean c() {
        return this.b;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingReceiver", "Null intent!");
            return;
        }
        com.google.android.gms.internal.play_billing.zzc.m("ProxyBillingReceiver", "Received intent action: ".concat(String.valueOf(intent.getAction())));
        if (!Objects.equals(intent.getAction(), "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION")) {
            if (!Objects.equals(intent.getAction(), "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION")) {
                com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingReceiver", "Unexpected broadcast action: ".concat(String.valueOf(intent.getAction())));
                return;
            }
            this.b = true;
            lh4 lh4Var = this.c;
            if (lh4Var != null) {
                lh4Var.e(intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        if (!intent.hasExtra("RESPONSE_CODE")) {
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingReceiver", "Missing RESPONSE_CODE in intent.");
            lh4 lh4Var2 = this.c;
            if (lh4Var2 != null) {
                lh4Var2.i(null, intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(intent.getIntExtra("RESPONSE_CODE", 0));
        builderNewBuilder.setDebugMessage(zzbo.c(intent.getStringExtra("DEBUG_MESSAGE")));
        BillingResult billingResultBuild = builderNewBuilder.build();
        this.a = billingResultBuild;
        lh4 lh4Var3 = this.c;
        if (lh4Var3 != null) {
            lh4Var3.i(billingResultBuild, intent.getLongExtra("billingClientTransactionId", 0L));
        }
    }
}
