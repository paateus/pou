package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.signature.SlhDsaParameters;
import com.google.crypto.tink.signature.SlhDsaPrivateKey;
import com.google.crypto.tink.signature.internal.SlhDsaVerifyConscrypt;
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
public class SlhDsaSignConscrypt implements PublicKeySign {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public final byte[] a;
    public final PrivateKey b;
    public final String c;
    public final int d;
    public final Provider e;

    public SlhDsaSignConscrypt(byte[] bArr, PrivateKey privateKey, String str, int i, Provider provider) {
        this.a = bArr;
        this.b = privateKey;
        this.c = str;
        this.d = i;
        this.e = provider;
    }

    public static PublicKeySign b(SlhDsaPrivateKey slhDsaPrivateKey) throws GeneralSecurityException {
        if (!f.e()) {
            av3.a("Can not use SLH-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
            return null;
        }
        Provider providerA = ConscryptUtil.a();
        if (providerA != null) {
            return c(slhDsaPrivateKey, providerA);
        }
        av3.a("Obtaining Conscrypt provider failed");
        return null;
    }

    public static PublicKeySign c(SlhDsaPrivateKey slhDsaPrivateKey, Provider provider) throws GeneralSecurityException {
        if (provider == null) {
            vo.a("provider must not be null");
            return null;
        }
        if (!f.e()) {
            av3.a("Can not use SLH-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
            return null;
        }
        SlhDsaParameters slhDsaParametersB = slhDsaPrivateKey.b();
        if (slhDsaParametersB.d() != 64 || slhDsaParametersB.c() != SlhDsaParameters.HashType.b || slhDsaParametersB.e() != SlhDsaParameters.SignatureType.c) {
            av3.a("Unsupported SLH-DSA parameters");
            return null;
        }
        PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("SLH-DSA-SHA2-128S", provider).generatePrivate(new SlhDsaVerifyConscrypt.RawKeySpec(slhDsaPrivateKey.h().d(InsecureSecretKeyAccess.a())));
        Charset charset = StandardCharsets.UTF_8;
        ((SlhDsaVerifyConscrypt) SlhDsaVerifyConscrypt.c(slhDsaPrivateKey.e(), provider)).a(d("test workload".getBytes(charset), slhDsaPrivateKey.c().d(), privateKeyGeneratePrivate, "SLH-DSA-SHA2-128S", 7856, provider), "test workload".getBytes(charset));
        return new SlhDsaSignConscrypt(slhDsaPrivateKey.c().d(), privateKeyGeneratePrivate, "SLH-DSA-SHA2-128S", 7856, provider);
    }

    private static byte[] d(byte[] bArr, byte[] bArr2, PrivateKey privateKey, String str, int i, Provider provider) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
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
