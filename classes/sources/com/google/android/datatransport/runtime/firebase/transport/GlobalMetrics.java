package com.google.android.datatransport.runtime.firebase.transport;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class GlobalMetrics {
    public static final GlobalMetrics b = new Builder().a();
    public final StorageMetrics a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public StorageMetrics a = null;

        public GlobalMetrics a() {
            return new GlobalMetrics(this.a);
        }

        public Builder b(StorageMetrics storageMetrics) {
            this.a = storageMetrics;
            return this;
        }
    }

    public GlobalMetrics(StorageMetrics storageMetrics) {
        this.a = storageMetrics;
    }

    public static Builder b() {
        return new Builder();
    }

    public StorageMetrics a() {
        return this.a;
    }
}
