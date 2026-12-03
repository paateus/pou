package com.google.android.gms.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final /* synthetic */ class zzd implements RemoteCall {
    public final ActivityRecognitionClient a;
    public final PendingIntent b;
    public final SleepSegmentRequest c;

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ActivityRecognitionClient activityRecognitionClient = this.a;
        ((com.google.android.gms.internal.location.zzam) ((com.google.android.gms.internal.location.zzaz) obj).getService()).C1(this.b, this.c, new zzi(activityRecognitionClient, (TaskCompletionSource) obj2));
    }
}
