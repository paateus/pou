package com.google.common.collect;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingIterator<T> extends ForwardingObject implements Iterator<T> {
    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public abstract Iterator O0();

    @Override // java.util.Iterator
    public boolean hasNext() {
        return O0().hasNext();
    }

    public Object next() {
        return O0().next();
    }

    public void remove() {
        O0().remove();
    }
}
