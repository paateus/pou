package com.google.android.libraries.ads.mobile.sdk.common;

import com.google.android.libraries.ads.mobile.sdk.common.Ad;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface AdLoadResult<AdT extends Ad> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Failure<AdT extends Ad> implements AdLoadResult<AdT> {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Success<AdT extends Ad> implements AdLoadResult<AdT> {
        public final Ad a;

        public final Ad a() {
            return this.a;
        }
    }
}
