package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.util.Log;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.location.LocationStatusCodes;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzax extends zzaj {
    public BaseImplementation.ResultHolder a;

    public zzax(BaseImplementation.ResultHolder resultHolder) {
        this.a = resultHolder;
    }

    @Override // com.google.android.gms.internal.location.zzak
    public final void C(int i, String[] strArr) {
        J1(i);
    }

    @Override // com.google.android.gms.internal.location.zzak
    public final void I1(int i, String[] strArr) {
        Log.wtf("LocationClientImpl", "Unexpected call to onAddGeofencesResult", new Exception());
    }

    public final void J1(int i) {
        if (this.a == null) {
            Log.wtf("LocationClientImpl", "onRemoveGeofencesResult called multiple times", new Exception());
            return;
        }
        this.a.a(LocationStatusCodes.b(LocationStatusCodes.a(i)));
        this.a = null;
    }

    @Override // com.google.android.gms.internal.location.zzak
    public final void k1(int i, PendingIntent pendingIntent) {
        J1(i);
    }
}
