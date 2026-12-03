package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Deprecated
/* loaded from: /content/classes.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zza();
    public final int f;
    public final long g;
    public final int h;
    public final String i;
    public final String j;
    public final String k;
    public final int l;
    public final List m;
    public final String n;
    public final long o;
    public final int p;
    public final String q;
    public final float r;
    public final long s;
    public final boolean t;

    public WakeLockEvent(int i, long j, int i2, String str, int i3, List list, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5, boolean z) {
        this.f = i;
        this.g = j;
        this.h = i2;
        this.i = str;
        this.j = str3;
        this.k = str5;
        this.l = i3;
        this.m = list;
        this.n = str2;
        this.o = j2;
        this.p = i4;
        this.q = str4;
        this.r = f;
        this.s = j3;
        this.t = z;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long f() {
        return this.g;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int g() {
        return this.h;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String h() {
        List list = this.m;
        String str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        String strJoin = list == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : TextUtils.join(",", list);
        int i = this.p;
        String str2 = this.j;
        String str3 = this.q;
        float f = this.r;
        String str4 = this.k;
        int i2 = this.l;
        String str5 = this.i;
        boolean z = this.t;
        int length = String.valueOf(str5).length() + 2 + String.valueOf(i2).length() + 1 + String.valueOf(strJoin).length() + 1 + String.valueOf(i).length();
        if (str2 == null) {
            str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        int length2 = length + 1 + str2.length() + 1;
        if (str3 == null) {
            str3 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        int length3 = length2 + str3.length() + 1 + String.valueOf(f).length() + 1;
        if (str4 != null) {
            str = str4;
        }
        StringBuilder sb = new StringBuilder(length3 + str.length() + 1 + String.valueOf(z).length());
        sb.append("\t");
        sb.append(str5);
        sb.append("\t");
        sb.append(i2);
        sb.append("\t");
        sb.append(strJoin);
        sb.append("\t");
        sb.append(i);
        sb.append("\t");
        sb.append(str2);
        sb.append("\t");
        sb.append(str3);
        sb.append("\t");
        sb.append(f);
        sb.append("\t");
        sb.append(str);
        sb.append("\t");
        sb.append(z);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f);
        SafeParcelWriter.l(parcel, 2, this.g);
        SafeParcelWriter.q(parcel, 4, this.i, false);
        SafeParcelWriter.i(parcel, 5, this.l);
        SafeParcelWriter.s(parcel, 6, this.m, false);
        SafeParcelWriter.l(parcel, 8, this.o);
        SafeParcelWriter.q(parcel, 10, this.j, false);
        SafeParcelWriter.i(parcel, 11, this.h);
        SafeParcelWriter.q(parcel, 12, this.n, false);
        SafeParcelWriter.q(parcel, 13, this.q, false);
        SafeParcelWriter.i(parcel, 14, this.p);
        SafeParcelWriter.g(parcel, 15, this.r);
        SafeParcelWriter.l(parcel, 16, this.s);
        SafeParcelWriter.q(parcel, 17, this.k, false);
        SafeParcelWriter.c(parcel, 18, this.t);
        SafeParcelWriter.b(parcel, iA);
    }
}
