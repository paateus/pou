package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new zae();
    public final int f;
    public final int g;
    public final Long h;
    public final Long i;
    public final int j;
    public final ProgressInfo k;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.CLASS)
    public @interface InstallState {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ProgressInfo {
        public final long a;
        public final long b;

        public ProgressInfo(long j, long j2) {
            Preconditions.k(j2);
            this.a = j;
            this.b = j2;
        }
    }

    public ModuleInstallStatusUpdate(int i, int i2, Long l, Long l2, int i3) {
        this.f = i;
        this.g = i2;
        this.h = l;
        this.i = l2;
        this.j = i3;
        this.k = (l == null || l2 == null || l2.longValue() == 0) ? null : new ProgressInfo(l.longValue(), l2.longValue());
    }

    public int f() {
        return this.j;
    }

    public int g() {
        return this.g;
    }

    public int h() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, h());
        SafeParcelWriter.i(parcel, 2, g());
        SafeParcelWriter.m(parcel, 3, this.h, false);
        SafeParcelWriter.m(parcel, 4, this.i, false);
        SafeParcelWriter.i(parcel, 5, f());
        SafeParcelWriter.b(parcel, iA);
    }
}
