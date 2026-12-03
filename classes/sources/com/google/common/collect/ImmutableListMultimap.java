package com.google.common.collect;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import defpackage.ww;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements ListMultimap<K, V> {
    private static final long serialVersionUID = 0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder<K, V> extends ImmutableMultimap.Builder<K, V> {
        public ImmutableListMultimap e() {
            return (ImmutableListMultimap) super.a();
        }

        public Builder f(Object obj, Object obj2) {
            super.c(obj, obj2);
            return this;
        }
    }

    public ImmutableListMultimap(ImmutableMap immutableMap, int i) {
        super(immutableMap, i);
    }

    public static ImmutableListMultimap B() {
        return EmptyImmutableListMultimap.h;
    }

    public static ImmutableListMultimap C(Object obj, Object obj2) {
        Builder builderY = y();
        builderY.f(obj, obj2);
        return builderY.e();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, ClassNotFoundException, IOException, IllegalArgumentException {
        objectInputStream.defaultReadObject();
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
            ImmutableList.Builder builderQ = ImmutableList.q();
            for (int i5 = 0; i5 < i4; i5++) {
                builderQ.a(objectInputStream.readObject());
            }
            builderA.g(object, builderQ.k());
            i2 += i4;
        }
        try {
            ImmutableMultimap.FieldSettersHolder.a.b(this, builderA.d());
            ImmutableMultimap.FieldSettersHolder.b.a(this, i2);
        } catch (IllegalArgumentException e) {
            throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        Serialization.j(this, objectOutputStream);
    }

    public static Builder y() {
        return new Builder();
    }

    public static ImmutableListMultimap z(Collection collection, Comparator comparator) {
        if (collection.isEmpty()) {
            return B();
        }
        ImmutableMap.Builder builder = new ImmutableMap.Builder(collection.size());
        Iterator it = collection.iterator();
        int size = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Collection collection2 = (Collection) entry.getValue();
            ImmutableList immutableListV = comparator == null ? ImmutableList.v(collection2) : ImmutableList.H(comparator, collection2);
            if (!immutableListV.isEmpty()) {
                builder.g(key, immutableListV);
                size += immutableListV.size();
            }
        }
        return new ImmutableListMultimap(builder.d(), size);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public ImmutableList get(Object obj) {
        ImmutableList immutableList = (ImmutableList) this.f.get(obj);
        return immutableList == null ? ImmutableList.B() : immutableList;
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final ImmutableList a(Object obj) {
        throw new UnsupportedOperationException();
    }
}
