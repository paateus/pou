package com.google.common.graph;

import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class AbstractUndirectedNetworkConnections<N, E> implements NetworkConnections<N, E> {
    public final Map a;

    @Override // com.google.common.graph.NetworkConnections
    public Set b() {
        return a();
    }

    @Override // com.google.common.graph.NetworkConnections
    public Set c() {
        return a();
    }

    @Override // com.google.common.graph.NetworkConnections
    public Object d(Object obj) {
        Object obj2 = this.a.get(obj);
        Objects.requireNonNull(obj2);
        return obj2;
    }
}
