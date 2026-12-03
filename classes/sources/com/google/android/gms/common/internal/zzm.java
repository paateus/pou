package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzm implements Parcelable.Creator {
    public static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, getServiceRequest.f);
        SafeParcelWriter.i(parcel, 2, getServiceRequest.g);
        SafeParcelWriter.i(parcel, 3, getServiceRequest.h);
        SafeParcelWriter.q(parcel, 4, getServiceRequest.i, false);
        SafeParcelWriter.h(parcel, 5, getServiceRequest.j, false);
        SafeParcelWriter.t(parcel, 6, getServiceRequest.k, i, false);
        SafeParcelWriter.d(parcel, 7, getServiceRequest.l, false);
        SafeParcelWriter.o(parcel, 8, getServiceRequest.m, i, false);
        SafeParcelWriter.t(parcel, 10, getServiceRequest.n, i, false);
        SafeParcelWriter.t(parcel, 11, getServiceRequest.o, i, false);
        SafeParcelWriter.c(parcel, 12, getServiceRequest.p);
        SafeParcelWriter.i(parcel, 13, getServiceRequest.q);
        SafeParcelWriter.c(parcel, 14, getServiceRequest.r);
        SafeParcelWriter.q(parcel, 15, getServiceRequest.f(), false);
        SafeParcelWriter.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        Scope[] scopeArr = GetServiceRequest.t;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.u;
        Feature[] featureArr2 = featureArr;
        String strO = null;
        IBinder iBinderZ = null;
        Account account = null;
        String strO2 = null;
        int iA = 0;
        int iA2 = 0;
        int iA3 = 0;
        boolean zV = false;
        int iA4 = 0;
        boolean zV2 = false;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    iA = SafeParcelReader.A(parcel, iY);
                    break;
                case 2:
                    iA2 = SafeParcelReader.A(parcel, iY);
                    break;
                case 3:
                    iA3 = SafeParcelReader.A(parcel, iY);
                    break;
                case 4:
                    strO = SafeParcelReader.o(parcel, iY);
                    break;
                case 5:
                    iBinderZ = SafeParcelReader.z(parcel, iY);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.r(parcel, iY, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.f(parcel, iY);
                    break;
                case 8:
                    account = (Account) SafeParcelReader.n(parcel, iY, Account.CREATOR);
                    break;
                case 9:
                default:
                    SafeParcelReader.G(parcel, iY);
                    break;
                case 10:
                    featureArr = (Feature[]) SafeParcelReader.r(parcel, iY, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) SafeParcelReader.r(parcel, iY, Feature.CREATOR);
                    break;
                case 12:
                    zV = SafeParcelReader.v(parcel, iY);
                    break;
                case 13:
                    iA4 = SafeParcelReader.A(parcel, iY);
                    break;
                case 14:
                    zV2 = SafeParcelReader.v(parcel, iY);
                    break;
                case 15:
                    strO2 = SafeParcelReader.o(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new GetServiceRequest(iA, iA2, iA3, strO, iBinderZ, scopeArr, bundle, account, featureArr, featureArr2, zV, iA4, zV2, strO2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GetServiceRequest[i];
    }
}
