package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ApiMetadata extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiMetadata> CREATOR = zza.a();
    public static final ApiMetadata i = g().a();
    public static final ApiMetadata j;
    public final ComplianceOptions f;
    public final boolean g;
    public boolean h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public ComplianceOptions a;
        public boolean b = false;
        public boolean c;

        public ApiMetadata a() {
            ApiMetadata apiMetadata = new ApiMetadata(this.a, this.b);
            apiMetadata.h(this.c);
            return apiMetadata;
        }

        public final /* synthetic */ Builder b(boolean z) {
            this.c = z;
            return this;
        }
    }

    static {
        Builder builderG = g();
        builderG.b(true);
        j = builderG.a();
    }

    public ApiMetadata(ComplianceOptions complianceOptions, boolean z) {
        this.f = complianceOptions;
        this.g = z;
    }

    public static final ApiMetadata f() {
        return i;
    }

    public static Builder g() {
        return new Builder();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ApiMetadata)) {
            return false;
        }
        ApiMetadata apiMetadata = (ApiMetadata) obj;
        return Objects.a(this.f, apiMetadata.f) && this.h == apiMetadata.h && this.g == apiMetadata.g;
    }

    public final /* synthetic */ void h(boolean z) {
        this.h = z;
    }

    public final int hashCode() {
        return Objects.b(this.f, Boolean.valueOf(this.h), Boolean.valueOf(this.g));
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 31);
        sb.append("ApiMetadata(complianceOptions=");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        if (this.h) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.o(parcel, 1, this.f, i2, false);
        SafeParcelWriter.c(parcel, 2, this.g);
        SafeParcelWriter.b(parcel, iA);
    }
}
