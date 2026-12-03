package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingMapEntry<K, V> extends ForwardingObject implements Map.Entry<K, V> {
    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: P0 */
    public abstract Map.Entry O0();

    public boolean Q0(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (Objects.a(getKey(), entry.getKey()) && Objects.a(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        return O0().equals(obj);
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return O0().getKey();
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return O0().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return O0().hashCode();
    }

    public Object setValue(Object obj) {
        return O0().setValue(obj);
    }
}
