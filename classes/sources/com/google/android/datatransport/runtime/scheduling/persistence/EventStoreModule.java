package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.Module;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Module
/* loaded from: /content/classes.dex */
public abstract class EventStoreModule {
    public static String a() {
        return "com.google.android.datatransport.events";
    }

    public static String b(Context context) {
        return context.getPackageName();
    }

    public static int c() {
        return SchemaManager.d;
    }

    public static EventStoreConfig d() {
        return EventStoreConfig.a;
    }
}
