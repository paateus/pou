package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class AbstractHashFunction implements HashFunction {
    @Override // com.google.common.hash.HashFunction
    public HashCode b(Object obj, Funnel funnel) {
        return a().h(obj, funnel).i();
    }
}
