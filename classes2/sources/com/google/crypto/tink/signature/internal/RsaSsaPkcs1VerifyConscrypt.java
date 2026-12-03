package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;
import com.google.crypto.tink.subtle.Validators;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class RsaSsaPkcs1VerifyConscrypt implements PublicKeyVerify {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    public static final byte[] g = new byte[0];
    public static final byte[] h = {0};
    public final RSAPublicKey a;
    public final String b;
    public final byte[] c;
    public final byte[] d;
    public final Provider e;

    public RsaSsaPkcs1VerifyConscrypt(RSAPublicKey rSAPublicKey, RsaSsaPkcs1Parameters.HashType hashType, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!f.e()) {
            av3.a("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        Validators.c(rSAPublicKey.getModulus().bitLength());
        Validators.d(rSAPublicKey.getPublicExponent());
        this.a = rSAPublicKey;
        this.b = e(hashType);
        this.c = bArr;
        this.d = bArr2;
        this.e = provider;
    }

    public static Provider b() {
        if (!Util.d() || Util.c().intValue() > 21) {
            return ConscryptUtil.a();
        }
        return null;
    }

    public static PublicKeyVerify c(RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKey) throws NoSuchProviderException {
        Provider providerB = b();
        if (providerB != null) {
            return d(rsaSsaPkcs1PublicKey, providerB);
        }
        throw new NoSuchProviderException("RSA-PKCS1.5 using Conscrypt is not supported.");
    }

    public static PublicKeyVerify d(RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKey, Provider provider) {
        return new RsaSsaPkcs1VerifyConscrypt((RSAPublicKey) KeyFactory.getInstance("RSA", provider).generatePublic(new RSAPublicKeySpec(rsaSsaPkcs1PublicKey.f(), rsaSsaPkcs1PublicKey.b().e())), rsaSsaPkcs1PublicKey.b().c(), rsaSsaPkcs1PublicKey.c().d(), rsaSsaPkcs1PublicKey.b().f().equals(RsaSsaPkcs1Parameters.Variant.d) ? h : g, provider);
    }

    public static String e(RsaSsaPkcs1Parameters.HashType hashType) throws GeneralSecurityException {
        if (hashType == RsaSsaPkcs1Parameters.HashType.b) {
            return "SHA256withRSA";
        }
        if (hashType == RsaSsaPkcs1Parameters.HashType.c) {
            return "SHA384withRSA";
        }
        if (hashType == RsaSsaPkcs1Parameters.HashType.d) {
            return "SHA512withRSA";
        }
        av3.a("unknown hash type");
        return null;
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        boolean zVerify;
        if (!Util.e(this.c, bArr)) {
            av3.a("Invalid signature (output prefix mismatch)");
            return;
        }
        Signature signature = Signature.getInstance(this.b, this.e);
        signature.initVerify(this.a);
        signature.update(bArr2);
        byte[] bArr3 = this.d;
        if (bArr3.length > 0) {
            signature.update(bArr3);
        }
        try {
            zVerify = signature.verify(Arrays.copyOfRange(bArr, this.c.length, bArr.length));
        } catch (RuntimeException unused) {
            zVerify = false;
        }
        if (zVerify) {
            return;
        }
        av3.a("Invalid signature");
    }
}
