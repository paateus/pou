package com.google.common.graph;

import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.math.IntMath;
import java.util.AbstractSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class AbstractDirectedNetworkConnections<N, E> implements NetworkConnections<N, E> {
    public final Map a;
    public final Map b;
    public int c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.graph.AbstractDirectedNetworkConnections$1, reason: invalid class name */
    class AnonymousClass1 extends AbstractSet<Object> {
        public final /* synthetic */ AbstractDirectedNetworkConnections a;

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public UnmodifiableIterator iterator() {
            int i = this.a.c;
            AbstractDirectedNetworkConnections abstractDirectedNetworkConnections = this.a;
            return Iterators.K((i == 0 ? Iterables.d(abstractDirectedNetworkConnections.a.keySet(), this.a.b.keySet()) : Sets.p(abstractDirectedNetworkConnections.a.keySet(), this.a.b.keySet())).iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.a.a.containsKey(obj) || this.a.b.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IntMath.i(this.a.a.size(), this.a.b.size() - this.a.c);
        }
    }

    @Override // com.google.common.graph.NetworkConnections
    public Set a() {
        return Sets.p(c(), b());
    }

    @Override // com.google.common.graph.NetworkConnections
    public Object d(Object obj) {
        Object obj2 = this.b.get(obj);
        Objects.requireNonNull(obj2);
        return obj2;
    }
}
