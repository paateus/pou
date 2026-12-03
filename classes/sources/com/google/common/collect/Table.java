package com.google.common.collect;

import com.google.errorprone.annotations.DoNotMock;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@DoNotMock
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public interface Table<R, C, V> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface Cell<R, C, V> {
        Object a();

        Object b();

        Object getValue();
    }

    void clear();

    boolean containsValue(Object obj);

    boolean equals(Object obj);

    Map f();

    int hashCode();

    Set o();

    int size();

    Collection values();

    Map y0();
}
