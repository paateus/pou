package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.wa1;
import defpackage.xm1;
import defpackage.y93;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a = wa1.f("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        wa1.c().a(a, "Requesting diagnostics", new Throwable[0]);
        try {
            y93.d(context).b(xm1.d(DiagnosticsWorker.class));
        } catch (IllegalStateException e) {
            wa1.c().b(a, "WorkManager is not initialized", e);
        }
    }
}
