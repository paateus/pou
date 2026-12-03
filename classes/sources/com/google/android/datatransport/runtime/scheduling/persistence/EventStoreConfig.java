package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.AutoValue_EventStoreConfig;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class EventStoreConfig {
    public static final EventStoreConfig a = a().f(10485760).d(200).b(10000).c(604800000).e(81920).a();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class Builder {
        public abstract EventStoreConfig a();

        public abstract Builder b(int i);

        public abstract Builder c(long j);

        public abstract Builder d(int i);

        public abstract Builder e(int i);

        public abstract Builder f(long j);
    }

    public static Builder a() {
        return new AutoValue_EventStoreConfig.Builder();
    }

    public abstract int b();

    public abstract long c();

    public abstract int d();

    public abstract int e();

    public abstract long f();
}
