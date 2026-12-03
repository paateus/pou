package com.android.billingclient.api;

import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class BillingConfig {
    public final String a;

    public BillingConfig(String str) {
        this.a = new JSONObject(str).optString("countryCode");
    }

    public static BillingConfig a(String str) {
        return new BillingConfig(null, str);
    }

    public String getCountryCode() {
        return this.a;
    }

    public BillingConfig(String str, String str2) {
        this.a = str2;
    }
}
