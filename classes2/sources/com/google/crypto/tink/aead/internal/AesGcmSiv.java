package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.AesGcmSivKey;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.Hex;
import com.google.crypto.tink.subtle.Random;
import com.google.crypto.tink.subtle.Validators;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesGcmSiv implements Aead {
    public static final byte[] d = Hex.a("7a806c");
    public static final byte[] e = Hex.a("46bb91c3c5");
    public static final byte[] f = Hex.a("36864200e0eaf5284d884a0e77d31646");
    public static final byte[] g = Hex.a("bae8e37fc83441b16034566b");
    public static final byte[] h = Hex.a("af60eb711bd85bc1e4d3e0a462e074eea428a8");
    public final ThrowingSupplier a;
    public final SecretKey b;
    public final byte[] c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface ThrowingSupplier<T> {
        Object get();
    }

    public AesGcmSiv(byte[] bArr, byte[] bArr2, ThrowingSupplier throwingSupplier) throws InvalidAlgorithmParameterException {
        this.c = bArr2;
        Validators.a(bArr.length);
        this.b = new SecretKeySpec(bArr, "AES");
        this.a = throwingSupplier;
    }

    public static Aead c(AesGcmSivKey aesGcmSivKey, ThrowingSupplier throwingSupplier) {
        if (f((Cipher) throwingSupplier.get())) {
            return new AesGcmSiv(aesGcmSivKey.f().d(InsecureSecretKeyAccess.a()), aesGcmSivKey.c().d(), throwingSupplier);
        }
        t72.a("Cipher does not implement AES GCM SIV.");
        return null;
    }

    public static AlgorithmParameterSpec d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    public static AlgorithmParameterSpec e(byte[] bArr, int i, int i2) {
        return new GCMParameterSpec(Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE, bArr, i, i2);
    }

    public static boolean f(Cipher cipher) throws InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            cipher.init(2, new SecretKeySpec(f, "AES"), d(g));
            cipher.updateAAD(e);
            byte[] bArr = h;
            return Bytes.b(cipher.doFinal(bArr, 0, bArr.length), d);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Cipher cipher = (Cipher) this.a.get();
        int length = bArr.length;
        byte[] bArr3 = this.c;
        if (length > 2147483619 - bArr3.length) {
            av3.a("plaintext too long");
            return null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + 12 + bArr.length + 16);
        byte[] bArrA = Random.a(12);
        System.arraycopy(bArrA, 0, bArrCopyOf, this.c.length, 12);
        cipher.init(1, this.b, d(bArrA));
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        int iDoFinal = cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, this.c.length + 12);
        if (iDoFinal == bArr.length + 16) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException(String.format("encryption failed; AES-GCM-SIV tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - bArr.length)));
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.c;
        if (length < bArr3.length + 28) {
            av3.a("ciphertext too short");
            return null;
        }
        if (!Util.e(bArr3, bArr)) {
            av3.a("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        Cipher cipher = (Cipher) this.a.get();
        cipher.init(2, this.b, e(bArr, this.c.length, 12));
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        byte[] bArr4 = this.c;
        return cipher.doFinal(bArr, bArr4.length + 12, (bArr.length - bArr4.length) - 12);
    }
}
