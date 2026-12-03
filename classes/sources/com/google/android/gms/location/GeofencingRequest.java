package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class GeofencingRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GeofencingRequest> CREATOR = new zzau();
    public final List f;
    public final int g;
    public final String h;
    public final String i;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public final List a = new ArrayList();
        public int b = 5;
        public String c = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public @interface InitialTrigger {
    }

    public GeofencingRequest(List list, int i, String str, String str2) {
        this.f = list;
        this.g = i;
        this.h = str;
        this.i = str2;
    }

    public int f() {
        return this.g;
    }

    public String toString() {
        return "GeofencingRequest[geofences=" + this.f + ", initialTrigger=" + this.g + ", tag=" + this.h + ", attributionTag=" + this.i + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.u(parcel, 1, this.f, false);
        SafeParcelWriter.i(parcel, 2, f());
        SafeParcelWriter.q(parcel, 3, this.h, false);
        SafeParcelWriter.q(parcel, 4, this.i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
