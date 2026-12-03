package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class InsecureNonceAesGcmJce {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility b = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    public final SecretKey a;

    public InsecureNonceAesGcmJce(byte[] bArr) throws GeneralSecurityException {
        if (b.e()) {
            this.a = AesGcmJceUtil.c(bArr);
        } else {
            av3.a("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
    }

    public byte[] a(byte[] bArr, byte[] bArr2, int i, byte[] bArr3) throws GeneralSecurityException {
        if (bArr.length != 12) {
            av3.a("iv is wrong size");
            return null;
        }
        if (bArr2.length < i + 16) {
            av3.a("ciphertext too short");
            return null;
        }
        AlgorithmParameterSpec algorithmParameterSpecA = AesGcmJceUtil.a(bArr);
        Cipher cipherD = AesGcmJceUtil.d();
        cipherD.init(2, this.a, algorithmParameterSpecA);
        if (bArr3 != null && bArr3.length != 0) {
            cipherD.updateAAD(bArr3);
        }
        return cipherD.doFinal(bArr2, i, bArr2.length - i);
    }

    public byte[] b(byte[] bArr, byte[] bArr2, int i, byte[] bArr3) throws GeneralSecurityException {
        if (bArr.length != 12) {
            av3.a("iv is wrong size");
            return null;
        }
        AlgorithmParameterSpec algorithmParameterSpecA = AesGcmJceUtil.a(bArr);
        Cipher cipherD = AesGcmJceUtil.d();
        cipherD.init(1, this.a, algorithmParameterSpecA);
        if (bArr3 != null && bArr3.length != 0) {
            cipherD.updateAAD(bArr3);
        }
        int outputSize = cipherD.getOutputSize(bArr2.length);
        if (outputSize > Integer.MAX_VALUE - i) {
            av3.a("plaintext too long");
            return null;
        }
        byte[] bArr4 = new byte[i + outputSize];
        if (cipherD.doFinal(bArr2, 0, bArr2.length, bArr4, i) == outputSize) {
            return bArr4;
        }
        av3.a("not enough data written");
        return null;
    }
}
