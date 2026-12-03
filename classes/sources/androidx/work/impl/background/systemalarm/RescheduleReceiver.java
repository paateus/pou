package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.wa1;
import defpackage.z93;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    public static final String a = wa1.f("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        wa1.c().a(a, String.format("Received intent %s", intent), new Throwable[0]);
        try {
            z93.k(context).t(goAsync());
        } catch (IllegalStateException e) {
            wa1.c().b(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
