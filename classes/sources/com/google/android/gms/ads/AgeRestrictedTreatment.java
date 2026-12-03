package com.google.android.gms.ads;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AgeRestrictedTreatment {
    public static final AgeRestrictedTreatment CHILD;
    public static final AgeRestrictedTreatment TEEN;
    public static final AgeRestrictedTreatment UNSPECIFIED;
    public static final /* synthetic */ AgeRestrictedTreatment[] b;
    public final int a;

    static {
        AgeRestrictedTreatment ageRestrictedTreatment = new AgeRestrictedTreatment("UNSPECIFIED", 0, 0);
        UNSPECIFIED = ageRestrictedTreatment;
        AgeRestrictedTreatment ageRestrictedTreatment2 = new AgeRestrictedTreatment("CHILD", 1, 1);
        CHILD = ageRestrictedTreatment2;
        AgeRestrictedTreatment ageRestrictedTreatment3 = new AgeRestrictedTreatment("TEEN", 2, 2);
        TEEN = ageRestrictedTreatment3;
        AgeRestrictedTreatment[] ageRestrictedTreatmentArr = {ageRestrictedTreatment, ageRestrictedTreatment2, ageRestrictedTreatment3};
        b = ageRestrictedTreatmentArr;
        jc0.a(ageRestrictedTreatmentArr);
    }

    public AgeRestrictedTreatment(String str, int i, int i2) {
        this.a = i2;
    }

    public static AgeRestrictedTreatment[] values() {
        return (AgeRestrictedTreatment[]) b.clone();
    }

    public final int getValue() {
        return this.a;
    }
}
