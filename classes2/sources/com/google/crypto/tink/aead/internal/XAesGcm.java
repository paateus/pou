package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.XAesGcmKey;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.subtle.PrfAesCmac;
import com.google.crypto.tink.subtle.Random;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class XAesGcm implements Aead {
    public final byte[] a;
    public final int b;
    public final Prf c;

    public XAesGcm(byte[] bArr, Bytes bytes, int i) {
        this.c = d(bArr);
        this.a = bytes.d();
        this.b = i;
    }

    public static Aead c(XAesGcmKey xAesGcmKey) throws GeneralSecurityException {
        if (xAesGcmKey.b().c() >= 8 && xAesGcmKey.b().c() <= 12) {
            return new XAesGcm(xAesGcmKey.f().d(InsecureSecretKeyAccess.a()), xAesGcmKey.c(), xAesGcmKey.b().c());
        }
        av3.a("invalid salt size");
        return null;
    }

    public static Prf d(byte[] bArr) {
        return PrfAesCmac.b(AesCmacPrfKey.d(AesCmacPrfParameters.b(bArr.length), SecretBytes.a(bArr, InsecureSecretKeyAccess.a())));
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            vo.a("plaintext is null");
            return null;
        }
        byte[] bArrA = Random.a(this.b + 12);
        byte[] bArrCopyOf = Arrays.copyOf(bArrA, this.b);
        int i = this.b;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, i, i + 12);
        byte[] bArrB = new InsecureNonceAesGcmJce(e(bArrCopyOf)).b(bArrCopyOfRange, bArr, this.a.length + this.b + bArrCopyOfRange.length, bArr2);
        byte[] bArr3 = this.a;
        System.arraycopy(bArr3, 0, bArrB, 0, bArr3.length);
        System.arraycopy(bArrA, 0, bArrB, this.a.length, bArrA.length);
        return bArrB;
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            vo.a("ciphertext is null");
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = this.a;
        if (length < bArr3.length + this.b + 28) {
            av3.a("ciphertext too short");
            return null;
        }
        if (!Util.e(bArr3, bArr)) {
            av3.a("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        int length2 = this.a.length + this.b;
        InsecureNonceAesGcmJce insecureNonceAesGcmJce = new InsecureNonceAesGcmJce(e(Arrays.copyOfRange(bArr, this.a.length, length2)));
        int i = length2 + 12;
        return insecureNonceAesGcmJce.a(Arrays.copyOfRange(bArr, length2, i), bArr, i, bArr2);
    }

    public final byte[] e(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr3 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        if (bArr.length > 12 || bArr.length < 8) {
            av3.a("invalid salt size");
            return null;
        }
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        System.arraycopy(bArr, 0, bArr3, 4, bArr.length);
        byte[] bArr4 = new byte[32];
        System.arraycopy(this.c.a(bArr2, 16), 0, bArr4, 0, 16);
        System.arraycopy(this.c.a(bArr3, 16), 0, bArr4, 16, 16);
        return bArr4;
    }
}
