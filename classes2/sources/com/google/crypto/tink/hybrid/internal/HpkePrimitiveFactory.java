package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.subtle.EllipticCurves;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HpkePrimitiveFactory {
    private HpkePrimitiveFactory() {
    }

    public static HpkeAead a(HpkeParameters.AeadId aeadId) {
        if (aeadId == HpkeParameters.AeadId.c) {
            return new AesGcmHpkeAead(16);
        }
        if (aeadId == HpkeParameters.AeadId.d) {
            return new AesGcmHpkeAead(32);
        }
        if (aeadId == HpkeParameters.AeadId.e) {
            return new ChaCha20Poly1305HpkeAead();
        }
        kn.a("Unrecognized HPKE AEAD identifier");
        return null;
    }

    public static HpkeKdf b(HpkeParameters.KdfId kdfId) {
        if (kdfId == HpkeParameters.KdfId.c) {
            return new HkdfHpkeKdf("HmacSha256");
        }
        if (kdfId == HpkeParameters.KdfId.d) {
            return new HkdfHpkeKdf("HmacSha384");
        }
        if (kdfId == HpkeParameters.KdfId.e) {
            return new HkdfHpkeKdf("HmacSha512");
        }
        kn.a("Unrecognized HPKE KDF identifier");
        return null;
    }

    public static HpkeKem c(HpkeParameters.KemId kemId) {
        if (kemId == HpkeParameters.KemId.f) {
            return new X25519HpkeKem(new HkdfHpkeKdf("HmacSha256"));
        }
        if (kemId == HpkeParameters.KemId.c) {
            return NistCurvesHpkeKem.a(EllipticCurves.CurveType.NIST_P256);
        }
        if (kemId == HpkeParameters.KemId.d) {
            return NistCurvesHpkeKem.a(EllipticCurves.CurveType.NIST_P384);
        }
        if (kemId == HpkeParameters.KemId.e) {
            return NistCurvesHpkeKem.a(EllipticCurves.CurveType.NIST_P521);
        }
        kn.a("Unrecognized HPKE KEM identifier");
        return null;
    }
}
