package com.android.billingclient.api;

import com.android.billingclient.api.BillingClient;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class QueryPurchasesParams {
    public final String a;
    public final boolean b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public String a;
        public boolean b = false;

        public /* synthetic */ Builder(zzen zzenVar) {
        }

        public QueryPurchasesParams build() {
            String str = this.a;
            zzen zzenVar = null;
            if (str == null) {
                kn.a("Product type must be set");
                return null;
            }
            if (!this.b || str.equals(BillingClient.ProductType.SUBS)) {
                return new QueryPurchasesParams(this, zzenVar);
            }
            kn.a("includeSuspendedSubscriptions is only supported for subscription purchases");
            return null;
        }

        public Builder includeSuspendedSubscriptions(boolean z) {
            this.b = z;
            return this;
        }

        public Builder setProductType(String str) {
            this.a = str;
            return this;
        }
    }

    public /* synthetic */ QueryPurchasesParams(Builder builder, zzen zzenVar) {
        this.a = builder.a;
        this.b = builder.b;
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public boolean getIncludeSuspendedSubscriptions() {
        return this.b;
    }

    public final String zza() {
        return this.a;
    }
}
