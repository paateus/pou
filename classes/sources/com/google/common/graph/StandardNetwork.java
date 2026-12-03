package com.google.common.graph;

import com.google.common.base.Preconditions;
import defpackage.u44;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
class StandardNetwork<N, E> extends AbstractNetwork<N, E> {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final MapIteratorCache d;
    public final MapIteratorCache e;

    @Override // com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    public Set a(Object obj) {
        return p(obj).b();
    }

    @Override // com.google.common.graph.Network
    public Set b() {
        return this.e.g();
    }

    @Override // com.google.common.graph.Network
    public Set c(Object obj) {
        return p(obj).c();
    }

    @Override // com.google.common.graph.Network
    public boolean d() {
        return this.a;
    }

    @Override // com.google.common.graph.Network
    public boolean e() {
        return this.c;
    }

    @Override // com.google.common.graph.Network
    public Set f() {
        return this.d.g();
    }

    @Override // com.google.common.graph.Network
    public Set h(Object obj) {
        return p(obj).a();
    }

    @Override // com.google.common.graph.Network
    public boolean l() {
        return this.b;
    }

    @Override // com.google.common.graph.Network
    public EndpointPair m(Object obj) {
        Object objQ = q(obj);
        NetworkConnections networkConnections = (NetworkConnections) this.d.d(objQ);
        Objects.requireNonNull(networkConnections);
        return EndpointPair.h(this, objQ, networkConnections.d(obj));
    }

    public final NetworkConnections p(Object obj) {
        NetworkConnections networkConnections = (NetworkConnections) this.d.d(obj);
        if (networkConnections != null) {
            return networkConnections;
        }
        Preconditions.r(obj);
        u44.a("Node %s is not an element of this graph.", new Object[]{obj});
        return null;
    }

    public final Object q(Object obj) {
        Object objD = this.e.d(obj);
        if (objD != null) {
            return objD;
        }
        Preconditions.r(obj);
        u44.a("Edge %s is not an element of this graph.", new Object[]{obj});
        return null;
    }
}
