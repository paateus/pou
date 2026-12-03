package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssPrivateKey;
import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.Validators;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPrivateCrtKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class RsaSsaPssSignConscrypt implements PublicKeySign {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility g = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    public static final byte[] h = new byte[0];
    public static final byte[] i = {0};
    public final RSAPrivateCrtKey a;
    public final String b;
    public final PSSParameterSpec c;
    public final byte[] d;
    public final byte[] e;
    public final Provider f;

    public RsaSsaPssSignConscrypt(RSAPrivateCrtKey rSAPrivateCrtKey, RsaSsaPssParameters.HashType hashType, RsaSsaPssParameters.HashType hashType2, int i2, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!g.e()) {
            av3.a("Cannot use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        Validators.c(rSAPrivateCrtKey.getModulus().bitLength());
        Validators.d(rSAPrivateCrtKey.getPublicExponent());
        this.a = rSAPrivateCrtKey;
        this.b = RsaSsaPssVerifyConscrypt.e(hashType);
        this.c = RsaSsaPssVerifyConscrypt.h(hashType, hashType2, i2);
        this.d = bArr;
        this.e = bArr2;
        this.f = provider;
    }

    public static PublicKeySign b(RsaSsaPssPrivateKey rsaSsaPssPrivateKey) {
        return c(rsaSsaPssPrivateKey, RsaSsaPssVerifyConscrypt.b());
    }

    public static PublicKeySign c(RsaSsaPssPrivateKey rsaSsaPssPrivateKey, Provider provider) throws NoSuchAlgorithmException, NoSuchProviderException {
        if (provider == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", provider);
        RsaSsaPssParameters rsaSsaPssParametersB = rsaSsaPssPrivateKey.b();
        return new RsaSsaPssSignConscrypt((RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(rsaSsaPssPrivateKey.e().f(), rsaSsaPssParametersB.e(), rsaSsaPssPrivateKey.m().b(InsecureSecretKeyAccess.a()), rsaSsaPssPrivateKey.k().b(InsecureSecretKeyAccess.a()), rsaSsaPssPrivateKey.l().b(InsecureSecretKeyAccess.a()), rsaSsaPssPrivateKey.i().b(InsecureSecretKeyAccess.a()), rsaSsaPssPrivateKey.j().b(InsecureSecretKeyAccess.a()), rsaSsaPssPrivateKey.g().b(InsecureSecretKeyAccess.a()))), rsaSsaPssParametersB.g(), rsaSsaPssParametersB.c(), rsaSsaPssParametersB.f(), rsaSsaPssPrivateKey.c().d(), rsaSsaPssParametersB.h().equals(RsaSsaPssParameters.Variant.d) ? i : h, provider);
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Signature signature = Signature.getInstance(this.b, this.f);
        signature.initSign(this.a);
        signature.setParameter(this.c);
        signature.update(bArr);
        byte[] bArr2 = this.e;
        if (bArr2.length > 0) {
            signature.update(bArr2);
        }
        byte[] bArrSign = signature.sign();
        byte[] bArr3 = this.d;
        return bArr3.length == 0 ? bArrSign : Bytes.a(bArr3, bArrSign);
    }
}
