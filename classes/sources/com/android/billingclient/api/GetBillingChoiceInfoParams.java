package com.android.billingclient.api;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class GetBillingChoiceInfoParams {
    public final Locale a;
    public final int b;
    public final String c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Locale a;
        public int b = 0;
        public String c;

        public /* synthetic */ Builder(zzdw zzdwVar) {
        }

        public GetBillingChoiceInfoParams build() {
            if (this.b != 5) {
                kn.a("Only billing choice is allowed for this API.");
                return null;
            }
            if (this.c != null) {
                return new GetBillingChoiceInfoParams(this);
            }
            kn.a("Play Billing choice image layout is required.");
            return null;
        }

        public Builder setBillingProgram(int i) {
            this.b = i;
            return this;
        }

        public Builder setPlayBillingChoiceImageLayout(String str) {
            this.c = str;
            return this;
        }

        public Builder setUserLocale(Locale locale) {
            this.a = locale;
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ImageLayout {
        public static final String RECTANGULAR_FOUR_BY_ONE = "RECTANGULAR_FOUR_BY_ONE";
        public static final String RECTANGULAR_THREE_BY_ONE = "RECTANGULAR_THREE_BY_ONE";
        public static final String RECTANGULAR_TWO_BY_TWO = "RECTANGULAR_TWO_BY_TWO";
    }

    public GetBillingChoiceInfoParams(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public int getBillingProgram() {
        return this.b;
    }

    public String getPlayBillingChoiceImageLayout() {
        return this.c;
    }

    public Locale getUserLocale() {
        return this.a;
    }
}
