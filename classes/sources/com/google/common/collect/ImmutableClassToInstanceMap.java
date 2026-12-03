package com.google.common.collect;

import com.google.common.collect.ImmutableMap;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class ImmutableClassToInstanceMap<B> extends ForwardingMap<Class<? extends B>, B> implements ClassToInstanceMap<B>, Serializable {
    public static final ImmutableClassToInstanceMap b = new ImmutableClassToInstanceMap(ImmutableMap.n());
    public final ImmutableMap a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder<B> {
        public final ImmutableMap.Builder a = ImmutableMap.a();
    }

    public ImmutableClassToInstanceMap(ImmutableMap immutableMap) {
        this.a = immutableMap;
    }

    public static ImmutableClassToInstanceMap Q0() {
        return b;
    }

    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    public Map P0() {
        return this.a;
    }

    public Object readResolve() {
        return isEmpty() ? Q0() : this;
    }
}
