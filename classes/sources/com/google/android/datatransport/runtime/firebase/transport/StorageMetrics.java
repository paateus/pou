package com.google.android.datatransport.runtime.firebase.transport;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class StorageMetrics {
    public static final StorageMetrics c = new Builder().a();
    public final long a;
    public final long b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public long a = 0;
        public long b = 0;

        public StorageMetrics a() {
            return new StorageMetrics(this.a, this.b);
        }

        public Builder b(long j) {
            this.a = j;
            return this;
        }

        public Builder c(long j) {
            this.b = j;
            return this;
        }
    }

    public StorageMetrics(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public static Builder c() {
        return new Builder();
    }

    public long a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }
}
