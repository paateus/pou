package com.google.common.collect;

import com.google.errorprone.annotations.DoNotMock;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@DoNotMock
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public interface MapDifference<K, V> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @DoNotMock
    public interface ValueDifference<V> {
        Object a();

        Object b();
    }

    Map a();

    Map b();

    Map c();

    Map d();
}
