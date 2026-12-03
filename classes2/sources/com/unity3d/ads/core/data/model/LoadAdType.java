package com.unity3d.ads.core.data.model;

import defpackage.ic0;
import defpackage.jc0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class LoadAdType {
    private static final /* synthetic */ ic0 $ENTRIES;
    private static final /* synthetic */ LoadAdType[] $VALUES;
    public static final LoadAdType FULLSCREEN = new LoadAdType("FULLSCREEN", 0);
    public static final LoadAdType REWARDED_OFFERS = new LoadAdType("REWARDED_OFFERS", 1);

    private static final /* synthetic */ LoadAdType[] $values() {
        return new LoadAdType[]{FULLSCREEN, REWARDED_OFFERS};
    }

    static {
        LoadAdType[] loadAdTypeArr$values = $values();
        $VALUES = loadAdTypeArr$values;
        $ENTRIES = jc0.a(loadAdTypeArr$values);
    }

    private LoadAdType(String str, int i) {
    }

    public static ic0 getEntries() {
        return $ENTRIES;
    }

    public static LoadAdType valueOf(String str) {
        return (LoadAdType) Enum.valueOf(LoadAdType.class, str);
    }

    public static LoadAdType[] values() {
        return (LoadAdType[]) $VALUES.clone();
    }
}
