package com.google.crypto.tink.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.AesGcmKey;
import com.google.crypto.tink.aead.internal.AesGcmJceUtil;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.Util;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class AesGcmJce implements Aead {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility c = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    public final SecretKey a;
    public final byte[] b;

    public AesGcmJce(byte[] bArr, com.google.crypto.tink.util.Bytes bytes) throws GeneralSecurityException {
        if (!c.e()) {
            av3.a("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        this.a = AesGcmJceUtil.c(bArr);
        this.b = bytes.d();
    }

    public static Aead c(AesGcmKey aesGcmKey) throws GeneralSecurityException {
        if (aesGcmKey.b().c() != 12) {
            throw new GeneralSecurityException("Expected IV Size 12, got " + aesGcmKey.b().c());
        }
        if (aesGcmKey.b().e() == 16) {
            return new AesGcmJce(aesGcmKey.f().d(InsecureSecretKeyAccess.a()), aesGcmKey.c());
        }
        throw new GeneralSecurityException("Expected tag Size 16, got " + aesGcmKey.b().e());
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            vo.a("plaintext is null");
            return null;
        }
        byte[] bArrA = Random.a(12);
        AlgorithmParameterSpec algorithmParameterSpecA = AesGcmJceUtil.a(bArrA);
        Cipher cipherD = AesGcmJceUtil.d();
        cipherD.init(1, this.a, algorithmParameterSpecA);
        if (bArr2 != null && bArr2.length != 0) {
            cipherD.updateAAD(bArr2);
        }
        int outputSize = cipherD.getOutputSize(bArr.length);
        byte[] bArr3 = this.b;
        if (outputSize > 2147483635 - bArr3.length) {
            av3.a("plaintext too long");
            return null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + 12 + outputSize);
        System.arraycopy(bArrA, 0, bArrCopyOf, this.b.length, 12);
        if (cipherD.doFinal(bArr, 0, bArr.length, bArrCopyOf, this.b.length + 12) == outputSize) {
            return bArrCopyOf;
        }
        av3.a("not enough data written");
        return null;
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            vo.a("ciphertext is null");
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = this.b;
        if (length < bArr3.length + 28) {
            av3.a("ciphertext too short");
            return null;
        }
        if (!Util.e(bArr3, bArr)) {
            av3.a("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        AlgorithmParameterSpec algorithmParameterSpecB = AesGcmJceUtil.b(bArr, this.b.length, 12);
        Cipher cipherD = AesGcmJceUtil.d();
        cipherD.init(2, this.a, algorithmParameterSpecB);
        if (bArr2 != null && bArr2.length != 0) {
            cipherD.updateAAD(bArr2);
        }
        byte[] bArr4 = this.b;
        return cipherD.doFinal(bArr, bArr4.length + 12, (bArr.length - bArr4.length) - 12);
    }
}
