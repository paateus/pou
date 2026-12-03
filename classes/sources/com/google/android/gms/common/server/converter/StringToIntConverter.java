package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.FieldConverter<String, Integer> {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new zad();
    public final int f;
    public final HashMap g;
    public final SparseArray h;

    public StringToIntConverter(int i, ArrayList arrayList) {
        this.f = i;
        this.g = new HashMap();
        this.h = new SparseArray();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zac zacVar = (zac) arrayList.get(i2);
            b(zacVar.g, zacVar.h);
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        String str = (String) this.h.get(((Integer) obj).intValue());
        return (str == null && this.g.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    public StringToIntConverter b(String str, int i) {
        this.g.put(str, Integer.valueOf(i));
        this.h.put(i, str);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, i2);
        ArrayList arrayList = new ArrayList();
        for (String str : this.g.keySet()) {
            arrayList.add(new zac(str, ((Integer) this.g.get(str)).intValue()));
        }
        SafeParcelWriter.u(parcel, 2, arrayList, false);
        SafeParcelWriter.b(parcel, iA);
    }

    public StringToIntConverter() {
        this.f = 1;
        this.g = new HashMap();
        this.h = new SparseArray();
    }
}
