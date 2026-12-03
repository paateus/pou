package com.google.android.datatransport.runtime.firebase.transport;

import com.google.android.datatransport.runtime.ProtoEncoderDoNotUse;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ClientMetrics {
    public static final ClientMetrics e = new Builder().b();
    public final TimeWindow a;
    public final List b;
    public final GlobalMetrics c;
    public final String d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public TimeWindow a = null;
        public List b = new ArrayList();
        public GlobalMetrics c = null;
        public String d = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

        public Builder a(LogSourceMetrics logSourceMetrics) {
            this.b.add(logSourceMetrics);
            return this;
        }

        public ClientMetrics b() {
            return new ClientMetrics(this.a, Collections.unmodifiableList(this.b), this.c, this.d);
        }

        public Builder c(String str) {
            this.d = str;
            return this;
        }

        public Builder d(GlobalMetrics globalMetrics) {
            this.c = globalMetrics;
            return this;
        }

        public Builder e(TimeWindow timeWindow) {
            this.a = timeWindow;
            return this;
        }
    }

    public ClientMetrics(TimeWindow timeWindow, List list, GlobalMetrics globalMetrics, String str) {
        this.a = timeWindow;
        this.b = list;
        this.c = globalMetrics;
        this.d = str;
    }

    public static Builder e() {
        return new Builder();
    }

    public String a() {
        return this.d;
    }

    public GlobalMetrics b() {
        return this.c;
    }

    public List c() {
        return this.b;
    }

    public TimeWindow d() {
        return this.a;
    }

    public byte[] f() {
        return ProtoEncoderDoNotUse.a(this);
    }
}
