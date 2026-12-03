package com.google.android.libraries.ads.mobile.sdk.common;

import android.os.Bundle;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class AdRequest extends BaseRequest {
    public final String m;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class Companion {
            public static final /* synthetic */ Companion a = new Companion();

            private Companion() {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRequest(String str, Set set, String str2, Map map, Bundle bundle, Set set2, Set set3, Map map2, String str3, String str4, long j, boolean z) {
        super(str, set, str2, map, bundle, set2, set3, map2, str3, str4, j, z);
        str.getClass();
        set.getClass();
        map.getClass();
        bundle.getClass();
        set2.getClass();
        set3.getClass();
        map2.getClass();
        this.m = str;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequest
    public String s() {
        return this.m;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder extends BaseAdRequestBuilder<Builder> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(String str) {
            super(str);
            str.getClass();
        }

        public final AdRequest v() {
            String strD = d();
            if (strD != null) {
                return new AdRequest(strD, e(), f(), g(), h(), i(), j(), a(), l(), m(), k(), n());
            }
            kn.a("Ad unit ID cannot be null.");
            return null;
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public Builder q() {
            return this;
        }
    }
}
