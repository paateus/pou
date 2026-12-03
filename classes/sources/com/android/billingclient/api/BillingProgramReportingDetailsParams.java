package com.android.billingclient.api;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class BillingProgramReportingDetailsParams {
    public final int a;
    public final int b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public int a = 0;
        public int b = 0;

        public /* synthetic */ Builder(zzdf zzdfVar) {
        }

        public BillingProgramReportingDetailsParams build() {
            int i = this.a;
            if (i == 0) {
                kn.a("Billing program is not specified.");
                return null;
            }
            if (i != 5 || this.b != 0) {
                return new BillingProgramReportingDetailsParams(this, null);
            }
            kn.a("Developer billing type must be specified for billing choice.");
            return null;
        }

        public Builder setBillingProgram(int i) {
            this.a = i;
            return this;
        }

        public Builder setDeveloperBillingType(int i) {
            this.b = i;
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface DeveloperBillingType {
        public static final int DEVELOPER_BILLING_TYPE_UNSPECIFIED = 0;
        public static final int EXTERNAL_LINK = 2;
        public static final int IN_APP = 1;
    }

    public /* synthetic */ BillingProgramReportingDetailsParams(Builder builder, zzdf zzdfVar) {
        this.a = builder.a;
        this.b = builder.b;
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public int getBillingProgram() {
        return this.a;
    }

    public int getDeveloperBillingType() {
        return this.b;
    }
}
