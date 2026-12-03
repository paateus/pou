package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zam extends com.google.android.gms.internal.base.zaa implements IInterface {
    public zam(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    public final IObjectWrapper M1(IObjectWrapper iObjectWrapper, zax zaxVar) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.base.zac.d(parcelX0, iObjectWrapper);
        com.google.android.gms.internal.base.zac.c(parcelX0, zaxVar);
        Parcel parcelJ1 = J1(2, parcelX0);
        IObjectWrapper iObjectWrapperJ1 = IObjectWrapper.Stub.J1(parcelJ1.readStrongBinder());
        parcelJ1.recycle();
        return iObjectWrapperJ1;
    }
}
