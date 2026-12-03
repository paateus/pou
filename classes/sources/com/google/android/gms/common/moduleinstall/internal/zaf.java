package com.google.android.gms.common.moduleinstall.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zaf extends com.google.android.gms.internal.base.zaa implements IInterface {
    public zaf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void M1(zae zaeVar, ApiFeatureRequest apiFeatureRequest) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.base.zac.d(parcelX0, zaeVar);
        com.google.android.gms.internal.base.zac.c(parcelX0, apiFeatureRequest);
        K1(1, parcelX0);
    }

    public final void N1(zae zaeVar, ApiFeatureRequest apiFeatureRequest) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.base.zac.d(parcelX0, zaeVar);
        com.google.android.gms.internal.base.zac.c(parcelX0, apiFeatureRequest);
        K1(3, parcelX0);
    }

    public final void O1(zae zaeVar, ApiFeatureRequest apiFeatureRequest, zah zahVar) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.base.zac.d(parcelX0, zaeVar);
        com.google.android.gms.internal.base.zac.c(parcelX0, apiFeatureRequest);
        com.google.android.gms.internal.base.zac.d(parcelX0, zahVar);
        K1(2, parcelX0);
    }

    public final void P1(IStatusCallback iStatusCallback, ApiFeatureRequest apiFeatureRequest) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.base.zac.d(parcelX0, iStatusCallback);
        com.google.android.gms.internal.base.zac.c(parcelX0, apiFeatureRequest);
        K1(4, parcelX0);
    }

    public final void Q1(IStatusCallback iStatusCallback, zah zahVar) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.base.zac.d(parcelX0, iStatusCallback);
        com.google.android.gms.internal.base.zac.d(parcelX0, zahVar);
        K1(6, parcelX0);
    }
}
