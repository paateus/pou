package com.google.common.graph;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Multiset;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class DirectedMultiNetworkConnections<N, E> extends AbstractDirectedNetworkConnections<N, E> {
    public transient Reference d;
    public transient Reference e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.graph.DirectedMultiNetworkConnections$1, reason: invalid class name */
    class AnonymousClass1 extends MultiEdgesConnecting<Object> {
        public final /* synthetic */ Object c;
        public final /* synthetic */ DirectedMultiNetworkConnections d;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.d.i().j0(this.c);
        }
    }

    public static Object g(Reference reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    @Override // com.google.common.graph.NetworkConnections
    public Set b() {
        return Collections.unmodifiableSet(i().n());
    }

    @Override // com.google.common.graph.NetworkConnections
    public Set c() {
        return Collections.unmodifiableSet(h().n());
    }

    public final Multiset h() {
        Multiset multiset = (Multiset) g(this.d);
        if (multiset != null) {
            return multiset;
        }
        HashMultiset hashMultisetO = HashMultiset.o(this.a.values());
        this.d = new SoftReference(hashMultisetO);
        return hashMultisetO;
    }

    public final Multiset i() {
        Multiset multiset = (Multiset) g(this.e);
        if (multiset != null) {
            return multiset;
        }
        HashMultiset hashMultisetO = HashMultiset.o(this.b.values());
        this.e = new SoftReference(hashMultisetO);
        return hashMultisetO;
    }
}
