package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Result;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class PendingResultUtil {
    public static final zas a = new zao();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface ResultConverter<R extends Result, T> {
        Object a(Result result);
    }
}
