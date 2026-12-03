package com.google.common.collect;

import com.google.common.collect.Multisets;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingMultiset<E> extends ForwardingCollection<E> implements Multiset<E> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class StandardElementSet extends Multisets.ElementSet<E> {
        public final /* synthetic */ ForwardingMultiset a;

        @Override // com.google.common.collect.Multisets.ElementSet
        public Multiset f() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Multisets.e(f().entrySet().iterator());
        }
    }

    @Override // com.google.common.collect.Multiset
    public int A(Object obj, int i) {
        return P0().A(obj, i);
    }

    @Override // com.google.common.collect.Multiset
    public int M(Object obj, int i) {
        return P0().M(obj, i);
    }

    @Override // com.google.common.collect.Multiset
    public boolean Q(Object obj, int i, int i2) {
        return P0().Q(obj, i, i2);
    }

    @Override // com.google.common.collect.ForwardingCollection
    /* renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public abstract Multiset O0();

    public Set entrySet() {
        return P0().entrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public boolean equals(Object obj) {
        return obj == this || P0().equals(obj);
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public int hashCode() {
        return P0().hashCode();
    }

    @Override // com.google.common.collect.Multiset
    public int j0(Object obj) {
        return P0().j0(obj);
    }

    public Set n() {
        return P0().n();
    }

    @Override // com.google.common.collect.Multiset
    public int t(Object obj, int i) {
        return P0().t(obj, i);
    }
}
