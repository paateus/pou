package com.google.android.libraries.ads.mobile.sdk.nativead;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.common.BaseSignalRequestBuilder;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class NativeSignalRequest extends SignalRequest implements NativeRequest {
    public final List o;
    public final List p;
    public final boolean q;
    public final NativeAd.NativeMediaAspectRatio r;
    public final AdChoicesPlacement s;
    public final VideoOptions t;
    public final NativeAd.SwipeGestureDirection u;
    public final boolean v;
    public final boolean w;
    public final AdSize x;
    public final List y;
    public final boolean z;

    public NativeSignalRequest(String str, String str2, LinkedHashSet linkedHashSet, String str3, LinkedHashMap linkedHashMap, Bundle bundle, HashSet hashSet, HashSet hashSet2, LinkedHashMap linkedHashMap2, String str4, String str5, List list, List list2, boolean z, NativeAd.NativeMediaAspectRatio nativeMediaAspectRatio, AdChoicesPlacement adChoicesPlacement, VideoOptions videoOptions, NativeAd.SwipeGestureDirection swipeGestureDirection, boolean z2, AdSize adSize, List list3, boolean z3) {
        super(str, str2, linkedHashSet, str3, linkedHashMap, bundle, hashSet, hashSet2, linkedHashMap2, str4, str5);
        this.o = list;
        this.p = list2;
        this.q = z;
        this.r = nativeMediaAspectRatio;
        this.s = adChoicesPlacement;
        this.t = videoOptions;
        this.u = swipeGestureDirection;
        this.v = z2;
        this.w = false;
        this.x = adSize;
        this.y = list3;
        this.z = z3;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public List a() {
        return this.y;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public List b() {
        return this.p;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public boolean c() {
        return this.q;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public NativeAd.SwipeGestureDirection e() {
        return this.u;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public VideoOptions g() {
        return this.t;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public AdSize getAdSize() {
        return this.x;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public NativeAd.NativeMediaAspectRatio getMediaAspectRatio() {
        return this.r;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public List h() {
        return this.o;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public AdChoicesPlacement i() {
        return this.s;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public boolean k() {
        return this.w;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest
    public boolean n() {
        return this.v;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public boolean p() {
        return this.z;
    }

    public /* synthetic */ NativeSignalRequest(String str, String str2, LinkedHashSet linkedHashSet, String str3, LinkedHashMap linkedHashMap, Bundle bundle, HashSet hashSet, HashSet hashSet2, LinkedHashMap linkedHashMap2, String str4, String str5, List list, List list2, boolean z, NativeAd.NativeMediaAspectRatio nativeMediaAspectRatio, AdChoicesPlacement adChoicesPlacement, VideoOptions videoOptions, NativeAd.SwipeGestureDirection swipeGestureDirection, boolean z2, AdSize adSize, List list3, boolean z3, int i) {
        this(str, str2, linkedHashSet, str3, linkedHashMap, bundle, hashSet, hashSet2, linkedHashMap2, str4, str5, list, list2, z, nativeMediaAspectRatio, adChoicesPlacement, videoOptions, swipeGestureDirection, z2, adSize, list3, z3);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder extends BaseSignalRequestBuilder<Builder> implements BannerRequest.Builder<Builder>, NativeRequest.Builder<Builder> {
        public List n;
        public List o;
        public boolean p;
        public NativeAd.NativeMediaAspectRatio q;
        public AdChoicesPlacement r;
        public VideoOptions s;
        public NativeAd.SwipeGestureDirection t;
        public boolean u;
        public AdSize v;
        public List w;
        public boolean x;

        public Builder(String str, int i) {
            super(str, null);
            this.n = tv.l();
            this.o = tv.l();
            this.q = NativeAd.NativeMediaAspectRatio.a;
            this.r = AdChoicesPlacement.c;
            this.w = tv.l();
        }

        public final Builder A(List list) {
            list.getClass();
            this.n = bw.v0(list);
            return q();
        }

        public final NativeSignalRequest w() {
            return new NativeSignalRequest(v(), d(), e(), f(), g(), h(), i(), j(), a(), l(), m(), this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, 0);
        }

        public Builder x() {
            this.p = true;
            return q();
        }

        public Builder z(AdChoicesPlacement adChoicesPlacement) {
            adChoicesPlacement.getClass();
            this.r = adChoicesPlacement;
            return q();
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public Builder q() {
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(String str) {
            this(str, 0);
            str.getClass();
        }
    }
}
