package com.google.android.libraries.ads.mobile.sdk.common;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.libraries.ads.mobile.sdk.common.BaseSignalRequestBuilder;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@KeepForSdk
/* loaded from: /content/classes.dex */
public abstract class BaseSignalRequestBuilder<T extends BaseSignalRequestBuilder<T>> extends BaseRequestBuilder<T> {
    public final String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSignalRequestBuilder(String str, String str2) {
        super(str2);
        str.getClass();
        this.m = str;
    }

    public final String v() {
        return this.m;
    }
}
