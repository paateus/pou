package com.google.common.graph;

import com.google.common.base.Preconditions;
import defpackage.m80;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
class StandardValueGraph<N, V> extends AbstractValueGraph<N, V> {
    public final boolean a;
    public final boolean b;
    public final MapIteratorCache c;
    public long d;

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    public Set a(Object obj) {
        return s(obj).b();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    public Set c(Object obj) {
        return s(obj).c();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    public boolean d() {
        return this.a;
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    public boolean e() {
        return this.b;
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    public Set f() {
        return this.c.g();
    }

    @Override // com.google.common.graph.BaseGraph
    public Set h(Object obj) {
        return s(obj).a();
    }

    @Override // com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    public Set k(Object obj) {
        final GraphConnections graphConnectionsS = s(obj);
        return new IncidentEdgeSet<N>(this, this, obj) { // from class: com.google.common.graph.StandardValueGraph.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return graphConnectionsS.e(this.a);
            }
        };
    }

    public Object n(Object obj, Object obj2, Object obj3) {
        return t(Preconditions.r(obj), Preconditions.r(obj2), obj3);
    }

    @Override // com.google.common.graph.AbstractBaseGraph
    public long o() {
        return this.d;
    }

    public final GraphConnections s(Object obj) {
        GraphConnections graphConnections = (GraphConnections) this.c.d(obj);
        if (graphConnections != null) {
            return graphConnections;
        }
        Preconditions.r(obj);
        m80.a("Node ", obj, " is not an element of this graph.");
        return null;
    }

    public final Object t(Object obj, Object obj2, Object obj3) {
        GraphConnections graphConnections = (GraphConnections) this.c.d(obj);
        Object objD = graphConnections == null ? null : graphConnections.d(obj2);
        return objD == null ? obj3 : objD;
    }
}
