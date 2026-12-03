package com.android.billingclient.api;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AccountIdentifiers {
    public final String a;
    public final String b;

    public AccountIdentifiers(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public String getObfuscatedAccountId() {
        return this.a;
    }

    public String getObfuscatedProfileId() {
        return this.b;
    }
}
