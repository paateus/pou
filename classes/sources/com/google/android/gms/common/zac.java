package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import androidx.activity.result.IntentSenderRequest;
import defpackage.c3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zac implements DialogInterface.OnClickListener {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ c3 c;
    public final /* synthetic */ GoogleApiAvailability d;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        PendingIntent pendingIntentD = this.d.d(this.a, this.b, 0);
        if (pendingIntentD == null) {
            return;
        }
        this.c.a(new IntentSenderRequest.a(pendingIntentD.getIntentSender()).a());
    }
}
