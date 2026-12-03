package com.google.android.gms.signin.internal;

import android.os.Parcel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zad extends com.google.android.gms.internal.base.zab implements zae {
    public zad() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean J1(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 3:
                com.google.android.gms.internal.base.zac.b(parcel);
                break;
            case 4:
                com.google.android.gms.internal.base.zac.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                com.google.android.gms.internal.base.zac.b(parcel);
                break;
            case 7:
                com.google.android.gms.internal.base.zac.b(parcel);
                break;
            case 8:
                zak zakVar = (zak) com.google.android.gms.internal.base.zac.a(parcel, zak.CREATOR);
                com.google.android.gms.internal.base.zac.b(parcel);
                O(zakVar);
                break;
            case 9:
                com.google.android.gms.internal.base.zac.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
