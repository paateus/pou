package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Queue;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class ConsumingQueueIterator<T> extends AbstractIterator<T> {
    public final Queue c;

    public ConsumingQueueIterator(Queue queue) {
        this.c = (Queue) Preconditions.r(queue);
    }

    @Override // com.google.common.collect.AbstractIterator
    public Object b() {
        return this.c.isEmpty() ? c() : this.c.remove();
    }
}
