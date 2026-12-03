package com.google.android.gms.ads.mediation;

import android.location.Location;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import java.util.Date;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface MediationAdRequest {
    public static final Companion Companion = Companion.a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
        public static final int b = RequestConfiguration.TagForChildDirectedTreatment.d.d();
        public static final int c = RequestConfiguration.TagForChildDirectedTreatment.c.d();
        public static final int d = RequestConfiguration.TagForChildDirectedTreatment.b.d();

        private Companion() {
        }

        public final int getTAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE() {
            return c;
        }

        public final int getTAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE() {
            return b;
        }

        public final int getTAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED() {
            return d;
        }
    }

    Date getBirthday();

    int getGender();

    Set<String> getKeywords();

    Location getLocation();

    String getMaxAdContentRating();

    boolean isDesignedForFamilies();

    boolean isTesting();

    int taggedForChildDirectedTreatment();

    int taggedForUnderAgeTreatment();
}
