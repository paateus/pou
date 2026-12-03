package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.util.concurrent.NumberedThreadFactory;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zabj {
    public static final ExecutorService a = com.google.android.gms.internal.base.zat.a().a(2, new NumberedThreadFactory("GAC_Executor"), 2);

    public static ExecutorService a() {
        return a;
    }
}
