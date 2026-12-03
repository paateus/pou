package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.util.concurrent.NumberedThreadFactory;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zaco {
    public static final ExecutorService a = com.google.android.gms.internal.base.zat.a().b(new NumberedThreadFactory("GAC_Transform"), 1);

    public static ExecutorService a() {
        return a;
    }
}
