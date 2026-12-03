package com.android.billingclient.api;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ConsumeParams {
    public String a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public String a;

        public /* synthetic */ Builder(zzdi zzdiVar) {
        }

        public ConsumeParams build() {
            String str = this.a;
            zzdi zzdiVar = null;
            if (str == null) {
                kn.a("Purchase token must be set");
                return null;
            }
            ConsumeParams consumeParams = new ConsumeParams(zzdiVar);
            consumeParams.a = str;
            return consumeParams;
        }

        public Builder setPurchaseToken(String str) {
            this.a = str;
            return this;
        }
    }

    public /* synthetic */ ConsumeParams(zzdi zzdiVar) {
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public String getPurchaseToken() {
        return this.a;
    }
}
