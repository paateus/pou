package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class PrimitiveConstructor<KeyT extends Key, PrimitiveT> {
    public final Class a;
    public final Class b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface PrimitiveConstructionFunction<KeyT extends Key, PrimitiveT> {
        Object a(Key key);
    }

    public PrimitiveConstructor(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static PrimitiveConstructor b(final PrimitiveConstructionFunction primitiveConstructionFunction, Class cls, Class cls2) {
        return new PrimitiveConstructor<Key, Object>(cls, cls2) { // from class: com.google.crypto.tink.internal.PrimitiveConstructor.1
            @Override // com.google.crypto.tink.internal.PrimitiveConstructor
            public Object a(Key key) {
                return primitiveConstructionFunction.a(key);
            }
        };
    }

    public abstract Object a(Key key);

    public Class c() {
        return this.a;
    }

    public Class d() {
        return this.b;
    }
}
