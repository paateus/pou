package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public interface Multiset<E> extends Collection<E> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface Entry<E> {
        Object a();

        int getCount();

        String toString();
    }

    int A(Object obj, int i);

    int M(Object obj, int i);

    boolean Q(Object obj, int i, int i2);

    boolean contains(Object obj);

    @Override // java.util.Collection
    boolean containsAll(Collection collection);

    Set entrySet();

    boolean equals(Object obj);

    int hashCode();

    Iterator iterator();

    int j0(Object obj);

    Set n();

    boolean remove(Object obj);

    int size();

    int t(Object obj, int i);
}
