package com.google.android.libraries.ads.mobile.sdk.banner;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseSignalRequestBuilder;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class BannerSignalRequest extends SignalRequest implements BannerRequest {
    public final AdSize o;
    public final List p;
    public final VideoOptions q;
    public final boolean r;

    public BannerSignalRequest(String str, String str2, LinkedHashSet linkedHashSet, String str3, LinkedHashMap linkedHashMap, Bundle bundle, HashSet hashSet, HashSet hashSet2, LinkedHashMap linkedHashMap2, String str4, String str5, AdSize adSize, List list, VideoOptions videoOptions, boolean z) {
        super(str, str2, linkedHashSet, str3, linkedHashMap, bundle, hashSet, hashSet2, linkedHashMap2, str4, str5);
        this.o = adSize;
        this.p = list;
        this.q = videoOptions;
        this.r = z;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public List a() {
        return this.p;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public VideoOptions g() {
        return this.q;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public AdSize getAdSize() {
        return this.o;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest
    public boolean p() {
        return this.r;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder extends BaseSignalRequestBuilder<Builder> implements BannerRequest.Builder<Builder> {
        public AdSize n;
        public List o;
        public VideoOptions p;
        public boolean q;

        public Builder(String str, int i) {
            super(str, null);
            this.o = tv.l();
        }

        public final BannerSignalRequest w() {
            return new BannerSignalRequest(v(), d(), e(), f(), g(), h(), i(), j(), a(), l(), m(), this.n, this.o, this.p, this.q, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(String str) {
            this(str, 0);
            str.getClass();
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public Builder q() {
            return this;
        }
    }

    public /* synthetic */ BannerSignalRequest(String str, String str2, LinkedHashSet linkedHashSet, String str3, LinkedHashMap linkedHashMap, Bundle bundle, HashSet hashSet, HashSet hashSet2, LinkedHashMap linkedHashMap2, String str4, String str5, AdSize adSize, List list, VideoOptions videoOptions, boolean z, int i) {
        this(str, str2, linkedHashSet, str3, linkedHashMap, bundle, hashSet, hashSet2, linkedHashMap2, str4, str5, adSize, list, videoOptions, z);
    }
}
