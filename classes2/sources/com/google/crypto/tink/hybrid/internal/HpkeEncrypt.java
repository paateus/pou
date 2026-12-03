package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.hybrid.HpkePublicKey;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class HpkeEncrypt implements HybridEncrypt {
    public static final byte[] f = new byte[0];
    public final byte[] a;
    public final HpkeKem b;
    public final HpkeKdf c;
    public final HpkeAead d;
    public final byte[] e;

    public HpkeEncrypt(Bytes bytes, HpkeKem hpkeKem, HpkeKdf hpkeKdf, HpkeAead hpkeAead, Bytes bytes2) {
        this.a = bytes.d();
        this.b = hpkeKem;
        this.c = hpkeKdf;
        this.d = hpkeAead;
        this.e = bytes2.d();
    }

    public static HybridEncrypt a(HpkePublicKey hpkePublicKey) {
        HpkeParameters hpkeParametersB = hpkePublicKey.b();
        return new HpkeEncrypt(hpkePublicKey.i(), HpkePrimitiveFactory.c(hpkeParametersB.e()), HpkePrimitiveFactory.b(hpkeParametersB.d()), HpkePrimitiveFactory.a(hpkeParametersB.c()), hpkePublicKey.c());
    }
}
