package com.android.billingclient.api;

import android.net.Uri;
import android.text.TextUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class LaunchExternalLinkParams {
    public final Uri a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Uri a;
        public int b = 0;
        public int c = 0;
        public int d = 0;
        public String e;

        public /* synthetic */ Builder(zzea zzeaVar) {
        }

        public LaunchExternalLinkParams build() {
            int i = this.c;
            zzea zzeaVar = null;
            if (i == 0) {
                kn.a("Link type is required.");
                return null;
            }
            int i2 = this.b;
            if (i2 == 0) {
                kn.a("Launch mode is required.");
                return null;
            }
            if (i2 != 1 && i == 2) {
                kn.a("App downloads must launch in an external browser or app.");
                return null;
            }
            int i3 = this.d;
            if (i3 == 0) {
                kn.a("Billing program is required.");
                return null;
            }
            if (i3 == 5) {
                if (TextUtils.isEmpty(this.e)) {
                    kn.a("External transaction token is required for billing choice with an external link.");
                    return null;
                }
                if (this.c != 1) {
                    kn.a("Link type must be LINK_TO_DIGITAL_CONTENT_OFFER for billing choice with an external link.");
                    return null;
                }
            }
            Uri uri = this.a;
            if (uri == null) {
                kn.a("URI must be set.");
                return null;
            }
            if (uri.getScheme() != null) {
                return new LaunchExternalLinkParams(this, zzeaVar);
            }
            kn.a("URI must have a scheme.");
            return null;
        }

        public Builder setBillingProgram(int i) {
            this.d = i;
            return this;
        }

        public Builder setExternalTransactionToken(String str) {
            this.e = str;
            return this;
        }

        public Builder setLaunchMode(int i) {
            this.b = i;
            return this;
        }

        public Builder setLinkType(int i) {
            this.c = i;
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

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface LinkType {
        public static final int LINK_TO_APP_DOWNLOAD = 2;
        public static final int LINK_TO_DIGITAL_CONTENT_OFFER = 1;
        public static final int LINK_TYPE_UNSPECIFIED = 0;
    }

    public /* synthetic */ LaunchExternalLinkParams(Builder builder, zzea zzeaVar) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
        this.e = builder.e;
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public int getBillingProgram() {
        return this.d;
    }

    public String getExternalTransactionToken() {
        return this.e;
    }

    public int getLaunchMode() {
        return this.b;
    }

    public int getLinkType() {
        return this.c;
    }

    public Uri getLinkUri() {
        return this.a;
    }
}
