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
public final class f extends com.google.android.gms.internal.play_billing.zzah {
    public final WeakReference b;
    public final ResultReceiver c;

    public /* synthetic */ f(WeakReference weakReference, ResultReceiver resultReceiver, zzcm zzcmVar) {
        this.b = weakReference;
        this.c = resultReceiver;
    }

    @Override // com.google.android.gms.internal.play_billing.zzai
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
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", zza.a(iB, "Unable to launch intent for external offer dialog"));
            this.c.send(iB, bundle);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("EXTERNAL_PAYMENT_DIALOG_INTENT");
        if (pendingIntent == null) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "The PendingIntent for the external offer dialog is null");
            Bundle bundle2 = new Bundle();
            bundle2.putInt("RESPONSE_CODE", 6);
            bundle2.putString("DEBUG_MESSAGE", "An internal error occurred.");
            this.c.send(6, bundle2);
            return;
        }
        try {
            Activity activity = (Activity) this.b.get();
            Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivityV2.class);
            intent.putExtra("external_payment_dialog_result_receiver", this.c);
            intent.putExtra("external_payment_dialog_pending_intent", pendingIntent);
            activity.startActivity(intent);
        } catch (RuntimeException e) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Runtime error while launching intent for the external offer dialog.", e);
            Bundle bundle3 = new Bundle();
            bundle3.putInt("RESPONSE_CODE", 6);
            bundle3.putString("DEBUG_MESSAGE", "An internal error occurred.");
            bundle3.putInt("INTERNAL_LOG_ERROR_REASON", zzjs.RUNTIME_EXCEPTION_ON_LAUNCHING_EXTERNAL_PAYMENT_DIALOG_INTENT.zza());
            bundle3.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("%s: %s", e.getClass().getName(), zzbo.c(e.getMessage())));
            this.c.send(6, bundle3);
        }
    }
}
