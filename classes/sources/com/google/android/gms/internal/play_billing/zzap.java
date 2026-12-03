package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.android.vending.billing.IInAppBillingService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzap extends zzau implements zzar {
    public zzap(IBinder iBinder) {
        super(iBinder, IInAppBillingService.DESCRIPTOR);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle B0(int i, String str, String str2, String str3) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(3);
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        parcelX0.writeString(str3);
        Parcel parcelJ1 = J1(4, parcelX0);
        Bundle bundle = (Bundle) zzaw.a(parcelJ1, Bundle.CREATOR);
        parcelJ1.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void E0(int i, String str, Bundle bundle, zzx zzxVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(21);
        parcelX0.writeString(str);
        zzaw.b(parcelX0, bundle);
        zzaw.c(parcelX0, zzxVar);
        L1(1501, parcelX0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle E1(int i, String str, String str2, Bundle bundle) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(9);
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        zzaw.b(parcelX0, bundle);
        Parcel parcelJ1 = J1(902, parcelX0);
        Bundle bundle2 = (Bundle) zzaw.a(parcelJ1, Bundle.CREATOR);
        parcelJ1.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void I0(int i, String str, Bundle bundle, zzae zzaeVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(i);
        parcelX0.writeString(str);
        zzaw.b(parcelX0, bundle);
        zzaw.c(parcelX0, zzaeVar);
        L1(1601, parcelX0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void L(int i, String str, Bundle bundle, zzag zzagVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(18);
        parcelX0.writeString(str);
        zzaw.b(parcelX0, bundle);
        zzaw.c(parcelX0, zzagVar);
        K1(1301, parcelX0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void M(int i, String str, Bundle bundle, zzat zzatVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(12);
        parcelX0.writeString(str);
        zzaw.b(parcelX0, bundle);
        zzaw.c(parcelX0, zzatVar);
        K1(1201, parcelX0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void R(int i, String str, Bundle bundle, zzam zzamVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(21);
        parcelX0.writeString(str);
        zzaw.b(parcelX0, bundle);
        zzaw.c(parcelX0, zzamVar);
        L1(1401, parcelX0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void S(Bundle bundle, zzac zzacVar) {
        Parcel parcelX0 = x0();
        zzaw.b(parcelX0, bundle);
        zzaw.c(parcelX0, zzacVar);
        L1(2001, parcelX0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void S0(int i, String str, Bundle bundle, zzak zzakVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(25);
        parcelX0.writeString(str);
        zzaw.b(parcelX0, bundle);
        zzaw.c(parcelX0, zzakVar);
        L1(2101, parcelX0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void V(int i, String str, Bundle bundle, zzao zzaoVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(24);
        parcelX0.writeString(str);
        zzaw.b(parcelX0, bundle);
        zzaw.c(parcelX0, zzaoVar);
        L1(1701, parcelX0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle V0(int i, String str, String str2, String str3, String str4, Bundle bundle) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(i);
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        parcelX0.writeString(str3);
        parcelX0.writeString(null);
        zzaw.b(parcelX0, bundle);
        Parcel parcelJ1 = J1(8, parcelX0);
        Bundle bundle2 = (Bundle) zzaw.a(parcelJ1, Bundle.CREATOR);
        parcelJ1.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final int j(int i, String str, String str2) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(3);
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        Parcel parcelJ1 = J1(5, parcelX0);
        int i2 = parcelJ1.readInt();
        parcelJ1.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle j1(int i, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(i);
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        parcelX0.writeString(str3);
        zzaw.b(parcelX0, bundle);
        Parcel parcelJ1 = J1(11, parcelX0);
        Bundle bundle2 = (Bundle) zzaw.a(parcelJ1, Bundle.CREATOR);
        parcelJ1.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle m0(int i, String str, String str2, String str3, String str4) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(3);
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        parcelX0.writeString(str3);
        parcelX0.writeString(null);
        Parcel parcelJ1 = J1(3, parcelX0);
        Bundle bundle = (Bundle) zzaw.a(parcelJ1, Bundle.CREATOR);
        parcelJ1.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle n(int i, String str, String str2, Bundle bundle) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(9);
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        zzaw.b(parcelX0, bundle);
        Parcel parcelJ1 = J1(12, parcelX0);
        Bundle bundle2 = (Bundle) zzaw.a(parcelJ1, Bundle.CREATOR);
        parcelJ1.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final int n1(int i, String str, String str2, Bundle bundle) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(i);
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        zzaw.b(parcelX0, bundle);
        Parcel parcelJ1 = J1(10, parcelX0);
        int i2 = parcelJ1.readInt();
        parcelJ1.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void o0(int i, String str, Bundle bundle, zzz zzzVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(22);
        parcelX0.writeString(str);
        zzaw.b(parcelX0, bundle);
        zzaw.c(parcelX0, zzzVar);
        L1(1801, parcelX0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle r1(int i, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(i);
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        zzaw.b(parcelX0, bundle);
        zzaw.b(parcelX0, bundle2);
        Parcel parcelJ1 = J1(901, parcelX0);
        Bundle bundle3 = (Bundle) zzaw.a(parcelJ1, Bundle.CREATOR);
        parcelJ1.recycle();
        return bundle3;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final int t0(int i, String str, String str2) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(i);
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        Parcel parcelJ1 = J1(1, parcelX0);
        int i2 = parcelJ1.readInt();
        parcelJ1.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void u0(int i, String str, Bundle bundle, zzai zzaiVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(i);
        parcelX0.writeString(str);
        zzaw.b(parcelX0, bundle);
        zzaw.c(parcelX0, zzaiVar);
        L1(1901, parcelX0);
    }
}
