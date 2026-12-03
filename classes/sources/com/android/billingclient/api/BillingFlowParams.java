package com.android.billingclient.api;

import android.text.TextUtils;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.ProductDetails;
import com.google.android.gms.internal.play_billing.zzbo;
import com.google.android.gms.internal.play_billing.zzca;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class BillingFlowParams {
    public boolean a;
    public String b;
    public String c;
    public SubscriptionUpdateParams d;
    public zzca e;
    public ArrayList f;
    public boolean g;
    public DeveloperBillingOptionParams h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public String a;
        public String b;
        public List c;
        public boolean d;
        public SubscriptionUpdateParams.Builder e;
        public DeveloperBillingOptionParams f;

        public /* synthetic */ Builder(zzdb zzdbVar) {
            SubscriptionUpdateParams.Builder builderNewBuilder = SubscriptionUpdateParams.newBuilder();
            SubscriptionUpdateParams.Builder.a(builderNewBuilder);
            this.e = builderNewBuilder;
        }

        public BillingFlowParams build() {
            List list = this.c;
            zzdb zzdbVar = null;
            if (list == null || list.isEmpty()) {
                kn.a("Details of the products must be provided.");
                return null;
            }
            List list2 = this.c;
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (((ProductDetailsParams) it.next()) == null) {
                        kn.a("ProductDetailsParams cannot be null.");
                        return null;
                    }
                }
            }
            BillingFlowParams billingFlowParams = new BillingFlowParams(zzdbVar);
            billingFlowParams.a = !((ProductDetailsParams) this.c.get(0)).zza().zza().isEmpty();
            billingFlowParams.b = this.a;
            billingFlowParams.c = this.b;
            billingFlowParams.d = this.e.build();
            billingFlowParams.f = new ArrayList();
            billingFlowParams.g = this.d;
            List list3 = this.c;
            billingFlowParams.e = list3 != null ? zzca.o(list3) : zzca.q();
            billingFlowParams.h = this.f;
            return billingFlowParams;
        }

        public Builder enableDeveloperBillingOption(DeveloperBillingOptionParams developerBillingOptionParams) {
            this.f = developerBillingOptionParams;
            return this;
        }

        public Builder setIsOfferPersonalized(boolean z) {
            this.d = z;
            return this;
        }

        public Builder setObfuscatedAccountId(String str) {
            this.a = str;
            return this;
        }

        public Builder setObfuscatedProfileId(String str) {
            this.b = str;
            return this;
        }

        public Builder setProductDetailsParamsList(List<ProductDetailsParams> list) {
            this.c = new ArrayList(list);
            return this;
        }

        public Builder setSubscriptionUpdateParams(SubscriptionUpdateParams subscriptionUpdateParams) {
            this.e = SubscriptionUpdateParams.b(subscriptionUpdateParams);
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ProductDetailsParams {
        public final SubscriptionProductReplacementParams a;
        public final ProductDetails b;
        public final String c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static class Builder {
            public SubscriptionProductReplacementParams a;
            public ProductDetails b;
            public String c;

            public /* synthetic */ Builder(zzdb zzdbVar) {
            }

            public ProductDetailsParams build() {
                com.google.android.gms.internal.play_billing.zzbl.c(this.b, "ProductDetails is required for constructing ProductDetailsParams.");
                return new ProductDetailsParams(this, null);
            }

            public Builder setOfferToken(String str) {
                if (TextUtils.isEmpty(str)) {
                    kn.a("offerToken can not be empty");
                    return null;
                }
                this.c = str;
                return this;
            }

            public Builder setProductDetails(ProductDetails productDetails) {
                this.b = productDetails;
                if (productDetails.getOneTimePurchaseOfferDetails() != null) {
                    productDetails.getOneTimePurchaseOfferDetails().getClass();
                    ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
                    if (oneTimePurchaseOfferDetails.getOfferToken() != null) {
                        this.c = oneTimePurchaseOfferDetails.getOfferToken();
                    }
                }
                return this;
            }

            public Builder setSubscriptionProductReplacementParams(SubscriptionProductReplacementParams subscriptionProductReplacementParams) {
                this.a = subscriptionProductReplacementParams;
                return this;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static class SubscriptionProductReplacementParams {
            public String a;
            public int b;

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            public static class Builder {
                public String a;
                public int b;

                public Builder() {
                    this.b = 0;
                }

                public SubscriptionProductReplacementParams build() {
                    SubscriptionProductReplacementParams subscriptionProductReplacementParams = new SubscriptionProductReplacementParams();
                    subscriptionProductReplacementParams.a = this.a;
                    subscriptionProductReplacementParams.b = this.b;
                    return subscriptionProductReplacementParams;
                }

                public Builder setOldProductId(String str) {
                    this.a = str;
                    return this;
                }

                public Builder setReplacementMode(int i) {
                    this.b = i;
                    return this;
                }
            }

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            @Retention(RetentionPolicy.SOURCE)
            public @interface ReplacementMode {
                public static final int CHARGE_FULL_PRICE = 4;
                public static final int CHARGE_PRORATED_PRICE = 2;
                public static final int DEFERRED = 5;
                public static final int KEEP_EXISTING = 6;
                public static final int UNKNOWN_REPLACEMENT_MODE = 0;
                public static final int WITHOUT_PRORATION = 3;
                public static final int WITH_TIME_PRORATION = 1;
            }

            public static Builder newBuilder() {
                return new Builder();
            }

            public String getOldProductId() {
                return this.a;
            }

            public int getReplacementMode() {
                return this.b;
            }
        }

        public /* synthetic */ ProductDetailsParams(Builder builder, zzdb zzdbVar) {
            this.b = builder.b;
            this.c = builder.c;
            this.a = builder.a;
        }

        public static Builder newBuilder() {
            return new Builder(null);
        }

        public SubscriptionProductReplacementParams getSubscriptionProductReplacementParams() {
            return this.a;
        }

        public final ProductDetails zza() {
            return this.b;
        }

        public final String zzb() {
            return this.c;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SubscriptionUpdateParams {
        public String a;
        public String b;
        public int c = 0;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static class Builder {
            public String a;
            public String b;
            public boolean c;
            public int d = 0;

            public /* synthetic */ Builder(zzdb zzdbVar) {
            }

            public static /* synthetic */ Builder a(Builder builder) {
                builder.c = true;
                return builder;
            }

            public SubscriptionUpdateParams build() {
                boolean z = true;
                zzdb zzdbVar = null;
                if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(null)) {
                    z = false;
                }
                boolean zIsEmpty = TextUtils.isEmpty(this.b);
                if (z && !zIsEmpty) {
                    kn.a("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                    return null;
                }
                if (!this.c && !z && zIsEmpty) {
                    kn.a("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                    return null;
                }
                SubscriptionUpdateParams subscriptionUpdateParams = new SubscriptionUpdateParams(zzdbVar);
                subscriptionUpdateParams.a = this.a;
                subscriptionUpdateParams.c = this.d;
                subscriptionUpdateParams.b = this.b;
                return subscriptionUpdateParams;
            }

            public Builder setOldPurchaseToken(String str) {
                this.a = str;
                return this;
            }

            public Builder setOriginalExternalTransactionId(String str) {
                this.b = str;
                return this;
            }

            @Deprecated
            public Builder setSubscriptionReplacementMode(int i) {
                this.d = i;
                return this;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @Retention(RetentionPolicy.SOURCE)
        public @interface ReplacementMode {
            public static final int CHARGE_FULL_PRICE = 5;
            public static final int CHARGE_PRORATED_PRICE = 2;
            public static final int DEFERRED = 6;
            public static final int UNKNOWN_REPLACEMENT_MODE = 0;
            public static final int WITHOUT_PRORATION = 3;
            public static final int WITH_TIME_PRORATION = 1;
        }

        public /* synthetic */ SubscriptionUpdateParams(zzdb zzdbVar) {
        }

        public static /* bridge */ /* synthetic */ Builder b(SubscriptionUpdateParams subscriptionUpdateParams) {
            Builder builderNewBuilder = newBuilder();
            builderNewBuilder.setOldPurchaseToken(subscriptionUpdateParams.a);
            builderNewBuilder.setSubscriptionReplacementMode(subscriptionUpdateParams.c);
            builderNewBuilder.setOriginalExternalTransactionId(subscriptionUpdateParams.b);
            return builderNewBuilder;
        }

        public static Builder newBuilder() {
            return new Builder(null);
        }

        public final int a() {
            return this.c;
        }

        public final String c() {
            return this.a;
        }

        public final String d() {
            return this.b;
        }
    }

    public /* synthetic */ BillingFlowParams(zzdb zzdbVar) {
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public final BillingResult a() {
        ProductDetails.OneTimePurchaseOfferDetails next;
        ProductDetailsParams.SubscriptionProductReplacementParams subscriptionProductReplacementParams;
        if (this.e.isEmpty()) {
            return m.i;
        }
        ProductDetailsParams productDetailsParams = (ProductDetailsParams) this.e.get(0);
        for (int i = 1; i < this.e.size(); i++) {
            ProductDetailsParams productDetailsParams2 = (ProductDetailsParams) this.e.get(i);
            if (!productDetailsParams2.zza().getProductType().equals(productDetailsParams.zza().getProductType()) && !productDetailsParams2.zza().getProductType().equals("play_pass_subs")) {
                return m.a(5, "All products should have same ProductType.");
            }
        }
        String strZza = productDetailsParams.zza().zza();
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        zzca zzcaVar = this.e;
        int size = zzcaVar.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            ProductDetailsParams productDetailsParams3 = (ProductDetailsParams) zzcaVar.get(i2);
            ProductDetailsParams.SubscriptionProductReplacementParams subscriptionProductReplacementParams2 = productDetailsParams3.getSubscriptionProductReplacementParams();
            if (subscriptionProductReplacementParams2 != null) {
                BillingResult billingResultA = !productDetailsParams3.zza().getProductType().equals(BillingClient.ProductType.SUBS) ? m.a(5, String.format("Non-subscription product cannot have SubscriptionProductReplacementParams. Invalid product id: %s", productDetailsParams3.zza().getProductId())) : subscriptionProductReplacementParams2.getReplacementMode() <= 0 ? m.a(5, String.format("replacementMode is required for constructing SubscriptionProductReplacementParams. Not correctly set for product id: %s", productDetailsParams3.zza().getProductId())) : zzbo.d(subscriptionProductReplacementParams2.a) ? m.a(5, String.format("oldProductId is required for constructing SubscriptionProductReplacementParams. Not correctly set for product id: %s", productDetailsParams3.zza().getProductId())) : m.i;
                if (billingResultA != m.i) {
                    return billingResultA;
                }
            }
            if (subscriptionProductReplacementParams2 != null && subscriptionProductReplacementParams2.getReplacementMode() == 6) {
                BillingResult billingResultA2 = productDetailsParams3.zzb() != null ? m.a(5, String.format("When using KEEP_EXISTING mode, offerToken in ProductDetailsParams should not be set. Offer token is set for product id: %s", productDetailsParams3.zza().getProductId())) : !subscriptionProductReplacementParams2.getOldProductId().equals(productDetailsParams3.zza().getProductId()) ? m.a(5, String.format("When using KEEP_EXISTING mode, oldProductId in SubscriptionProductReplacementParams should be the same as the product id in ProductDetails. Value is invalid for product id: %s", productDetailsParams3.zza().getProductId())) : m.i;
                if (billingResultA2 != m.i) {
                    return billingResultA2;
                }
            }
            if (productDetailsParams3.zza().getSubscriptionOfferDetails() != null && productDetailsParams3.zzb() == null && (subscriptionProductReplacementParams2 == null || subscriptionProductReplacementParams2.getReplacementMode() != 6)) {
                return m.a(5, String.format("offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: %s", productDetailsParams3.zza().getProductId()));
            }
            if (map.containsKey(productDetailsParams3.zza().getProductId())) {
                return m.a(5, String.format("ProductId can not be duplicated. Invalid product id: %s.", productDetailsParams3.zza().getProductId()));
            }
            map.put(productDetailsParams3.zza().getProductId(), productDetailsParams3);
            if (subscriptionProductReplacementParams2 != null) {
                if (hashSet.contains(subscriptionProductReplacementParams2.getOldProductId())) {
                    return m.a(5, String.format("OldProductId can not be duplicated. Invalid old product id: %s.", subscriptionProductReplacementParams2.getOldProductId()));
                }
                hashSet.add(subscriptionProductReplacementParams2.getOldProductId());
                z = true;
            }
            if (!productDetailsParams.zza().getProductType().equals("play_pass_subs") && !productDetailsParams3.zza().getProductType().equals("play_pass_subs") && !strZza.equals(productDetailsParams3.zza().zza())) {
                return m.a(5, "All products must have the same package name.");
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (map.containsKey(str) && ((subscriptionProductReplacementParams = ((ProductDetailsParams) map.get(str)).getSubscriptionProductReplacementParams()) == null || !subscriptionProductReplacementParams.getOldProductId().equals(str))) {
                return m.a(5, String.format("OldProductId must not be one of the products to be purchased. Invalid old product id: %s.", str));
            }
        }
        if (z && this.d.a() != 0) {
            return m.a(5, "SubscriptionUpdateParams.setSubscriptionReplaceMode and  ProductDetailsParams.setSubscriptionProductReplacementParams cannot be called at the same time.");
        }
        List<ProductDetails.OneTimePurchaseOfferDetails> oneTimePurchaseOfferDetailsList = productDetailsParams.zza().getOneTimePurchaseOfferDetailsList();
        String strZzb = productDetailsParams.zzb();
        if (strZzb != null && oneTimePurchaseOfferDetailsList != null) {
            Iterator<ProductDetails.OneTimePurchaseOfferDetails> it2 = oneTimePurchaseOfferDetailsList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (strZzb.equals(next.getOfferToken())) {
                    break;
                }
            }
            if (next != null && next.zza() != null) {
                return m.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
            }
        }
        return m.i;
    }

    public DeveloperBillingOptionParams getDeveloperBillingOptionParams() {
        return this.h;
    }

    public final boolean j() {
        if (this.b != null || this.c != null || this.d.d() != null || this.d.a() != 0 || this.a || this.g) {
            return true;
        }
        zzca zzcaVar = this.e;
        if (zzcaVar != null) {
            int size = zzcaVar.size();
            int i = 0;
            while (i < size) {
                ProductDetailsParams.SubscriptionProductReplacementParams subscriptionProductReplacementParams = ((ProductDetailsParams) zzcaVar.get(i)).getSubscriptionProductReplacementParams();
                i++;
                if (subscriptionProductReplacementParams != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int zza() {
        return 0;
    }

    public final int zzb() {
        return this.d.a();
    }

    public long zzc() {
        return 0L;
    }

    public final String zze() {
        return this.b;
    }

    public final String zzf() {
        return this.c;
    }

    @Deprecated
    public String zzg() {
        return null;
    }

    @Deprecated
    public final String zzh() {
        return this.d.c();
    }

    public final String zzi() {
        return this.d.d();
    }

    public final ArrayList zzj() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f);
        return arrayList;
    }

    public final List zzk() {
        return this.e;
    }

    public final boolean zzt() {
        return this.g;
    }
}
