package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class BrowserSignals {

    @SerializedName("is_browser_custom_tabs_capable")
    public Boolean a;

    public BrowserSignals(Boolean bool) {
        this.a = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BrowserSignals) && vz0.a(this.a, ((BrowserSignals) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        return "BrowserSignals(isDefaultBrowserCustomTabsCapable=" + this.a + ")";
    }

    public BrowserSignals() {
        this(0);
    }

    public /* synthetic */ BrowserSignals(int i) {
        this((Boolean) null);
    }
}
