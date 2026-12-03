package com.google.android.gms.internal.play_billing;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class zzav extends Binder implements IInterface {
    public static zzax a;

    public zzav(String str) {
        attachInterface(this, str);
    }

    public void J1(Parcel parcel) {
        zzax zzaxVar = a;
        if (zzaxVar != null) {
            zzaxVar.zza();
            return;
        }
        int i = zzaw.a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail <= 0) {
            return;
        }
        throw new BadParcelableException("Parcel data not fully consumed, unread size: " + iDataAvail);
    }

    public final boolean K1(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i > 16777215) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        parcel.enforceInterface(getInterfaceDescriptor());
        return false;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (K1(i, parcel, parcel2, i2)) {
            return true;
        }
        zzax zzaxVar = a;
        return zzaxVar == null ? x0(i, parcel, parcel2, i2) : zzaxVar.l();
    }

    public boolean x0(int i, Parcel parcel, Parcel parcel2, int i2) {
        return false;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}
