package com.unity3d.ads.core.data.model;

import defpackage.ic0;
import defpackage.jc0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AdRevenueOrigin {
    private static final /* synthetic */ ic0 $ENTRIES;
    private static final /* synthetic */ AdRevenueOrigin[] $VALUES;
    public static final AdRevenueOrigin AUTOMATIC_COLLECTION = new AdRevenueOrigin("AUTOMATIC_COLLECTION", 0);

    private static final /* synthetic */ AdRevenueOrigin[] $values() {
        return new AdRevenueOrigin[]{AUTOMATIC_COLLECTION};
    }

    static {
        AdRevenueOrigin[] adRevenueOriginArr$values = $values();
        $VALUES = adRevenueOriginArr$values;
        $ENTRIES = jc0.a(adRevenueOriginArr$values);
    }

    private AdRevenueOrigin(String str, int i) {
    }

    public static ic0 getEntries() {
        return $ENTRIES;
    }

    public static AdRevenueOrigin valueOf(String str) {
        return (AdRevenueOrigin) Enum.valueOf(AdRevenueOrigin.class, str);
    }

    public static AdRevenueOrigin[] values() {
        return (AdRevenueOrigin[]) $VALUES.clone();
    }
}
