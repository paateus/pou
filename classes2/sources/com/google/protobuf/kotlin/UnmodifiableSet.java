package com.google.protobuf.kotlin;

import defpackage.p61;
import java.util.Collection;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class UnmodifiableSet<E> extends UnmodifiableCollection<E> implements Set<E>, p61 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnmodifiableSet(Collection<? extends E> collection) {
        super(collection);
        collection.getClass();
    }
}
