package com.android.billingclient.api;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class BillingProgramInformationDialogParams {
    public final int a;
    public final String b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public int a;
        public String b;

        public /* synthetic */ Builder(zzde zzdeVar) {
        }

        public BillingProgramInformationDialogParams build() {
            int i = this.a;
            if (i == 0) {
                kn.a("Billing program must be set.");
                return null;
            }
            if (i != 5) {
                kn.a("The requested billing program is not supported for the billing program information dialog API.");
                return null;
            }
            if (this.b != null) {
                return new BillingProgramInformationDialogParams(this);
            }
            kn.a("External transaction token must be set.");
            return null;
        }

        public Builder setBillingProgram(int i) {
            this.a = i;
            return this;
        }

        public Builder setExternalTransactionToken(String str) {
            this.b = str;
            return this;
        }
    }

    public BillingProgramInformationDialogParams(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public int getBillingProgram() {
        return this.a;
    }

    public String getExternalTransactionToken() {
        return this.b;
    }
}
