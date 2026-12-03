package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.collect.Iterators;
import com.google.common.graph.ElementOrder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class UndirectedGraphConnections<N, V> implements GraphConnections<N, V> {
    public final Map a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.graph.UndirectedGraphConnections$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ElementOrder.Type.values().length];
            a = iArr;
            try {
                iArr[ElementOrder.Type.UNORDERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ElementOrder.Type.STABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.google.common.graph.GraphConnections
    public Set a() {
        return Collections.unmodifiableSet(this.a.keySet());
    }

    @Override // com.google.common.graph.GraphConnections
    public Set b() {
        return a();
    }

    @Override // com.google.common.graph.GraphConnections
    public Set c() {
        return a();
    }

    @Override // com.google.common.graph.GraphConnections
    public Object d(Object obj) {
        return this.a.get(obj);
    }

    @Override // com.google.common.graph.GraphConnections
    public Iterator e(final Object obj) {
        return Iterators.J(this.a.keySet().iterator(), new Function() { // from class: com.google.common.graph.i
            @Override // com.google.common.base.Function
            public final Object apply(Object obj2) {
                return EndpointPair.q(obj, obj2);
            }
        });
    }
}
