package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.Api;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class TelemetryLoggingOptions implements Api.ApiOptions.Optional {
    public static final TelemetryLoggingOptions b = a().a();
    public final String a;

    public /* synthetic */ TelemetryLoggingOptions(String str, zaad zaadVar) {
        this.a = str;
    }

    public static Builder a() {
        return new Builder(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof TelemetryLoggingOptions) {
            return Objects.a(this.a, ((TelemetryLoggingOptions) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.b(this.a);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public String a;

        private Builder() {
        }

        public TelemetryLoggingOptions a() {
            return new TelemetryLoggingOptions(this.a, null);
        }

        public /* synthetic */ Builder(zaac zaacVar) {
        }
    }
}
