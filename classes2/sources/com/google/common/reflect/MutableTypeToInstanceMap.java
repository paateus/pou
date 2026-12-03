package com.google.common.reflect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ForwardingMap;
import com.google.common.collect.ForwardingMapEntry;
import com.google.common.collect.ForwardingSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import com.google.common.reflect.MutableTypeToInstanceMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
public final class MutableTypeToInstanceMap<B> extends ForwardingMap<TypeToken<? extends B>, B> implements TypeToInstanceMap<B> {
    public final Map a = Maps.A();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class UnmodifiableEntry<K, V> extends ForwardingMapEntry<K, V> {
        public final Map.Entry a;

        public UnmodifiableEntry(Map.Entry entry) {
            this.a = (Map.Entry) Preconditions.r(entry);
        }

        public static /* synthetic */ UnmodifiableEntry R0(Map.Entry entry) {
            return new UnmodifiableEntry(entry);
        }

        public static Iterator T0(Iterator it) {
            return Iterators.J(it, new Function() { // from class: com.google.common.reflect.a
                public final Object apply(Object obj) {
                    return MutableTypeToInstanceMap.UnmodifiableEntry.R0((Map.Entry) obj);
                }
            });
        }

        public static Set U0(final Set set) {
            return new ForwardingSet<Map.Entry<Object, Object>>() { // from class: com.google.common.reflect.MutableTypeToInstanceMap.UnmodifiableEntry.1
                /* renamed from: Q0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Set P0() {
                    return set;
                }

                public Iterator iterator() {
                    return UnmodifiableEntry.T0(super/*com.google.common.collect.ForwardingCollection*/.iterator());
                }

                public Object[] toArray() {
                    return standardToArray();
                }

                public Object[] toArray(Object[] objArr) {
                    return standardToArray(objArr);
                }
            };
        }

        /* renamed from: P0, reason: merged with bridge method [inline-methods] */
        public Map.Entry O0() {
            return this.a;
        }

        public Object setValue(Object obj) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public Map O0() {
        return this.a;
    }

    @Override // java.util.Map
    /* renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public Object put(TypeToken typeToken, Object obj) {
        throw new UnsupportedOperationException("Please use putInstance() instead.");
    }

    @Override // java.util.Map
    public Set entrySet() {
        return UnmodifiableEntry.U0(super.entrySet());
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        throw new UnsupportedOperationException("Please use putInstance() instead.");
    }
}
