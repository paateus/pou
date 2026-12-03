package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.HybridDecrypt;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.hybrid.HpkePrivateKey;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class HpkeDecrypt implements HybridDecrypt {
    public static final byte[] g = new byte[0];
    public final HpkeKemPrivateKey a;
    public final HpkeKem b;
    public final HpkeKdf c;
    public final HpkeAead d;
    public final int e;
    public final byte[] f;

    public HpkeDecrypt(HpkeKemPrivateKey hpkeKemPrivateKey, HpkeKem hpkeKem, HpkeKdf hpkeKdf, HpkeAead hpkeAead, int i, Bytes bytes) {
        this.a = hpkeKemPrivateKey;
        this.b = hpkeKem;
        this.c = hpkeKdf;
        this.d = hpkeAead;
        this.e = i;
        this.f = bytes.d();
    }

    public static HybridDecrypt a(HpkePrivateKey hpkePrivateKey) throws GeneralSecurityException {
        HpkeParameters hpkeParametersB = hpkePrivateKey.b();
        return new HpkeDecrypt(b(hpkePrivateKey), HpkePrimitiveFactory.c(hpkeParametersB.e()), HpkePrimitiveFactory.b(hpkeParametersB.d()), HpkePrimitiveFactory.a(hpkeParametersB.c()), c(hpkeParametersB.e()), hpkePrivateKey.c());
    }

    public static HpkeKemPrivateKey b(HpkePrivateKey hpkePrivateKey) throws GeneralSecurityException {
        HpkeParameters.KemId kemIdE = hpkePrivateKey.b().e();
        if (kemIdE.equals(HpkeParameters.KemId.f) || kemIdE == HpkeParameters.KemId.c || kemIdE == HpkeParameters.KemId.d || kemIdE == HpkeParameters.KemId.e) {
            return new HpkeKemPrivateKey(Bytes.a(hpkePrivateKey.i().d(InsecureSecretKeyAccess.a())), hpkePrivateKey.e().i());
        }
        av3.a("Unrecognized HPKE KEM identifier");
        return null;
    }

    public static int c(HpkeParameters.KemId kemId) throws GeneralSecurityException {
        if (kemId.equals(HpkeParameters.KemId.f)) {
            return 32;
        }
        if (kemId == HpkeParameters.KemId.c) {
            return 65;
        }
        if (kemId == HpkeParameters.KemId.d) {
            return 97;
        }
        if (kemId == HpkeParameters.KemId.e) {
            return Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE;
        }
        av3.a("Unrecognized HPKE KEM identifier");
        return 0;
    }
}
