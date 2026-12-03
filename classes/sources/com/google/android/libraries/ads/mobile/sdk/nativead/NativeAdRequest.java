package com.google.android.libraries.ads.mobile.sdk.nativead;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseAdRequestBuilder;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class NativeAdRequest extends AdRequest implements BannerRequest, NativeRequest {
    public final List n;
    public final List o;
    public final boolean p;
    public final NativeAd.NativeMediaAspectRatio q;
    public final AdChoicesPlacement r;
    public final VideoOptions s;
    public final NativeAd.SwipeGestureDirection t;
    public final boolean u;
    public final boolean v;
    public final AdSize w;
    public final List x;
    public final boolean y;
    public final boolean z;

    public NativeAdRequest(String str, Set set, String str2, Map map, Bundle bundle, Set set2, Set set3, Map map2, String str3, String str4, long j, List list, List list2, boolean z, NativeAd.NativeMediaAspectRatio nativeMediaAspectRatio, AdChoicesPlacement adChoicesPlacement, VideoOptions videoOptions, NativeAd.SwipeGestureDirection swipeGestureDirection, boolean z2, boolean z3, AdSize adSize, List list3, boolean z4, boolean z5, boolean z6) {
        super(str, set, str2, map, bundle, set2, set3, map2, str3, str4, j, z5);
        this.n = list;
        this.o = list2;
        this.p = z;
        this.q = nativeMediaAspectRatio;
        this.r = adChoicesPlacement;
        this.s = videoOptions;
        this.t = swipeGestureDirection;
        this.u = z2;
        this.v = z3;
        this.w = adSize;
        this.x = list3;
        this.y = z4;
        this.z = z6;
    }

    public final boolean D() {
        return this.z;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public List a() {
        return this.x;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public List b() {
        return this.o;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public boolean c() {
        return this.p;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public NativeAd.SwipeGestureDirection e() {
        return this.t;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public VideoOptions g() {
        return this.s;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public AdSize getAdSize() {
        return this.w;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public NativeAd.NativeMediaAspectRatio getMediaAspectRatio() {
        return this.q;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public List h() {
        return this.n;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public AdChoicesPlacement i() {
        return this.r;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public final boolean k() {
        return this.v;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public boolean n() {
        return this.u;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public boolean p() {
        return this.y;
    }

    public /* synthetic */ NativeAdRequest(String str, Set set, String str2, Map map, Bundle bundle, Set set2, Set set3, Map map2, String str3, String str4, long j, List list, List list2, boolean z, NativeAd.NativeMediaAspectRatio nativeMediaAspectRatio, AdChoicesPlacement adChoicesPlacement, VideoOptions videoOptions, NativeAd.SwipeGestureDirection swipeGestureDirection, boolean z2, boolean z3, AdSize adSize, List list3, boolean z4, boolean z5, boolean z6, int i) {
        this(str, set, str2, map, bundle, set2, set3, map2, str3, str4, j, list, list2, z, nativeMediaAspectRatio, adChoicesPlacement, videoOptions, swipeGestureDirection, z2, z3, adSize, list3, z4, z5, z6);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder extends BaseAdRequestBuilder<Builder> implements BannerRequest.Builder<Builder>, NativeRequest.Builder<Builder> {
        public final List m;
        public List n;
        public boolean o;
        public NativeAd.NativeMediaAspectRatio p;
        public AdChoicesPlacement q;
        public VideoOptions r;
        public NativeAd.SwipeGestureDirection s;
        public boolean t;
        public boolean u;
        public AdSize v;
        public List w;
        public boolean x;
        public boolean y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(String str, List list) {
            super(str);
            str.getClass();
            list.getClass();
            this.m = list;
            this.n = tv.l();
            this.p = NativeAd.NativeMediaAspectRatio.a;
            this.q = AdChoicesPlacement.c;
            this.w = tv.l();
        }

        public final Builder A() {
            this.y = true;
            return q();
        }

        public Builder B(List list) {
            list.getClass();
            this.n = bw.v0(list);
            return q();
        }

        public Builder C(NativeAd.NativeMediaAspectRatio nativeMediaAspectRatio) {
            nativeMediaAspectRatio.getClass();
            this.p = nativeMediaAspectRatio;
            return q();
        }

        public Builder D(VideoOptions videoOptions) {
            videoOptions.getClass();
            this.r = videoOptions;
            return q();
        }

        public final void v(boolean z) {
            this.u = z;
            q();
        }

        public final NativeAdRequest w() {
            String strD = d();
            if (strD != null) {
                return new NativeAdRequest(strD, e(), f(), g(), h(), i(), j(), a(), l(), m(), k(), bw.v0(this.m), this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, n(), this.y, 0);
            }
            kn.a("Ad unit ID cannot be null.");
            return null;
        }

        public Builder x() {
            this.o = true;
            return q();
        }

        public Builder z(AdChoicesPlacement adChoicesPlacement) {
            adChoicesPlacement.getClass();
            this.q = adChoicesPlacement;
            return q();
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public Builder q() {
            return this;
        }
    }
}
