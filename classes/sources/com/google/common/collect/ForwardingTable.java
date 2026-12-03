package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingTable<R, C, V> extends ForwardingObject implements Table<R, C, V> {
    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public abstract Table O0();

    @Override // com.google.common.collect.Table
    public void clear() {
        O0().clear();
    }

    @Override // com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        return O0().containsValue(obj);
    }

    @Override // com.google.common.collect.Table
    public boolean equals(Object obj) {
        return obj == this || O0().equals(obj);
    }

    @Override // com.google.common.collect.Table
    public Map f() {
        return O0().f();
    }

    @Override // com.google.common.collect.Table
    public int hashCode() {
        return O0().hashCode();
    }

    @Override // com.google.common.collect.Table
    public Set o() {
        return O0().o();
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return O0().size();
    }

    @Override // com.google.common.collect.Table
    public Collection values() {
        return O0().values();
    }

    @Override // com.google.common.collect.Table
    public Map y0() {
        return O0().y0();
    }
}
