package com.google.android.libraries.ads.mobile.sdk.common;

import ads_mobile_sdk.o21;
import android.content.Context;
import defpackage.wx3;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class RequestConfiguration {
    public static final Companion h = new Companion(0);
    public final TagForChildDirectedTreatment a;
    public final TagForUnderAgeOfConsent b;
    public final MaxAdContentRating c;
    public final List d;
    public final PublisherPrivacyPersonalizationState e;
    public final AgeRestrictedTreatment f;
    public final boolean g;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public AgeRestrictedTreatment f;
        public TagForChildDirectedTreatment a = TagForChildDirectedTreatment.b;
        public TagForUnderAgeOfConsent b = TagForUnderAgeOfConsent.b;
        public MaxAdContentRating c = MaxAdContentRating.b;
        public final ArrayList d = tv.g(new String[]{"B3EEABB8EE11C2BE770B684D95219ECB"});
        public PublisherPrivacyPersonalizationState e = PublisherPrivacyPersonalizationState.b;
        public boolean g = true;

        public final /* synthetic */ Builder a(boolean z) {
            this.g = z;
            return this;
        }

        public final RequestConfiguration b() {
            return new RequestConfiguration(this.a, this.b, this.c, this.d, this.e, this.f, this.g, 0);
        }

        public final Builder c(AgeRestrictedTreatment ageRestrictedTreatment) {
            this.f = ageRestrictedTreatment;
            return this;
        }

        public final Builder d(MaxAdContentRating maxAdContentRating) {
            maxAdContentRating.getClass();
            this.c = maxAdContentRating;
            return this;
        }

        public final Builder e(PublisherPrivacyPersonalizationState publisherPrivacyPersonalizationState) {
            publisherPrivacyPersonalizationState.getClass();
            this.e = publisherPrivacyPersonalizationState;
            return this;
        }

        public final Builder f(TagForChildDirectedTreatment tagForChildDirectedTreatment) {
            tagForChildDirectedTreatment.getClass();
            this.a = tagForChildDirectedTreatment;
            return this;
        }

        public final Builder g(TagForUnderAgeOfConsent tagForUnderAgeOfConsent) {
            tagForUnderAgeOfConsent.getClass();
            this.b = tagForUnderAgeOfConsent;
            return this;
        }

        public final Builder h(List list) {
            list.getClass();
            this.d.clear();
            this.d.addAll(list);
            this.d.add("B3EEABB8EE11C2BE770B684D95219ECB");
            return this;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class MaxAdContentRating {
        public static final MaxAdContentRating b;
        public static final MaxAdContentRating c;
        public static final MaxAdContentRating d;
        public static final MaxAdContentRating e;
        public static final MaxAdContentRating f;
        public static final /* synthetic */ MaxAdContentRating[] g;
        public static final /* synthetic */ ic0 h;
        public final String a;

        static {
            MaxAdContentRating maxAdContentRating = new MaxAdContentRating(0, "MAX_AD_CONTENT_RATING_UNSPECIFIED", com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            b = maxAdContentRating;
            MaxAdContentRating maxAdContentRating2 = new MaxAdContentRating(1, "MAX_AD_CONTENT_RATING_G", com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_G);
            c = maxAdContentRating2;
            MaxAdContentRating maxAdContentRating3 = new MaxAdContentRating(2, "MAX_AD_CONTENT_RATING_PG", com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_PG);
            d = maxAdContentRating3;
            MaxAdContentRating maxAdContentRating4 = new MaxAdContentRating(3, "MAX_AD_CONTENT_RATING_T", com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_T);
            e = maxAdContentRating4;
            MaxAdContentRating maxAdContentRating5 = new MaxAdContentRating(4, "MAX_AD_CONTENT_RATING_MA", com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_MA);
            f = maxAdContentRating5;
            MaxAdContentRating[] maxAdContentRatingArr = {maxAdContentRating, maxAdContentRating2, maxAdContentRating3, maxAdContentRating4, maxAdContentRating5};
            g = maxAdContentRatingArr;
            h = jc0.a(maxAdContentRatingArr);
        }

        public MaxAdContentRating(int i, String str, String str2) {
            this.a = str2;
        }

        public static ic0 d() {
            return h;
        }

        public static MaxAdContentRating[] values() {
            return (MaxAdContentRating[]) g.clone();
        }

        public final String e() {
            return this.a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class PublisherPrivacyPersonalizationState {
        public static final PublisherPrivacyPersonalizationState b;
        public static final PublisherPrivacyPersonalizationState c;
        public static final PublisherPrivacyPersonalizationState d;
        public static final /* synthetic */ PublisherPrivacyPersonalizationState[] e;
        public static final /* synthetic */ ic0 f;
        public final int a;

        static {
            PublisherPrivacyPersonalizationState publisherPrivacyPersonalizationState = new PublisherPrivacyPersonalizationState("DEFAULT", 0, 0);
            b = publisherPrivacyPersonalizationState;
            PublisherPrivacyPersonalizationState publisherPrivacyPersonalizationState2 = new PublisherPrivacyPersonalizationState("ENABLED", 1, 1);
            c = publisherPrivacyPersonalizationState2;
            PublisherPrivacyPersonalizationState publisherPrivacyPersonalizationState3 = new PublisherPrivacyPersonalizationState("DISABLED", 2, 2);
            d = publisherPrivacyPersonalizationState3;
            PublisherPrivacyPersonalizationState[] publisherPrivacyPersonalizationStateArr = {publisherPrivacyPersonalizationState, publisherPrivacyPersonalizationState2, publisherPrivacyPersonalizationState3};
            e = publisherPrivacyPersonalizationStateArr;
            f = jc0.a(publisherPrivacyPersonalizationStateArr);
        }

        public PublisherPrivacyPersonalizationState(String str, int i, int i2) {
            this.a = i2;
        }

        public static ic0 d() {
            return f;
        }

        public static PublisherPrivacyPersonalizationState[] values() {
            return (PublisherPrivacyPersonalizationState[]) e.clone();
        }

        public final int e() {
            return this.a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class TagForChildDirectedTreatment {
        public static final TagForChildDirectedTreatment b;
        public static final TagForChildDirectedTreatment c;
        public static final TagForChildDirectedTreatment d;
        public static final /* synthetic */ TagForChildDirectedTreatment[] e;
        public final int a;

        static {
            TagForChildDirectedTreatment tagForChildDirectedTreatment = new TagForChildDirectedTreatment("TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED", 0, -1);
            b = tagForChildDirectedTreatment;
            TagForChildDirectedTreatment tagForChildDirectedTreatment2 = new TagForChildDirectedTreatment("TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE", 1, 0);
            c = tagForChildDirectedTreatment2;
            TagForChildDirectedTreatment tagForChildDirectedTreatment3 = new TagForChildDirectedTreatment("TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE", 2, 1);
            d = tagForChildDirectedTreatment3;
            TagForChildDirectedTreatment[] tagForChildDirectedTreatmentArr = {tagForChildDirectedTreatment, tagForChildDirectedTreatment2, tagForChildDirectedTreatment3};
            e = tagForChildDirectedTreatmentArr;
            jc0.a(tagForChildDirectedTreatmentArr);
        }

        public TagForChildDirectedTreatment(String str, int i, int i2) {
            this.a = i2;
        }

        public static TagForChildDirectedTreatment[] values() {
            return (TagForChildDirectedTreatment[]) e.clone();
        }

        public final int d() {
            return this.a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class TagForUnderAgeOfConsent {
        public static final TagForUnderAgeOfConsent b;
        public static final TagForUnderAgeOfConsent c;
        public static final TagForUnderAgeOfConsent d;
        public static final /* synthetic */ TagForUnderAgeOfConsent[] e;
        public final int a;

        static {
            TagForUnderAgeOfConsent tagForUnderAgeOfConsent = new TagForUnderAgeOfConsent("TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED", 0, -1);
            b = tagForUnderAgeOfConsent;
            TagForUnderAgeOfConsent tagForUnderAgeOfConsent2 = new TagForUnderAgeOfConsent("TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE", 1, 0);
            c = tagForUnderAgeOfConsent2;
            TagForUnderAgeOfConsent tagForUnderAgeOfConsent3 = new TagForUnderAgeOfConsent("TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE", 2, 1);
            d = tagForUnderAgeOfConsent3;
            TagForUnderAgeOfConsent[] tagForUnderAgeOfConsentArr = {tagForUnderAgeOfConsent, tagForUnderAgeOfConsent2, tagForUnderAgeOfConsent3};
            e = tagForUnderAgeOfConsentArr;
            jc0.a(tagForUnderAgeOfConsentArr);
        }

        public TagForUnderAgeOfConsent(String str, int i, int i2) {
            this.a = i2;
        }

        public static TagForUnderAgeOfConsent[] values() {
            return (TagForUnderAgeOfConsent[]) e.clone();
        }

        public final int d() {
            return this.a;
        }
    }

    public RequestConfiguration(TagForChildDirectedTreatment tagForChildDirectedTreatment, TagForUnderAgeOfConsent tagForUnderAgeOfConsent, MaxAdContentRating maxAdContentRating, ArrayList arrayList, PublisherPrivacyPersonalizationState publisherPrivacyPersonalizationState, AgeRestrictedTreatment ageRestrictedTreatment, boolean z) {
        this.a = tagForChildDirectedTreatment;
        this.b = tagForUnderAgeOfConsent;
        this.c = maxAdContentRating;
        this.d = arrayList;
        this.e = publisherPrivacyPersonalizationState;
        this.f = ageRestrictedTreatment;
        this.g = z;
    }

    public final /* synthetic */ boolean a() {
        return this.g;
    }

    public final Builder b() {
        return new Builder().f(this.a).g(this.b).d(this.c).e(this.e).h(this.d).c(this.f).a(this.g);
    }

    public final AgeRestrictedTreatment c() {
        AgeRestrictedTreatment ageRestrictedTreatment = this.f;
        return ageRestrictedTreatment == null ? AgeRestrictedTreatment.b : ageRestrictedTreatment;
    }

    public final AgeRestrictedTreatment d() {
        return this.f;
    }

    public final MaxAdContentRating e() {
        return this.c;
    }

    public final PublisherPrivacyPersonalizationState f() {
        return this.e;
    }

    public final TagForChildDirectedTreatment g() {
        return this.a;
    }

    public final TagForUnderAgeOfConsent h() {
        return this.b;
    }

    public final List i() {
        return this.d;
    }

    public final boolean j(Context context) {
        context.getClass();
        List list = this.d;
        wx3 wx3Var = o21.f;
        return bw.P(list, wx3.d(context));
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ RequestConfiguration(TagForChildDirectedTreatment tagForChildDirectedTreatment, TagForUnderAgeOfConsent tagForUnderAgeOfConsent, MaxAdContentRating maxAdContentRating, ArrayList arrayList, PublisherPrivacyPersonalizationState publisherPrivacyPersonalizationState, AgeRestrictedTreatment ageRestrictedTreatment, boolean z, int i) {
        this(tagForChildDirectedTreatment, tagForUnderAgeOfConsent, maxAdContentRating, arrayList, publisherPrivacyPersonalizationState, ageRestrictedTreatment, z);
    }
}
