package com.google.common.graph;

import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public interface ValueGraph<N, V> extends BaseGraph<N> {
    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    Set a(Object obj);

    @Override // com.google.common.graph.BaseGraph
    Set b();

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    Set c(Object obj);

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    boolean d();

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    boolean e();

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    Set f();

    @Override // com.google.common.graph.BaseGraph
    int g(Object obj);

    @Override // com.google.common.graph.BaseGraph
    Set h(Object obj);

    @Override // com.google.common.graph.BaseGraph
    int i(Object obj);

    @Override // com.google.common.graph.BaseGraph
    int j(Object obj);

    Object n(Object obj, Object obj2, Object obj3);
}
