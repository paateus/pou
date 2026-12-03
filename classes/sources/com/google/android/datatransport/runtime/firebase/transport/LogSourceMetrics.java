package com.google.android.datatransport.runtime.firebase.transport;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class LogSourceMetrics {
    public static final LogSourceMetrics c = new Builder().a();
    public final String a;
    public final List b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public String a = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        public List b = new ArrayList();

        public LogSourceMetrics a() {
            return new LogSourceMetrics(this.a, Collections.unmodifiableList(this.b));
        }

        public Builder b(List list) {
            this.b = list;
            return this;
        }

        public Builder c(String str) {
            this.a = str;
            return this;
        }
    }

    public LogSourceMetrics(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public static Builder c() {
        return new Builder();
    }

    public List a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }
}
