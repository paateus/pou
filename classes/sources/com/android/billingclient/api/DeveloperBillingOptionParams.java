package com.android.billingclient.api;

import android.net.Uri;
import android.text.TextUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DeveloperBillingOptionParams {
    public final Uri a;
    public final int b;
    public final int c;
    public final String d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Uri a;
        public int b = 0;
        public int c = 0;
        public String d;

        public /* synthetic */ Builder(zzdn zzdnVar) {
        }

        public DeveloperBillingOptionParams build() {
            int i = this.c;
            zzdn zzdnVar = null;
            if (i == 0) {
                kn.a("Billing program is required.");
                return null;
            }
            if (i == 5 && this.a != null && TextUtils.isEmpty(this.d)) {
                kn.a("External transaction token is required for billing choice with an external link.");
                return null;
            }
            Uri uri = this.a;
            if (uri == null || uri.getScheme() != null) {
                return new DeveloperBillingOptionParams(this, zzdnVar);
            }
            kn.a("URI must have a scheme.");
            return null;
        }

        public Builder setBillingProgram(int i) {
            this.c = i;
            return this;
        }

        public Builder setExternalTransactionToken(String str) {
            this.d = str;
            return this;
        }

        public Builder setLaunchMode(int i) {
            this.b = i;
            return this;
        }

        public Builder setLinkUri(Uri uri) {
            this.a = uri;
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface LaunchMode {
        public static final int CALLER_WILL_LAUNCH_LINK = 2;
        public static final int LAUNCH_IN_EXTERNAL_BROWSER_OR_APP = 1;
        public static final int LAUNCH_MODE_UNSPECIFIED = 0;
    }

    public /* synthetic */ DeveloperBillingOptionParams(Builder builder, zzdn zzdnVar) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public int getBillingProgram() {
        return this.c;
    }

    public String getExternalTransactionToken() {
        return this.d;
    }

    public int getLaunchMode() {
        return this.b;
    }

    public Uri getLinkUri() {
        return this.a;
    }
}
