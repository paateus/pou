package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.PrivateKey;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public abstract class HybridPrivateKey extends Key implements PrivateKey {
    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return e().a();
    }

    public final Bytes c() {
        return e().c();
    }

    @Override // com.google.crypto.tink.Key
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public HybridParameters b() {
        return e().b();
    }

    public abstract HybridPublicKey e();
}
