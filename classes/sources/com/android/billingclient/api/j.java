package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.zzbo;
import com.google.android.gms.internal.play_billing.zzjs;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j extends com.google.android.gms.internal.play_billing.zzad {
    public final WeakReference b;
    public final ResultReceiver c;

    public /* synthetic */ j(WeakReference weakReference, ResultReceiver resultReceiver, zzcm zzcmVar) {
        this.b = weakReference;
        this.c = resultReceiver;
    }

    @Override // com.google.android.gms.internal.play_billing.zzae
    public final void a(Bundle bundle) {
        if (bundle == null) {
            this.c.send(6, null);
            return;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Response bundle doesn't contain a response code");
            this.c.send(6, bundle);
            return;
        }
        int iB = com.google.android.gms.internal.play_billing.zzc.b(bundle, "BillingClient");
        if (iB != 0) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", zza.a(iB, "Unable to launch intent for billing program information dialog"));
            this.c.send(iB, bundle);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
        if (pendingIntent == null) {
            com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "User has acknowledged the billing program information dialog before.");
            this.c.send(0, bundle);
            return;
        }
        try {
            Activity activity = (Activity) this.b.get();
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivityV2.class);
                intent.putExtra("billing_program_information_dialog_result_receiver", this.c);
                intent.putExtra("billing_program_information_dialog_pending_intent", pendingIntent);
                activity.startActivity(intent);
                return;
            }
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Activity is null or unavailable, unable to launch intent for billing program information dialog.");
            Bundle bundle2 = new Bundle();
            bundle2.putInt("RESPONSE_CODE", 5);
            bundle2.putString("DEBUG_MESSAGE", "Activity is null or unavailable.");
            this.c.send(5, bundle2);
        } catch (RuntimeException e) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Runtime error while launching intent for billing program information dialog.", e);
            Bundle bundle3 = new Bundle();
            bundle3.putInt("RESPONSE_CODE", 6);
            bundle3.putString("DEBUG_MESSAGE", "An internal error occurred.");
            bundle3.putInt("INTERNAL_LOG_ERROR_REASON", zzjs.RUNTIME_EXCEPTION_WHEN_LAUNCHING_INTENT.zza());
            bundle3.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("%s: %s", e.getClass().getName(), zzbo.c(e.getMessage())));
            this.c.send(6, bundle3);
        }
    }
}
