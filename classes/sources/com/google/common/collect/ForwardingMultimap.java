package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingMultimap<K, V> extends ForwardingObject implements Multimap<K, V> {
    @Override // com.google.common.collect.Multimap
    public boolean C0(Object obj, Object obj2) {
        return P0().C0(obj, obj2);
    }

    @Override // com.google.common.collect.ForwardingObject
    public abstract Multimap P0();

    public Collection a(Object obj) {
        return P0().a(obj);
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        P0().clear();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return P0().containsKey(obj);
    }

    @Override // com.google.common.collect.Multimap
    public Collection d() {
        return P0().d();
    }

    @Override // com.google.common.collect.Multimap
    public boolean equals(Object obj) {
        return obj == this || P0().equals(obj);
    }

    public Collection get(Object obj) {
        return P0().get(obj);
    }

    @Override // com.google.common.collect.Multimap
    public Multiset h0() {
        return P0().h0();
    }

    @Override // com.google.common.collect.Multimap
    public int hashCode() {
        return P0().hashCode();
    }

    @Override // com.google.common.collect.Multimap
    public boolean isEmpty() {
        return P0().isEmpty();
    }

    @Override // com.google.common.collect.Multimap
    public Set keySet() {
        return P0().keySet();
    }

    @Override // com.google.common.collect.Multimap
    public boolean put(Object obj, Object obj2) {
        return P0().put(obj, obj2);
    }

    @Override // com.google.common.collect.Multimap
    public boolean remove(Object obj, Object obj2) {
        return P0().remove(obj, obj2);
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return P0().size();
    }

    @Override // com.google.common.collect.Multimap
    public Map z0() {
        return P0().z0();
    }
}
