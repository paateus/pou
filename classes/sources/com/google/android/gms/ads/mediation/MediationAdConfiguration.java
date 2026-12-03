package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import defpackage.z74;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class MediationAdConfiguration {
    public final Context a;
    public final String b;
    public final Bundle c;
    public final Bundle d;
    public final boolean e;
    public final Location f;
    public final int g;
    public final int h;
    public final String i;
    public final String j;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface TagForChildDirectedTreatment {
        public static final Companion Companion = Companion.a;
        public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE = 0;
        public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE = 1;
        public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED = -1;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class Companion {
            public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE = 0;
            public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE = 1;
            public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED = -1;
            public static final /* synthetic */ Companion a = new Companion();

            private Companion() {
            }
        }
    }

    public MediationAdConfiguration(Context context, String str, Bundle bundle, Bundle bundle2, boolean z, Location location, int i, int i2, String str2, String str3) {
        context.getClass();
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        str3.getClass();
        this.a = context;
        this.b = str;
        this.c = bundle;
        this.d = bundle2;
        this.e = z;
        this.f = location;
        this.g = i;
        this.h = i2;
        this.i = str2;
        this.j = str3;
    }

    public String getBidResponse() {
        return this.b;
    }

    public Context getContext() {
        return this.a;
    }

    public Location getLocation() {
        return this.f;
    }

    public String getMaxAdContentRating() {
        return this.i;
    }

    public Bundle getMediationExtras() {
        return this.d;
    }

    public Bundle getServerParameters() {
        return this.c;
    }

    public int getTaggedForChildDirectedTreatment() {
        return this.g;
    }

    public int getTaggedForUnderAgeTreatment() {
        return this.h;
    }

    public String getWatermark() {
        return this.j;
    }

    public final View getWatermarkView(Context context) {
        context.getClass();
        ImageView imageView = new ImageView(context);
        z74.a(context, imageView, getWatermark());
        return imageView;
    }

    public final boolean isTestRequest() {
        return isTesting();
    }

    public boolean isTesting() {
        return this.e;
    }

    public final int taggedForChildDirectedTreatment() {
        return getTaggedForChildDirectedTreatment();
    }

    public final int taggedForUnderAgeTreatment() {
        return getTaggedForUnderAgeTreatment();
    }
}
