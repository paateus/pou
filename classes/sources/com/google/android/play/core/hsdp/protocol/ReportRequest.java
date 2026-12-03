package com.google.android.play.core.hsdp.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ReportRequest implements Parcelable {
    public static final Parcelable.Creator<ReportRequest> CREATOR = new zzo();
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final long e;

    public /* synthetic */ ReportRequest(Parcel parcel, zzp zzpVar) {
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.a = string;
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        String string2 = parcel.readString();
        Objects.requireNonNull(string2);
        this.d = string2;
        this.e = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
        parcel.writeLong(this.e);
    }
}
