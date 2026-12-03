package com.google.common.collect;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingMap<K, V> extends ForwardingObject implements Map<K, V> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public abstract class StandardEntrySet extends Maps.EntrySet<K, V> {
        public final /* synthetic */ ForwardingMap a;

        @Override // com.google.common.collect.Maps.EntrySet
        public Map f() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class StandardKeySet extends Maps.KeySet<K, V> {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class StandardValues extends Maps.Values<K, V> {
    }

    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: P0 */
    public abstract Map O0();

    public void clear() {
        O0().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return O0().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return O0().containsValue(obj);
    }

    public Set entrySet() {
        return O0().entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return obj == this || O0().equals(obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return O0().get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return O0().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return O0().isEmpty();
    }

    public Set keySet() {
        return O0().keySet();
    }

    public Object put(Object obj, Object obj2) {
        return O0().put(obj, obj2);
    }

    public void putAll(Map map) {
        O0().putAll(map);
    }

    public Object remove(Object obj) {
        return O0().remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return O0().size();
    }

    public String standardToString() {
        return Maps.M(this);
    }

    public Collection values() {
        return O0().values();
    }
}
