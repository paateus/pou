package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zzaj extends zzb implements zzak {
    public zzaj() {
        super("com.google.android.gms.location.internal.IGeofencerCallbacks");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean x0(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            I1(parcel.readInt(), parcel.createStringArray());
        } else if (i == 2) {
            C(parcel.readInt(), parcel.createStringArray());
        } else {
            if (i != 3) {
                return false;
            }
            k1(parcel.readInt(), (PendingIntent) zzc.b(parcel, PendingIntent.CREATOR));
        }
        return true;
    }
}
