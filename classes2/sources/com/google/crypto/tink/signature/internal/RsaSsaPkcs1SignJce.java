package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1PrivateKey;
import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce;
import com.google.crypto.tink.subtle.Validators;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.i71;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class RsaSsaPkcs1SignJce implements PublicKeySign {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility g = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    public static final byte[] h = new byte[0];
    public static final byte[] i = {0};
    public static final byte[] j = {1, 2, 3};
    public final RSAPrivateCrtKey a;
    public final String b;
    public final byte[] c;
    public final byte[] d;
    public final PublicKeyVerify e;
    public Provider f;

    public RsaSsaPkcs1SignJce(RSAPrivateCrtKey rSAPrivateCrtKey, RsaSsaPkcs1Parameters.HashType hashType, byte[] bArr, byte[] bArr2, PublicKeyVerify publicKeyVerify, Provider provider) throws GeneralSecurityException {
        if (!g.e()) {
            av3.a("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        e(hashType);
        Validators.c(rSAPrivateCrtKey.getModulus().bitLength());
        Validators.d(rSAPrivateCrtKey.getPublicExponent());
        this.a = rSAPrivateCrtKey;
        this.b = RsaSsaPkcs1VerifyConscrypt.e(hashType);
        this.c = bArr;
        this.d = bArr2;
        this.e = publicKeyVerify;
        this.f = provider;
    }

    public static PublicKeySign b(RsaSsaPkcs1PrivateKey rsaSsaPkcs1PrivateKey) {
        return c(rsaSsaPkcs1PrivateKey, RsaSsaPkcs1VerifyConscrypt.b());
    }

    public static PublicKeySign c(RsaSsaPkcs1PrivateKey rsaSsaPkcs1PrivateKey, Provider provider) {
        RsaSsaPkcs1SignJce rsaSsaPkcs1SignJce = new RsaSsaPkcs1SignJce((RSAPrivateCrtKey) (provider != null ? KeyFactory.getInstance("RSA", provider) : (KeyFactory) EngineFactory.h.a("RSA")).generatePrivate(new RSAPrivateCrtKeySpec(rsaSsaPkcs1PrivateKey.e().f(), rsaSsaPkcs1PrivateKey.b().e(), rsaSsaPkcs1PrivateKey.m().b(InsecureSecretKeyAccess.a()), rsaSsaPkcs1PrivateKey.k().b(InsecureSecretKeyAccess.a()), rsaSsaPkcs1PrivateKey.l().b(InsecureSecretKeyAccess.a()), rsaSsaPkcs1PrivateKey.i().b(InsecureSecretKeyAccess.a()), rsaSsaPkcs1PrivateKey.j().b(InsecureSecretKeyAccess.a()), rsaSsaPkcs1PrivateKey.g().b(InsecureSecretKeyAccess.a()))), rsaSsaPkcs1PrivateKey.b().c(), rsaSsaPkcs1PrivateKey.c().d(), rsaSsaPkcs1PrivateKey.b().f().equals(RsaSsaPkcs1Parameters.Variant.d) ? i : h, provider != null ? RsaSsaPkcs1VerifyConscrypt.d(rsaSsaPkcs1PrivateKey.e(), provider) : RsaSsaPkcs1VerifyJce.b(rsaSsaPkcs1PrivateKey.e()), provider);
        rsaSsaPkcs1SignJce.a(j);
        return rsaSsaPkcs1SignJce;
    }

    public static void e(RsaSsaPkcs1Parameters.HashType hashType) throws GeneralSecurityException {
        if (hashType == RsaSsaPkcs1Parameters.HashType.b || hashType == RsaSsaPkcs1Parameters.HashType.c || hashType == RsaSsaPkcs1Parameters.HashType.d) {
            return;
        }
        i71.a("Unsupported hash: ", hashType);
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] bArr) throws GeneralSecurityException {
        Signature signatureD = d();
        signatureD.initSign(this.a);
        signatureD.update(bArr);
        byte[] bArr2 = this.d;
        if (bArr2.length > 0) {
            signatureD.update(bArr2);
        }
        byte[] bArrSign = signatureD.sign();
        byte[] bArr3 = this.c;
        if (bArr3.length > 0) {
            bArrSign = Bytes.a(bArr3, bArrSign);
        }
        try {
            this.e.a(bArrSign, bArr);
            return bArrSign;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("RSA signature computation error", e);
        }
    }

    public final Signature d() {
        Provider provider = this.f;
        return provider != null ? Signature.getInstance(this.b, provider) : (Signature) EngineFactory.d.a(this.b);
    }
}
