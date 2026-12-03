package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import com.google.android.gms.ads.nativead.NativeAdOptions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class MediationNativeAdConfiguration extends MediationAdConfiguration {
    public final Context k;
    public final String l;
    public final Bundle m;
    public final Bundle n;
    public final boolean o;
    public final Location p;
    public final int q;
    public final int r;
    public final String s;
    public final String t;
    public final NativeAdOptions u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediationNativeAdConfiguration(Context context, String str, Bundle bundle, Bundle bundle2, boolean z, Location location, int i, int i2, String str2, String str3, NativeAdOptions nativeAdOptions) {
        super(context, str, bundle, bundle2, z, location, i, i2, str2, str3);
        context.getClass();
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        str3.getClass();
        this.k = context;
        this.l = str;
        this.m = bundle;
        this.n = bundle2;
        this.o = z;
        this.p = location;
        this.q = i;
        this.r = i2;
        this.s = str2;
        this.t = str3;
        this.u = nativeAdOptions;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public String getBidResponse() {
        return this.l;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public Context getContext() {
        return this.k;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public Location getLocation() {
        return this.p;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public String getMaxAdContentRating() {
        return this.s;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public Bundle getMediationExtras() {
        return this.n;
    }

    public final NativeAdOptions getNativeAdOptions() {
        return this.u;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public Bundle getServerParameters() {
        return this.m;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public int getTaggedForChildDirectedTreatment() {
        return this.q;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public int getTaggedForUnderAgeTreatment() {
        return this.r;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public String getWatermark() {
        return this.t;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public boolean isTesting() {
        return this.o;
    }
}
