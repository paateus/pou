package com.google.android.libraries.ads.mobile.sdk.banner;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseAdRequestBuilder;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class BannerAdRequest extends AdRequest implements BannerRequest {
    public final AdSize n;
    public final List o;
    public final VideoOptions p;
    public final boolean q;

    public BannerAdRequest(String str, Set set, String str2, Map map, Bundle bundle, Set set2, Set set3, Map map2, String str3, String str4, long j, AdSize adSize, List list, VideoOptions videoOptions, boolean z, boolean z2) {
        super(str, set, str2, map, bundle, set2, set3, map2, str3, str4, j, z2);
        this.n = adSize;
        this.o = list;
        this.p = videoOptions;
        this.q = z;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public List a() {
        return this.o;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public VideoOptions g() {
        return this.p;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public AdSize getAdSize() {
        return this.n;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public boolean p() {
        return this.q;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder extends BaseAdRequestBuilder<Builder> implements BannerRequest.Builder<Builder> {
        public final AdSize m;
        public final List n;
        public VideoOptions o;
        public boolean p;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(String str, AdSize adSize) {
            this(str, adSize, sv.e(adSize));
            str.getClass();
            adSize.getClass();
        }

        public final BannerAdRequest v() {
            String strD = d();
            if (strD != null) {
                return new BannerAdRequest(strD, e(), f(), g(), h(), i(), j(), a(), l(), m(), k(), this.m, this.n, this.o, this.p, n(), 0);
            }
            kn.a("Ad unit ID cannot be null.");
            return null;
        }

        public Builder x(VideoOptions videoOptions) {
            videoOptions.getClass();
            this.o = videoOptions;
            return q();
        }

        public Builder(String str, AdSize adSize, List list) {
            super(str);
            this.m = adSize;
            this.n = list;
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public Builder q() {
            return this;
        }
    }

    public /* synthetic */ BannerAdRequest(String str, Set set, String str2, Map map, Bundle bundle, Set set2, Set set3, Map map2, String str3, String str4, long j, AdSize adSize, List list, VideoOptions videoOptions, boolean z, boolean z2, int i) {
        this(str, set, str2, map, bundle, set2, set3, map2, str3, str4, j, adSize, list, videoOptions, z, z2);
    }
}
