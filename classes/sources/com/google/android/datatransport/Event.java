package com.google.android.datatransport;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class Event<T> {
    public static Event d(Object obj) {
        return new AutoValue_Event(null, obj, Priority.DEFAULT);
    }

    public abstract Integer a();

    public abstract Object b();

    public abstract Priority c();
}
