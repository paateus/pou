package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.Enums;
import com.google.crypto.tink.subtle.SubtleUtil;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECPrivateKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class EcdsaSignJce implements PublicKeySign {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility g = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    public static final byte[] h = new byte[0];
    public static final byte[] i = {0};
    public final ECPrivateKey a;
    public final String b;
    public final EllipticCurves.EcdsaEncoding c;
    public final byte[] d;
    public final byte[] e;
    public final Provider f;

    public EcdsaSignJce(ECPrivateKey eCPrivateKey, Enums.HashType hashType, EllipticCurves.EcdsaEncoding ecdsaEncoding, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!g.e()) {
            av3.a("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
            throw null;
        }
        this.a = eCPrivateKey;
        this.b = SubtleUtil.g(hashType);
        this.c = ecdsaEncoding;
        this.d = bArr;
        this.e = bArr2;
        this.f = provider;
    }

    public static PublicKeySign b(EcdsaPrivateKey ecdsaPrivateKey) {
        return c(ecdsaPrivateKey, ConscryptUtil.a());
    }

    public static PublicKeySign c(EcdsaPrivateKey ecdsaPrivateKey, Provider provider) {
        return new EcdsaSignJce((ECPrivateKey) (provider != null ? KeyFactory.getInstance("EC", provider) : (KeyFactory) EngineFactory.h.a("EC")).generatePrivate(new ECPrivateKeySpec(ecdsaPrivateKey.h().b(InsecureSecretKeyAccess.a()), EllipticCurves.i((EllipticCurves.CurveType) EcdsaVerifyJce.l.c(ecdsaPrivateKey.b().c())))), (Enums.HashType) EcdsaVerifyJce.j.c(ecdsaPrivateKey.b().d()), (EllipticCurves.EcdsaEncoding) EcdsaVerifyJce.k.c(ecdsaPrivateKey.b().e()), ecdsaPrivateKey.c().d(), ecdsaPrivateKey.b().f().equals(EcdsaParameters.Variant.d) ? i : h, provider);
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] bArr) throws GeneralSecurityException {
        Signature signatureD = d(this.b);
        signatureD.initSign(this.a);
        signatureD.update(bArr);
        byte[] bArr2 = this.e;
        if (bArr2.length > 0) {
            signatureD.update(bArr2);
        }
        byte[] bArrSign = signatureD.sign();
        if (this.c == EllipticCurves.EcdsaEncoding.IEEE_P1363) {
            bArrSign = EllipticCurves.c(bArrSign, EllipticCurves.f(this.a.getParams().getCurve()) * 2);
        }
        byte[] bArr3 = this.d;
        return bArr3.length == 0 ? bArrSign : Bytes.a(bArr3, bArrSign);
    }

    public final Signature d(String str) {
        Provider provider = this.f;
        return provider != null ? Signature.getInstance(str, provider) : (Signature) EngineFactory.d.a(str);
    }
}
