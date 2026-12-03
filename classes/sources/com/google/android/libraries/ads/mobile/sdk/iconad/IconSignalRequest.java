package com.google.android.libraries.ads.mobile.sdk.iconad;

import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.common.BaseSignalRequestBuilder;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class IconSignalRequest extends SignalRequest implements IconRequest {
    public final IconAdPlacement o;
    public final AdChoicesPlacement p;
    public final String q;
    public final boolean r;

    public boolean c() {
        return this.r;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest
    public IconAdPlacement d() {
        return this.o;
    }

    public AdChoicesPlacement i() {
        return this.p;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest
    public String o() {
        return this.q;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder extends BaseSignalRequestBuilder<Builder> implements IconRequest.Builder<Builder> {
        @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public Builder q() {
            return this;
        }
    }
}
