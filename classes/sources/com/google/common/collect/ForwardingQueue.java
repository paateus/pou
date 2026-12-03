package com.google.common.collect;

import java.util.Queue;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingQueue<E> extends ForwardingCollection<E> implements Queue<E> {
    @Override // com.google.common.collect.ForwardingCollection
    /* renamed from: Q0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract Queue O0();

    @Override // java.util.Queue
    @ParametricNullness
    public E element() {
        return (E) P0().element();
    }

    public boolean offer(@ParametricNullness E e) {
        return P0().offer(e);
    }

    @Override // java.util.Queue
    public E peek() {
        return (E) P0().peek();
    }

    @Override // java.util.Queue
    public E poll() {
        return (E) P0().poll();
    }

    @Override // java.util.Queue
    @ParametricNullness
    public E remove() {
        return (E) P0().remove();
    }
}
