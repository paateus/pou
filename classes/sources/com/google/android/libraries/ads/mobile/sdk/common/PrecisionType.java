package com.google.android.libraries.ads.mobile.sdk.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class PrecisionType {
    public static final PrecisionType a;
    public static final PrecisionType b;
    public static final PrecisionType c;
    public static final PrecisionType d;
    public static final /* synthetic */ PrecisionType[] e;

    static {
        PrecisionType precisionType = new PrecisionType("UNKNOWN", 0);
        a = precisionType;
        PrecisionType precisionType2 = new PrecisionType("ESTIMATED", 1);
        b = precisionType2;
        PrecisionType precisionType3 = new PrecisionType("PUBLISHER_PROVIDED", 2);
        c = precisionType3;
        PrecisionType precisionType4 = new PrecisionType("PRECISE", 3);
        d = precisionType4;
        PrecisionType[] precisionTypeArr = {precisionType, precisionType2, precisionType3, precisionType4};
        e = precisionTypeArr;
        jc0.a(precisionTypeArr);
    }

    public PrecisionType(String str, int i) {
    }

    public static PrecisionType[] values() {
        return (PrecisionType[]) e.clone();
    }
}
