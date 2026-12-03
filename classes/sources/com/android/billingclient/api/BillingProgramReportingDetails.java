package com.android.billingclient.api;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class BillingProgramReportingDetails {
    public final String a;
    public final int b;

    public BillingProgramReportingDetails(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public int getBillingProgram() {
        return this.b;
    }

    public String getExternalTransactionToken() {
        return this.a;
    }
}
