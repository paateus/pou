package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.util.AbstractSet;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class AbstractBaseGraph<N> implements BaseGraph<N> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.graph.AbstractBaseGraph$2, reason: invalid class name */
    public class AnonymousClass2 extends IncidentEdgeSet<N> {
        public AnonymousClass2(AbstractBaseGraph abstractBaseGraph, BaseGraph baseGraph, Object obj) {
            super(baseGraph, obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public UnmodifiableIterator iterator() {
            boolean zD = this.b.d();
            BaseGraph baseGraph = this.b;
            return zD ? Iterators.K(Iterators.g(Iterators.J(baseGraph.c(this.a).iterator(), new Function() { // from class: com.google.common.graph.a
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return EndpointPair.i(obj, this.a.a);
                }
            }), Iterators.J(Sets.a(this.b.a(this.a), ImmutableSet.D(this.a)).iterator(), new Function() { // from class: com.google.common.graph.b
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return EndpointPair.i(this.a.a, obj);
                }
            }))) : Iterators.K(Iterators.J(baseGraph.h(this.a).iterator(), new Function() { // from class: com.google.common.graph.c
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return EndpointPair.q(this.a.a, obj);
                }
            }));
        }
    }

    @Override // com.google.common.graph.BaseGraph
    public Set b() {
        return new AbstractSet<EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public UnmodifiableIterator iterator() {
                return EndpointPairIterator.f(AbstractBaseGraph.this);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof EndpointPair)) {
                    return false;
                }
                EndpointPair endpointPair = (EndpointPair) obj;
                return AbstractBaseGraph.this.p(endpointPair) && AbstractBaseGraph.this.f().contains(endpointPair.e()) && AbstractBaseGraph.this.a(endpointPair.e()).contains(endpointPair.f());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return Ints.k(AbstractBaseGraph.this.o());
            }
        };
    }

    @Override // com.google.common.graph.BaseGraph
    public int g(Object obj) {
        return d() ? a(obj).size() : j(obj);
    }

    @Override // com.google.common.graph.BaseGraph
    public int i(Object obj) {
        return d() ? c(obj).size() : j(obj);
    }

    @Override // com.google.common.graph.BaseGraph
    public int j(Object obj) {
        if (d()) {
            return IntMath.i(c(obj).size(), a(obj).size());
        }
        Set setH = h(obj);
        return IntMath.i(setH.size(), (e() && setH.contains(obj)) ? 1 : 0);
    }

    @Override // com.google.common.graph.BaseGraph
    public Set k(Object obj) {
        Preconditions.r(obj);
        Preconditions.k(f().contains(obj), "Node %s is not an element of this graph.", obj);
        return new AnonymousClass2(this, this, obj);
    }

    public long o() {
        long j = 0;
        while (f().iterator().hasNext()) {
            j += j(r0.next());
        }
        Preconditions.x((1 & j) == 0);
        return j >>> 1;
    }

    public final boolean p(EndpointPair endpointPair) {
        return endpointPair.c() == d();
    }
}
