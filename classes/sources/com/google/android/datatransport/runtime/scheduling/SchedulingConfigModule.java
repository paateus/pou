package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.dagger.Module;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.time.Clock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Module
/* loaded from: /content/classes.dex */
public abstract class SchedulingConfigModule {
    public static SchedulerConfig a(Clock clock) {
        return SchedulerConfig.f(clock);
    }
}
