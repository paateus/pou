package com.google.common.graph;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Iterators;
import com.google.common.collect.UnmodifiableIterator;
import com.google.errorprone.annotations.Immutable;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class EndpointPair<N> implements Iterable<N> {
    public final Object a;
    public final Object b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Ordered<N> extends EndpointPair<N> {
        public Ordered(Object obj, Object obj2) {
            super(obj, obj2);
        }

        @Override // com.google.common.graph.EndpointPair
        public boolean c() {
            return true;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EndpointPair)) {
                return false;
            }
            EndpointPair endpointPair = (EndpointPair) obj;
            return c() == endpointPair.c() && k().equals(endpointPair.k()) && o().equals(endpointPair.o());
        }

        public int hashCode() {
            return Objects.b(k(), o());
        }

        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.graph.EndpointPair
        public Object k() {
            return e();
        }

        @Override // com.google.common.graph.EndpointPair
        public Object o() {
            return f();
        }

        public String toString() {
            return "<" + k() + " -> " + o() + ">";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Unordered<N> extends EndpointPair<N> {
        public Unordered(Object obj, Object obj2) {
            super(obj, obj2);
        }

        @Override // com.google.common.graph.EndpointPair
        public boolean c() {
            return false;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EndpointPair)) {
                return false;
            }
            EndpointPair endpointPair = (EndpointPair) obj;
            if (c() != endpointPair.c()) {
                return false;
            }
            return e().equals(endpointPair.e()) ? f().equals(endpointPair.f()) : e().equals(endpointPair.f()) && f().equals(endpointPair.e());
        }

        public int hashCode() {
            return e().hashCode() + f().hashCode();
        }

        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.graph.EndpointPair
        public Object k() {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        @Override // com.google.common.graph.EndpointPair
        public Object o() {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        public String toString() {
            return "[" + e() + ", " + f() + "]";
        }
    }

    public EndpointPair(Object obj, Object obj2) {
        this.a = Preconditions.r(obj);
        this.b = Preconditions.r(obj2);
    }

    public static EndpointPair g(Graph graph, Object obj, Object obj2) {
        return graph.d() ? i(obj, obj2) : q(obj, obj2);
    }

    public static EndpointPair h(Network network, Object obj, Object obj2) {
        return network.d() ? i(obj, obj2) : q(obj, obj2);
    }

    public static EndpointPair i(Object obj, Object obj2) {
        return new Ordered(obj, obj2);
    }

    public static EndpointPair q(Object obj, Object obj2) {
        return new Unordered(obj2, obj);
    }

    public final Object a(Object obj) {
        boolean zEquals = obj.equals(this.a);
        Object obj2 = this.b;
        if (zEquals) {
            return obj2;
        }
        if (obj.equals(obj2)) {
            return this.a;
        }
        u41.a("EndpointPair ", this, " does not contain node ", obj);
        return null;
    }

    public abstract boolean c();

    @Override // java.lang.Iterable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final UnmodifiableIterator iterator() {
        return Iterators.s(this.a, this.b);
    }

    public final Object e() {
        return this.a;
    }

    public final Object f() {
        return this.b;
    }

    public abstract Object k();

    public abstract Object o();
}
