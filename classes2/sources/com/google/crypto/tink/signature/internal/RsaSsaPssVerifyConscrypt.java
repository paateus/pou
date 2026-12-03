package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssPublicKey;
import com.google.crypto.tink.subtle.Validators;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.jq0;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPublicKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class RsaSsaPssVerifyConscrypt implements PublicKeyVerify {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility g = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    public static final byte[] h = new byte[0];
    public static final byte[] i = {0};
    public final RSAPublicKey a;
    public final String b;
    public final PSSParameterSpec c;
    public final byte[] d;
    public final byte[] e;
    public final Provider f;

    public RsaSsaPssVerifyConscrypt(RSAPublicKey rSAPublicKey, RsaSsaPssParameters.HashType hashType, RsaSsaPssParameters.HashType hashType2, int i2, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!g.e()) {
            av3.a("Cannot use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        if (!hashType.equals(hashType2)) {
            av3.a("sigHash and mgf1Hash must be the same");
            throw null;
        }
        Validators.c(rSAPublicKey.getModulus().bitLength());
        Validators.d(rSAPublicKey.getPublicExponent());
        this.a = rSAPublicKey;
        this.b = e(hashType);
        this.c = h(hashType, hashType2, i2);
        this.d = bArr;
        this.e = bArr2;
        this.f = provider;
    }

    public static Provider b() {
        if (!Util.d() || Util.c().intValue() > 23) {
            return ConscryptUtil.a();
        }
        return null;
    }

    public static PublicKeyVerify c(RsaSsaPssPublicKey rsaSsaPssPublicKey) {
        return d(rsaSsaPssPublicKey, b());
    }

    public static PublicKeyVerify d(RsaSsaPssPublicKey rsaSsaPssPublicKey, Provider provider) throws NoSuchProviderException {
        if (provider == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA", provider).generatePublic(new RSAPublicKeySpec(rsaSsaPssPublicKey.f(), rsaSsaPssPublicKey.b().e()));
        RsaSsaPssParameters rsaSsaPssParametersB = rsaSsaPssPublicKey.b();
        return new RsaSsaPssVerifyConscrypt(rSAPublicKey, rsaSsaPssParametersB.g(), rsaSsaPssParametersB.c(), rsaSsaPssParametersB.f(), rsaSsaPssPublicKey.c().d(), rsaSsaPssPublicKey.b().h().equals(RsaSsaPssParameters.Variant.d) ? i : h, provider);
    }

    public static String e(RsaSsaPssParameters.HashType hashType) {
        if (hashType == RsaSsaPssParameters.HashType.b) {
            return "SHA256withRSA/PSS";
        }
        if (hashType == RsaSsaPssParameters.HashType.c) {
            return "SHA384withRSA/PSS";
        }
        if (hashType == RsaSsaPssParameters.HashType.d) {
            return "SHA512withRSA/PSS";
        }
        jq0.a("Unsupported hash: ", hashType);
        return null;
    }

    public static String f(RsaSsaPssParameters.HashType hashType) {
        if (hashType == RsaSsaPssParameters.HashType.b) {
            return "SHA-256";
        }
        if (hashType == RsaSsaPssParameters.HashType.c) {
            return "SHA-384";
        }
        if (hashType == RsaSsaPssParameters.HashType.d) {
            return "SHA-512";
        }
        jq0.a("Unsupported MD hash: ", hashType);
        return null;
    }

    public static MGF1ParameterSpec g(RsaSsaPssParameters.HashType hashType) {
        if (hashType == RsaSsaPssParameters.HashType.b) {
            return MGF1ParameterSpec.SHA256;
        }
        if (hashType == RsaSsaPssParameters.HashType.c) {
            return MGF1ParameterSpec.SHA384;
        }
        if (hashType == RsaSsaPssParameters.HashType.d) {
            return MGF1ParameterSpec.SHA512;
        }
        jq0.a("Unsupported MGF1 hash: ", hashType);
        return null;
    }

    public static PSSParameterSpec h(RsaSsaPssParameters.HashType hashType, RsaSsaPssParameters.HashType hashType2, int i2) {
        return new PSSParameterSpec(f(hashType), "MGF1", g(hashType2), i2, 1);
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!Util.e(this.d, bArr)) {
            av3.a("Invalid signature (output prefix mismatch)");
            return;
        }
        Signature signature = Signature.getInstance(this.b, this.f);
        signature.initVerify(this.a);
        signature.setParameter(this.c);
        signature.update(bArr2);
        byte[] bArr3 = this.e;
        if (bArr3.length > 0) {
            signature.update(bArr3);
        }
        byte[] bArr4 = this.d;
        if (signature.verify(bArr, bArr4.length, bArr.length - bArr4.length)) {
            return;
        }
        av3.a("signature verification failed");
    }
}
