package com.google.common.cache;

import com.google.common.cache.LocalCache;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
interface ReferenceEntry<K, V> {
    ReferenceEntry d();

    LocalCache.ValueReference e();

    int f();

    Object getKey();

    ReferenceEntry i();

    void j(LocalCache.ValueReference valueReference);

    long k();

    void n(long j);

    ReferenceEntry o();

    long p();

    void q(long j);

    ReferenceEntry r();

    void s(ReferenceEntry referenceEntry);

    void t(ReferenceEntry referenceEntry);

    void v(ReferenceEntry referenceEntry);

    void w(ReferenceEntry referenceEntry);

    ReferenceEntry x();
}
