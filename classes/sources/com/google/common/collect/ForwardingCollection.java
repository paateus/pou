package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingCollection<E> extends ForwardingObject implements Collection<E> {
    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public abstract Collection P0();

    public boolean add(Object obj) {
        return O0().add(obj);
    }

    public boolean addAll(Collection<? extends E> collection) {
        return O0().addAll(collection);
    }

    public void clear() {
        O0().clear();
    }

    public boolean contains(Object obj) {
        return O0().contains(obj);
    }

    public boolean containsAll(Collection<?> collection) {
        return O0().containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return O0().isEmpty();
    }

    public Iterator<E> iterator() {
        return O0().iterator();
    }

    public boolean remove(Object obj) {
        return O0().remove(obj);
    }

    public boolean removeAll(Collection<?> collection) {
        return O0().removeAll(collection);
    }

    public boolean retainAll(Collection<?> collection) {
        return O0().retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return O0().size();
    }

    public boolean standardAddAll(Collection<? extends E> collection) {
        return Iterators.a(this, collection.iterator());
    }

    public boolean standardContainsAll(Collection<?> collection) {
        return Collections2.b(this, collection);
    }

    public boolean standardRetainAll(Collection<?> collection) {
        return Iterators.F(iterator(), collection);
    }

    public Object[] standardToArray() {
        return toArray(new Object[size()]);
    }

    public String standardToString() {
        return Collections2.i(this);
    }

    public Object[] toArray() {
        return O0().toArray();
    }

    public <T> T[] toArray(T[] tArr) {
        return (T[]) O0().toArray(tArr);
    }

    public <T> T[] standardToArray(T[] tArr) {
        return (T[]) ObjectArrays.i(this, tArr);
    }
}
