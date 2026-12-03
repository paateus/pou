package com.android.billingclient.api;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DeveloperProvidedBillingDetails {
    public final String a;
    public final JSONObject b;
    public final List c;
    public final String d;
    public final String e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Product {
        public final String a;
        public final String b;
        public final String c;

        public /* synthetic */ Product(JSONObject jSONObject, zzdo zzdoVar) {
            this.a = jSONObject.optString("productId");
            this.b = jSONObject.optString("productType");
            String strOptString = jSONObject.optString("offerToken");
            this.c = true == strOptString.isEmpty() ? null : strOptString;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Product)) {
                return false;
            }
            Product product = (Product) obj;
            return this.a.equals(product.getId()) && this.b.equals(product.getType()) && Objects.equals(this.c, product.getOfferToken());
        }

        public String getId() {
            return this.a;
        }

        public String getOfferToken() {
            return this.c;
        }

        public String getType() {
            return this.b;
        }

        public int hashCode() {
            return Objects.hash(this.a, this.b, this.c);
        }

        public String toString() {
            return String.format("{id: %s, type: %s, offer token: %s}", this.a, this.b, this.c);
        }
    }

    public DeveloperProvidedBillingDetails(String str) {
        this.a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.b = jSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("products");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new Product(jSONObjectOptJSONObject, null));
                }
            }
        }
        this.c = arrayList;
        this.d = a("originalExternalTransactionId");
        this.e = a("externalTransactionToken");
    }

    public final String a(String str) {
        String strOptString = this.b.optString(str);
        if (strOptString.isEmpty()) {
            return null;
        }
        return strOptString;
    }

    public String getExternalTransactionToken() {
        return this.e;
    }

    public String getLinkUri() {
        return this.b.optString("linkUri");
    }

    public String getOriginalExternalTransactionId() {
        return this.d;
    }

    public List<Product> getProducts() {
        return this.c;
    }
}
