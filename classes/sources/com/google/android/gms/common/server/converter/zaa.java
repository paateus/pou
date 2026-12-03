package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new zab();
    public final int f;
    public final StringToIntConverter g;

    public zaa(StringToIntConverter stringToIntConverter) {
        this.f = 1;
        this.g = stringToIntConverter;
    }

    public static zaa b(FastJsonResponse.FieldConverter fieldConverter) {
        if (fieldConverter instanceof StringToIntConverter) {
            return new zaa((StringToIntConverter) fieldConverter);
        }
        kn.a("Unsupported safe parcelable field converter class.");
        return null;
    }

    public final FastJsonResponse.FieldConverter f() {
        StringToIntConverter stringToIntConverter = this.g;
        if (stringToIntConverter != null) {
            return stringToIntConverter;
        }
        t72.a("There was no converter wrapped in this ConverterWrapper.");
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, i2);
        SafeParcelWriter.o(parcel, 2, this.g, i, false);
        SafeParcelWriter.b(parcel, iA);
    }

    public zaa(int i, StringToIntConverter stringToIntConverter) {
        this.f = i;
        this.g = stringToIntConverter;
    }
}
