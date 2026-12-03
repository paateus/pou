package ads_mobile_sdk;

import android.location.Location;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import java.util.Date;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a72 implements NativeMediationAdRequest {
    public final Set a;
    public final boolean b;
    public final int c;
    public final int d;
    public final String e;
    public final Location f;
    public final NativeAdOptions g;

    public a72(Set set, boolean z, int i, int i2, String str, Location location, NativeAdOptions nativeAdOptions) {
        nativeAdOptions.getClass();
        this.a = set;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.e = str;
        this.f = location;
        this.g = nativeAdOptions;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: wk1 */
    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final float getAdVolume() throws wk1 {
        throw new wk1("An operation is not implemented: b/304323160 Not yet implemented");
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Date getBirthday() {
        return null;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int getGender() {
        return 0;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Set getKeywords() {
        return this.a;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Location getLocation() {
        return this.f;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final String getMaxAdContentRating() {
        return this.e;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final com.google.android.gms.ads.formats.NativeAdOptions getNativeAdOptions() {
        NativeAdOptions.Builder mediaAspectRatio = new NativeAdOptions.Builder().setAdChoicesPlacement(this.g.getAdChoicesPlacement()).setMediaAspectRatio(this.g.getMediaAspectRatio());
        int mediaAspectRatio2 = this.g.getMediaAspectRatio();
        return mediaAspectRatio.setImageOrientation(mediaAspectRatio2 != 2 ? mediaAspectRatio2 != 3 ? 0 : 1 : 2).setVideoOptions(this.g.getVideoOptions()).setReturnUrlsForImageAssets(this.g.shouldReturnUrlsForImageAssets()).setRequestMultipleImages(this.g.shouldRequestMultipleImages()).build();
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final com.google.android.gms.ads.nativead.NativeAdOptions getNativeAdRequestOptions() {
        return this.g;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: wk1 */
    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final boolean isAdMuted() throws wk1 {
        throw new wk1("An operation is not implemented: b/304323160 Not yet implemented");
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final boolean isDesignedForFamilies() {
        return false;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final boolean isTesting() {
        return this.b;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final boolean isUnifiedNativeAdRequested() {
        return true;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int taggedForChildDirectedTreatment() {
        return this.c;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int taggedForUnderAgeTreatment() {
        return this.d;
    }

    public /* synthetic */ a72(Set set, boolean z, int i, int i2, String str, com.google.android.gms.ads.nativead.NativeAdOptions nativeAdOptions) {
        this(set, z, i, i2, str, null, nativeAdOptions);
    }
}
