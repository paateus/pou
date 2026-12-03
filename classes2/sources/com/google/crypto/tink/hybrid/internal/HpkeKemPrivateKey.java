package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public class HpkeKemPrivateKey {
    public final Bytes a;
    public final Bytes b;

    public HpkeKemPrivateKey(Bytes bytes, Bytes bytes2) {
        this.a = bytes;
        this.b = bytes2;
    }
}
