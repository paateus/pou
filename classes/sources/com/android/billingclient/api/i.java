package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i extends com.google.android.gms.internal.play_billing.zzas {
    public final WeakReference b;
    public final ResultReceiver c;

    public /* synthetic */ i(WeakReference weakReference, ResultReceiver resultReceiver, zzcm zzcmVar) {
        this.b = weakReference;
        this.c = resultReceiver;
    }

    @Override // com.google.android.gms.internal.play_billing.zzat
    public final void a(Bundle bundle) {
        ResultReceiver resultReceiver = this.c;
        if (resultReceiver == null) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Unable to send result for in-app messaging");
            return;
        }
        if (bundle == null) {
            resultReceiver.send(0, null);
            return;
        }
        Activity activity = (Activity) this.b.get();
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("KEY_LAUNCH_INTENT");
        if (activity == null || pendingIntent == null) {
            resultReceiver.send(0, null);
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Unable to launch intent for in-app messaging");
            return;
        }
        try {
            Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
            intent.putExtra("in_app_message_result_receiver", resultReceiver);
            intent.putExtra("IN_APP_MESSAGE_INTENT", pendingIntent);
            activity.startActivity(intent);
        } catch (CancellationException e) {
            this.c.send(0, null);
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Exception caught while launching intent for in-app messaging.", e);
        }
    }
}
