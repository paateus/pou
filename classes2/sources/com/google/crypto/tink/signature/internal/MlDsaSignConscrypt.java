package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.signature.MlDsaParameters;
import com.google.crypto.tink.signature.MlDsaPrivateKey;
import com.google.crypto.tink.signature.internal.MlDsaVerifyConscrypt;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Signature;
import java.security.SignatureException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class MlDsaSignConscrypt implements PublicKeySign {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public final byte[] a;
    public final PrivateKey b;
    public final String c;
    public final int d;
    public final Provider e;

    public MlDsaSignConscrypt(byte[] bArr, PrivateKey privateKey, String str, int i, Provider provider) {
        this.a = bArr;
        this.b = privateKey;
        this.c = str;
        this.d = i;
        this.e = provider;
    }

    public static PublicKeySign b(MlDsaPrivateKey mlDsaPrivateKey) throws GeneralSecurityException {
        if (!f.e()) {
            av3.a("Can not use ML-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
            return null;
        }
        Provider providerA = ConscryptUtil.a();
        if (providerA != null) {
            return c(mlDsaPrivateKey, providerA);
        }
        av3.a("Obtaining Conscrypt provider failed");
        return null;
    }

    public static PublicKeySign c(MlDsaPrivateKey mlDsaPrivateKey, Provider provider) throws GeneralSecurityException {
        if (provider == null) {
            vo.a("provider must not be null");
            return null;
        }
        if (!f.e()) {
            av3.a("Can not use ML-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
            return null;
        }
        if (mlDsaPrivateKey.e().b().c() != MlDsaParameters.MlDsaInstance.b) {
            av3.a("Only ML-DSA-65 currently supported");
            return null;
        }
        PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("ML-DSA-65", provider).generatePrivate(new MlDsaVerifyConscrypt.RawKeySpec(mlDsaPrivateKey.h().d(InsecureSecretKeyAccess.a())));
        Charset charset = StandardCharsets.UTF_8;
        ((MlDsaVerifyConscrypt) MlDsaVerifyConscrypt.c(mlDsaPrivateKey.e(), provider)).a(d("test workload".getBytes(charset), mlDsaPrivateKey.c().d(), privateKeyGeneratePrivate, "ML-DSA-65", 3309, provider), "test workload".getBytes(charset));
        return new MlDsaSignConscrypt(mlDsaPrivateKey.c().d(), privateKeyGeneratePrivate, "ML-DSA-65", 3309, provider);
    }

    public static byte[] d(byte[] bArr, byte[] bArr2, PrivateKey privateKey, String str, int i, Provider provider) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        Signature signature = Signature.getInstance(str, provider);
        signature.initSign(privateKey);
        signature.update(bArr);
        byte[] bArr3 = new byte[bArr2.length + i];
        if (bArr2.length > 0) {
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        }
        signature.sign(bArr3, bArr2.length, i);
        return bArr3;
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] bArr) {
        return d(bArr, this.a, this.b, this.c, this.d, this.e);
    }
}
