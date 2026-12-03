package com.unity3d.services.core.network.model;

import defpackage.ic0;
import defpackage.jc0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class BodyType {
    private static final /* synthetic */ ic0 $ENTRIES;
    private static final /* synthetic */ BodyType[] $VALUES;
    public static final BodyType UNKNOWN = new BodyType("UNKNOWN", 0);
    public static final BodyType STRING = new BodyType("STRING", 1);

    private static final /* synthetic */ BodyType[] $values() {
        return new BodyType[]{UNKNOWN, STRING};
    }

    static {
        BodyType[] bodyTypeArr$values = $values();
        $VALUES = bodyTypeArr$values;
        $ENTRIES = jc0.a(bodyTypeArr$values);
    }

    private BodyType(String str, int i) {
    }

    public static ic0 getEntries() {
        return $ENTRIES;
    }

    public static BodyType valueOf(String str) {
        return (BodyType) Enum.valueOf(BodyType.class, str);
    }

    public static BodyType[] values() {
        return (BodyType[]) $VALUES.clone();
    }
}
