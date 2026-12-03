package com.google.android.libraries.ads.mobile.sdk.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AgeRestrictedTreatment {
    public static final AgeRestrictedTreatment b;
    public static final AgeRestrictedTreatment c;
    public static final AgeRestrictedTreatment d;
    public static final /* synthetic */ AgeRestrictedTreatment[] e;
    public final int a;

    static {
        AgeRestrictedTreatment ageRestrictedTreatment = new AgeRestrictedTreatment("UNSPECIFIED", 0, 0);
        b = ageRestrictedTreatment;
        AgeRestrictedTreatment ageRestrictedTreatment2 = new AgeRestrictedTreatment("CHILD", 1, 1);
        c = ageRestrictedTreatment2;
        AgeRestrictedTreatment ageRestrictedTreatment3 = new AgeRestrictedTreatment("TEEN", 2, 2);
        d = ageRestrictedTreatment3;
        AgeRestrictedTreatment[] ageRestrictedTreatmentArr = {ageRestrictedTreatment, ageRestrictedTreatment2, ageRestrictedTreatment3};
        e = ageRestrictedTreatmentArr;
        jc0.a(ageRestrictedTreatmentArr);
    }

    public AgeRestrictedTreatment(String str, int i, int i2) {
        this.a = i2;
    }

    public static AgeRestrictedTreatment[] values() {
        return (AgeRestrictedTreatment[]) e.clone();
    }

    public final int d() {
        return this.a;
    }
}
