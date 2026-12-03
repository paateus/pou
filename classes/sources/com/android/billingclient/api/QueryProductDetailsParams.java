package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzca;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class QueryProductDetailsParams {
    public final zzca a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public zzca a;

        public /* synthetic */ Builder(zzem zzemVar) {
        }

        public QueryProductDetailsParams build() {
            if (this.a != null) {
                return new QueryProductDetailsParams(this, null);
            }
            kn.a("Product list must be set to a non empty list.");
            return null;
        }

        public Builder setProductList(List<Product> list) {
            if (list == null || list.isEmpty()) {
                kn.a("Product list cannot be empty.");
                return null;
            }
            HashSet hashSet = new HashSet();
            for (Product product : list) {
                if (!"play_pass_subs".equals(product.zzb())) {
                    hashSet.add(product.zzb());
                }
            }
            if (hashSet.size() <= 1) {
                this.a = zzca.o(list);
                return this;
            }
            kn.a("All products should be of the same product type.");
            return null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Product {
        public final String a;
        public final String b;
        public final String c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static class Builder {
            public String a;
            public String b;
            public String c;

            public /* synthetic */ Builder(zzem zzemVar) {
            }

            public Product build() {
                String str = this.c;
                if ("first_party".equals(str)) {
                    kn.a("Serialized doc id must be provided for first party products.");
                    return null;
                }
                if (this.b == null) {
                    kn.a("Product id must be provided.");
                    return null;
                }
                if (str != null) {
                    return new Product(this, null);
                }
                kn.a("Product type must be provided.");
                return null;
            }

            public Builder setDynamicProductToken(String str) {
                this.a = str;
                return this;
            }

            public Builder setProductId(String str) {
                this.b = str;
                return this;
            }

            public Builder setProductType(String str) {
                this.c = str;
                return this;
            }
        }

        public /* synthetic */ Product(Builder builder, zzem zzemVar) {
            this.b = builder.b;
            this.c = builder.c;
            this.a = builder.a;
        }

        public static Builder newBuilder() {
            return new Builder(null);
        }

        public String getDynamicProductToken() {
            return this.a;
        }

        public final String zza() {
            return this.b;
        }

        public final String zzb() {
            return this.c;
        }
    }

    public /* synthetic */ QueryProductDetailsParams(Builder builder, zzem zzemVar) {
        this.a = builder.a;
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public final zzca zza() {
        return this.a;
    }

    public final String zzb() {
        return ((Product) this.a.get(0)).zzb();
    }
}
