package com.google.common.eventbus;

import com.google.common.base.MoreObjects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public class DeadEvent {
    public final Object a;
    public final Object b;

    public String toString() {
        return MoreObjects.c(this).d("source", this.a).d("event", this.b).toString();
    }
}
