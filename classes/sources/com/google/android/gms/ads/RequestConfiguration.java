package com.google.android.gms.ads;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class RequestConfiguration {
    public static final Companion Companion = new Companion(0);
    public static final String MAX_AD_CONTENT_RATING_G = "G";
    public static final String MAX_AD_CONTENT_RATING_MA = "MA";
    public static final String MAX_AD_CONTENT_RATING_PG = "PG";
    public static final String MAX_AD_CONTENT_RATING_T = "T";
    public static final String MAX_AD_CONTENT_RATING_UNSPECIFIED = "";
    public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE = 0;
    public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE = 1;
    public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED = -1;
    public static final int TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE = 0;
    public static final int TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE = 1;
    public static final int TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED = -1;
    public final int a;
    public final int b;
    public final String c;
    public final List d;
    public final AgeRestrictedTreatment e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface MaxAdContentRating {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface TagForChildDirectedTreatment {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface TagForUnderAgeOfConsent {
    }

    public RequestConfiguration(int i, int i2, String str, List<String> list, AgeRestrictedTreatment ageRestrictedTreatment) {
        str.getClass();
        list.getClass();
        ageRestrictedTreatment.getClass();
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = list;
        this.e = ageRestrictedTreatment;
    }

    public final AgeRestrictedTreatment getAgeRestrictedTreatment() {
        return this.e;
    }

    public final String getMaxAdContentRating() {
        return this.c;
    }

    public final int getTagForChildDirectedTreatment() {
        return this.a;
    }

    public final int getTagForUnderAgeOfConsent() {
        return this.b;
    }

    public final List<String> getTestDeviceIds() {
        return this.d;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RequestConfiguration(int i, int i2, String str, List<String> list) {
        this(i, i2, str, list, 0);
        str.getClass();
        list.getClass();
    }

    public /* synthetic */ RequestConfiguration(int i, int i2, String str, List list, int i3) {
        this(i, i2, str, (List<String>) list, AgeRestrictedTreatment.UNSPECIFIED);
    }
}
