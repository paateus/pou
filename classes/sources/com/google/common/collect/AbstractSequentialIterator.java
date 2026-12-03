package com.google.common.collect;

import defpackage.nl3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class AbstractSequentialIterator<T> extends UnmodifiableIterator<T> {
    public Object a;

    public AbstractSequentialIterator(Object obj) {
        this.a = obj;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.a;
        if (obj != null) {
            this.a = a(obj);
            return obj;
        }
        nl3.a();
        return null;
    }
}
