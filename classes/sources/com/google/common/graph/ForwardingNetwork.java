package com.google.common.graph;

import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class ForwardingNetwork<N, E> extends AbstractNetwork<N, E> {
    @Override // com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    public Set a(Object obj) {
        return p().a(obj);
    }

    @Override // com.google.common.graph.Network
    public Set b() {
        return p().b();
    }

    @Override // com.google.common.graph.Network
    public Set c(Object obj) {
        return p().c(obj);
    }

    @Override // com.google.common.graph.Network
    public boolean d() {
        return p().d();
    }

    @Override // com.google.common.graph.Network
    public boolean e() {
        return p().e();
    }

    @Override // com.google.common.graph.Network
    public Set f() {
        return p().f();
    }

    @Override // com.google.common.graph.Network
    public Set h(Object obj) {
        return p().h(obj);
    }

    @Override // com.google.common.graph.Network
    public boolean l() {
        return p().l();
    }

    @Override // com.google.common.graph.Network
    public EndpointPair m(Object obj) {
        return p().m(obj);
    }

    public abstract Network p();
}
