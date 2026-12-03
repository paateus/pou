package com.google.common.collect;

import java.util.ListIterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingListIterator<E> extends ForwardingIterator<E> implements ListIterator<E> {
    @Override // com.google.common.collect.ForwardingIterator
    /* renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public abstract ListIterator O0();

    @Override // java.util.ListIterator
    public void add(Object obj) {
        O0().add(obj);
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return O0().hasPrevious();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return O0().nextIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return O0().previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return O0().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        O0().set(obj);
    }
}
