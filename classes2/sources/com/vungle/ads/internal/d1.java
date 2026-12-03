package com.vungle.ads.internal;

import com.vungle.ads.internal.protos.Sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class d1 {
    public Sdk.SDKMetric.SDKMetricType a;
    public String b;

    public d1(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        sDKMetricType.getClass();
        this.a = sDKMetricType;
    }

    public final void a(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        sDKMetricType.getClass();
        this.a = sDKMetricType;
    }

    public final Sdk.SDKMetric.SDKMetricType b() {
        return this.a;
    }

    public final String a() {
        return this.b;
    }

    public final void a(String str) {
        this.b = str;
    }
}
