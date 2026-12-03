package com.unity3d.ads.core.data.model;

import com.google.protobuf.ByteString;
import defpackage.a20;
import defpackage.bn0;
import defpackage.d50;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CoroutineOpportunity implements a20.b {
    public static final Key Key = new Key(null);
    private final ByteString value;

    public CoroutineOpportunity(ByteString byteString) {
        byteString.getClass();
        this.value = byteString;
    }

    @Override // defpackage.a20
    public <R> R fold(R r, bn0 bn0Var) {
        return (R) a20.b.a.a(this, r, bn0Var);
    }

    @Override // a20.b, defpackage.a20
    public <E extends a20.b> E get(a20.c cVar) {
        return (E) a20.b.a.b(this, cVar);
    }

    @Override // a20.b
    public a20.c getKey() {
        return Key;
    }

    public final ByteString getValue() {
        return this.value;
    }

    @Override // defpackage.a20
    public a20 minusKey(a20.c cVar) {
        return a20.b.a.c(this, cVar);
    }

    @Override // defpackage.a20
    public a20 plus(a20 a20Var) {
        return a20.b.a.d(this, a20Var);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Key implements a20.c {
        public /* synthetic */ Key(d50 d50Var) {
            this();
        }

        private Key() {
        }
    }
}
