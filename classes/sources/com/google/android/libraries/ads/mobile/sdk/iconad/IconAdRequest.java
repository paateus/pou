package com.google.android.libraries.ads.mobile.sdk.iconad;

import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseAdRequestBuilder;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class IconAdRequest extends AdRequest implements IconRequest {
    public final IconAdPlacement n;
    public final AdChoicesPlacement o;
    public final String p;
    public final boolean q;
    public final boolean r;
    public final Set s;

    public final boolean D() {
        return this.r;
    }

    public final Set E() {
        return this.s;
    }

    public boolean c() {
        return this.q;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest
    public IconAdPlacement d() {
        return this.n;
    }

    public AdChoicesPlacement i() {
        return this.o;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest
    public String o() {
        return this.p;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder extends BaseAdRequestBuilder<Builder> implements IconRequest.Builder<Builder> {
        public static final Companion m = new Companion(0);

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            private Companion() {
            }
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public Builder q() {
            return this;
        }
    }
}
