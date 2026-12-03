package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.Preconditions;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class SingleRefDataBufferIterator<T> extends DataBufferIterator<T> {
    public Object c;

    @Override // com.google.android.gms.common.data.DataBufferIterator, java.util.Iterator
    public final Object next() {
        boolean zHasNext = hasNext();
        int i = this.b;
        if (!zHasNext) {
            throw new NoSuchElementException("Cannot advance the iterator beyond " + i);
        }
        int i2 = i + 1;
        this.b = i2;
        if (i2 == 0) {
            Object objI = Preconditions.i(this.a.get(0));
            this.c = objI;
            if (!(objI instanceof DataBufferRef)) {
                throw new IllegalStateException("DataBuffer reference of type " + String.valueOf(objI.getClass()) + " is not movable");
            }
        } else {
            ((DataBufferRef) Preconditions.i(this.c)).a(this.b);
        }
        return this.c;
    }
}
