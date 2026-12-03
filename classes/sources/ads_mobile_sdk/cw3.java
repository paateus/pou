package ads_mobile_sdk;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cw3<E> implements Iterator<E>, p61 {
    private final /* synthetic */ Iterator<E> a;

    /* JADX WARN: Multi-variable type inference failed */
    public cw3(Iterator<? extends E> it) {
        it.getClass();
        this.a = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public E next() {
        return this.a.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
