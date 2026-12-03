package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class DataBufferSafeParcelable<T extends SafeParcelable> extends AbstractDataBuffer<T> {
    public static final String[] c = {"data"};
    public final Parcelable.Creator b;

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public SafeParcelable get(int i) {
        DataHolder dataHolder = (DataHolder) Preconditions.i(this.a);
        byte[] bArrB = dataHolder.b("data", i, dataHolder.j(i));
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArrB, 0, bArrB.length);
        parcelObtain.setDataPosition(0);
        SafeParcelable safeParcelable = (SafeParcelable) this.b.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return safeParcelable;
    }
}
