package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.Serialization;
import defpackage.ww;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements SetMultimap<K, V> {
    private static final long serialVersionUID = 0;
    public final transient ImmutableSet h;
    public transient ImmutableSet i;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder<K, V> extends ImmutableMultimap.Builder<K, V> {
        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public Collection b() {
            return Platform.g();
        }

        public ImmutableSetMultimap e() {
            Collection collectionEntrySet = this.a.entrySet();
            Comparator comparator = this.b;
            if (comparator != null) {
                collectionEntrySet = Ordering.a(comparator).h().b(collectionEntrySet);
            }
            return ImmutableSetMultimap.B(collectionEntrySet, this.c);
        }

        public Builder f(Object obj, Iterable iterable) {
            super.d(obj, iterable);
            return this;
        }

        public Builder g(Object obj, Object... objArr) {
            return f(obj, Arrays.asList(objArr));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
        public final transient ImmutableSetMultimap c;

        public EntrySet(ImmutableSetMultimap immutableSetMultimap) {
            this.c = immutableSetMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.c.C0(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean h() {
            return false;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        /* renamed from: i */
        public UnmodifiableIterator iterator() {
            return this.c.i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.c.size();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SetFieldSettersHolder {
        public static final Serialization.FieldSetter a = Serialization.a(ImmutableSetMultimap.class, "emptySet");

        private SetFieldSettersHolder() {
        }
    }

    public ImmutableSetMultimap(ImmutableMap immutableMap, int i, Comparator comparator) {
        super(immutableMap, i);
        this.h = z(comparator);
    }

    public static ImmutableSetMultimap B(Collection collection, Comparator comparator) {
        if (collection.isEmpty()) {
            return D();
        }
        ImmutableMap.Builder builder = new ImmutableMap.Builder(collection.size());
        Iterator it = collection.iterator();
        int size = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            ImmutableSet immutableSetG = G(comparator, (Collection) entry.getValue());
            if (!immutableSetG.isEmpty()) {
                builder.g(key, immutableSetG);
                size += immutableSetG.size();
            }
        }
        return new ImmutableSetMultimap(builder.d(), size, comparator);
    }

    public static ImmutableSetMultimap D() {
        return EmptyImmutableSetMultimap.j;
    }

    public static ImmutableSet G(Comparator comparator, Collection collection) {
        return comparator == null ? ImmutableSet.w(collection) : ImmutableSortedSet.K(comparator, collection);
    }

    public static ImmutableSet.Builder H(Comparator comparator) {
        return comparator == null ? new ImmutableSet.Builder() : new ImmutableSortedSet.Builder(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, ClassNotFoundException, IOException, IllegalArgumentException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            ww.a("Invalid key count ", i);
            return;
        }
        ImmutableMap.Builder builderA = ImmutableMap.a();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object object = objectInputStream.readObject();
            int i4 = objectInputStream.readInt();
            if (i4 <= 0) {
                ww.a("Invalid value count ", i4);
                return;
            }
            ImmutableSet.Builder builderH = H(comparator);
            for (int i5 = 0; i5 < i4; i5++) {
                builderH.e(objectInputStream.readObject());
            }
            ImmutableSet immutableSetM = builderH.m();
            if (immutableSetM.size() != i4) {
                throw new InvalidObjectException("Duplicate key-value pairs exist for key " + object);
            }
            builderA.g(object, immutableSetM);
            i2 += i4;
        }
        try {
            ImmutableMultimap.FieldSettersHolder.a.b(this, builderA.d());
            ImmutableMultimap.FieldSettersHolder.b.a(this, i2);
            SetFieldSettersHolder.a.b(this, z(comparator));
        } catch (IllegalArgumentException e) {
            throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(F());
        Serialization.j(this, objectOutputStream);
    }

    public static Builder y() {
        return new Builder();
    }

    public static ImmutableSet z(Comparator comparator) {
        return comparator == null ? ImmutableSet.C() : ImmutableSortedSet.R(comparator);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public ImmutableSet d() {
        ImmutableSet immutableSet = this.i;
        if (immutableSet != null) {
            return immutableSet;
        }
        EntrySet entrySet = new EntrySet(this);
        this.i = entrySet;
        return entrySet;
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public ImmutableSet get(Object obj) {
        return (ImmutableSet) MoreObjects.a((ImmutableSet) this.f.get(obj), this.h);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final ImmutableSet a(Object obj) {
        throw new UnsupportedOperationException();
    }

    public Comparator F() {
        ImmutableSet immutableSet = this.h;
        if (immutableSet instanceof ImmutableSortedSet) {
            return ((ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }
}
