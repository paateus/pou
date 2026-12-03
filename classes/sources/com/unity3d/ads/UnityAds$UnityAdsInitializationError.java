package com.unity3d.ads;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class UnityAds$UnityAdsInitializationError {
    private static final /* synthetic */ ic0 $ENTRIES;
    private static final /* synthetic */ UnityAds$UnityAdsInitializationError[] $VALUES;
    public static final UnityAds$UnityAdsInitializationError INTERNAL_ERROR = new UnityAds$UnityAdsInitializationError("INTERNAL_ERROR", 0);
    public static final UnityAds$UnityAdsInitializationError INVALID_ARGUMENT = new UnityAds$UnityAdsInitializationError("INVALID_ARGUMENT", 1);
    public static final UnityAds$UnityAdsInitializationError AD_BLOCKER_DETECTED = new UnityAds$UnityAdsInitializationError("AD_BLOCKER_DETECTED", 2);

    private static final /* synthetic */ UnityAds$UnityAdsInitializationError[] $values() {
        return new UnityAds$UnityAdsInitializationError[]{INTERNAL_ERROR, INVALID_ARGUMENT, AD_BLOCKER_DETECTED};
    }

    static {
        UnityAds$UnityAdsInitializationError[] unityAds$UnityAdsInitializationErrorArr$values = $values();
        $VALUES = unityAds$UnityAdsInitializationErrorArr$values;
        $ENTRIES = jc0.a(unityAds$UnityAdsInitializationErrorArr$values);
    }

    private UnityAds$UnityAdsInitializationError(String str, int i) {
    }

    public static ic0 getEntries() {
        return $ENTRIES;
    }

    public static UnityAds$UnityAdsInitializationError valueOf(String str) {
        return (UnityAds$UnityAdsInitializationError) Enum.valueOf(UnityAds$UnityAdsInitializationError.class, str);
    }

    public static UnityAds$UnityAdsInitializationError[] values() {
        return (UnityAds$UnityAdsInitializationError[]) $VALUES.clone();
    }
}
