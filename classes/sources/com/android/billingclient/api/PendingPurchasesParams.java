package com.android.billingclient.api;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class PendingPurchasesParams {
    public final boolean a;
    public final boolean b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public boolean a;
        public boolean b;

        public Builder() {
        }

        public PendingPurchasesParams build() {
            if (this.a) {
                return new PendingPurchasesParams(true, this.b);
            }
            kn.a("Pending purchases for one-time products must be supported.");
            return null;
        }

        public Builder enableOneTimeProducts() {
            this.a = true;
            return this;
        }

        public Builder enablePrepaidPlans() {
            this.b = true;
            return this;
        }
    }

    public PendingPurchasesParams(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean a() {
        return this.a;
    }

    public boolean b() {
        return this.b;
    }
}
