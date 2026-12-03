package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new zzu();
    public final String f;
    public final zzj g;
    public final boolean h;
    public final boolean i;

    public zzt(String str, IBinder iBinder, boolean z, boolean z2) {
        this.f = str;
        zzk zzkVar = null;
        if (iBinder != null) {
            try {
                IObjectWrapper iObjectWrapperH = com.google.android.gms.common.internal.zzw.J1(iBinder).h();
                byte[] bArr = iObjectWrapperH == null ? null : (byte[]) ObjectWrapper.K1(iObjectWrapperH);
                if (bArr != null) {
                    zzkVar = new zzk(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            }
        }
        this.g = zzkVar;
        this.h = z;
        this.i = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.q(parcel, 1, str, false);
        zzj zzjVar = this.g;
        if (zzjVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            zzjVar = null;
        }
        SafeParcelWriter.h(parcel, 2, zzjVar, false);
        SafeParcelWriter.c(parcel, 3, this.h);
        SafeParcelWriter.c(parcel, 4, this.i);
        SafeParcelWriter.b(parcel, iA);
    }

    public zzt(String str, zzj zzjVar, boolean z, boolean z2) {
        this.f = str;
        this.g = zzjVar;
        this.h = z;
        this.i = z2;
    }
}
