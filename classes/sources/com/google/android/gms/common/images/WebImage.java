package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class WebImage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WebImage> CREATOR = new zah();
    public final int f;
    public final Uri g;
    public final int h;
    public final int i;

    public WebImage(int i, Uri uri, int i2, int i3) {
        this.f = i;
        this.g = uri;
        this.h = i2;
        this.i = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (Objects.a(this.g, webImage.g) && this.h == webImage.h && this.i == webImage.i) {
                return true;
            }
        }
        return false;
    }

    public int f() {
        return this.i;
    }

    public Uri g() {
        return this.g;
    }

    public int h() {
        return this.h;
    }

    public int hashCode() {
        return Objects.b(this.g, Integer.valueOf(this.h), Integer.valueOf(this.i));
    }

    public String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.h), Integer.valueOf(this.i), this.g.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, i2);
        SafeParcelWriter.o(parcel, 2, g(), i, false);
        SafeParcelWriter.i(parcel, 3, h());
        SafeParcelWriter.i(parcel, 4, f());
        SafeParcelWriter.b(parcel, iA);
    }
}
