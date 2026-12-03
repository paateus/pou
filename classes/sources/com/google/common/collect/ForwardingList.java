package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingList<E> extends ForwardingCollection<E> implements List<E> {
    @Override // com.google.common.collect.ForwardingCollection
    /* renamed from: Q0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract List O0();

    public void add(int i, Object obj) {
        P0().add(i, obj);
    }

    public boolean addAll(int i, Collection collection) {
        return P0().addAll(i, collection);
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return obj == this || P0().equals(obj);
    }

    @Override // java.util.List
    public Object get(int i) {
        return P0().get(i);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return P0().hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return P0().indexOf(obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return P0().lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return P0().listIterator();
    }

    @Override // java.util.List
    public Object remove(int i) {
        return P0().remove(i);
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        return P0().set(i, obj);
    }

    @Override // java.util.List
    public List subList(int i, int i2) {
        return P0().subList(i, i2);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i) {
        return P0().listIterator(i);
    }
}
