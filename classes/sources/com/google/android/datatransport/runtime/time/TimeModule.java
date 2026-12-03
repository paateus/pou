package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.Module;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Module
/* loaded from: /content/classes.dex */
public abstract class TimeModule {
    public static Clock a() {
        return new WallTimeClock();
    }

    public static Clock b() {
        return new UptimeClock();
    }
}
