package com.google.common.graph;

import java.util.AbstractSet;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class IncidentEdgeSet<N> extends AbstractSet<EndpointPair<N>> {
    public final Object a;
    public final BaseGraph b;

    public IncidentEdgeSet(BaseGraph baseGraph, Object obj) {
        this.b = baseGraph;
        this.a = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (!(obj instanceof EndpointPair)) {
            return false;
        }
        EndpointPair endpointPair = (EndpointPair) obj;
        if (this.b.d()) {
            if (!endpointPair.c()) {
                return false;
            }
            Object objK = endpointPair.k();
            Object objO = endpointPair.o();
            return (this.a.equals(objK) && this.b.a(this.a).contains(objO)) || (this.a.equals(objO) && this.b.c(this.a).contains(objK));
        }
        if (endpointPair.c()) {
            return false;
        }
        Set setH = this.b.h(this.a);
        Object objE = endpointPair.e();
        Object objF = endpointPair.f();
        return (this.a.equals(objF) && setH.contains(objE)) || (this.a.equals(objE) && setH.contains(objF));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        boolean zD = this.b.d();
        BaseGraph baseGraph = this.b;
        return zD ? (baseGraph.i(this.a) + this.b.g(this.a)) - (this.b.a(this.a).contains(this.a) ? 1 : 0) : baseGraph.h(this.a).size();
    }
}
