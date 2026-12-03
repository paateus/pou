package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.ChaCha20Poly1305Key;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.Hex;
import com.google.crypto.tink.subtle.Random;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class ChaCha20Poly1305Jce implements Aead {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility d = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public static final byte[] e = Hex.a("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");
    public static final byte[] f = Hex.a("070000004041424344454647");
    public static final byte[] g = Hex.a("a0784d7a4716f3feb4f64e7f4b39bf04");
    public final SecretKey a;
    public final byte[] b;
    public final Provider c;

    public ChaCha20Poly1305Jce(byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!d.e()) {
            av3.a("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.a = new SecretKeySpec(bArr, "ChaCha20");
        this.b = bArr2;
        this.c = provider;
    }

    public static Aead c(ChaCha20Poly1305Key chaCha20Poly1305Key) throws GeneralSecurityException {
        return new ChaCha20Poly1305Jce(chaCha20Poly1305Key.f().d(InsecureSecretKeyAccess.a()), chaCha20Poly1305Key.c().d(), e().getProvider());
    }

    public static Cipher d(Provider provider) {
        return Cipher.getInstance("ChaCha20-Poly1305", provider);
    }

    public static Cipher e() throws GeneralSecurityException {
        Cipher cipher = (Cipher) EngineFactory.b.a("ChaCha20-Poly1305");
        if (g(cipher)) {
            return cipher;
        }
        av3.a("JCE does not support algorithm: ChaCha20-Poly1305");
        return null;
    }

    public static boolean f() {
        try {
            e();
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public static boolean g(Cipher cipher) throws InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f);
            byte[] bArr = e;
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            byte[] bArr2 = g;
            if (cipher.doFinal(bArr2).length != 0) {
                return false;
            }
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            return cipher.doFinal(bArr2).length == 0;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            vo.a("plaintext is null");
            return null;
        }
        byte[] bArrA = Random.a(12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrA);
        Cipher cipherD = d(this.c);
        cipherD.init(1, this.a, ivParameterSpec);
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
        byte[] bArr4 = new byte[12];
        System.arraycopy(bArr, this.b.length, bArr4, 0, 12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        Cipher cipherD = d(this.c);
        cipherD.init(2, this.a, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipherD.updateAAD(bArr2);
        }
        byte[] bArr5 = this.b;
        return cipherD.doFinal(bArr, bArr5.length + 12, (bArr.length - bArr5.length) - 12);
    }
}
