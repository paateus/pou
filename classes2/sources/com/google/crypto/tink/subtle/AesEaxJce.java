package com.google.crypto.tink.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.AesEaxKey;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesEaxJce implements Aead {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public static final ThreadLocal f = new ThreadLocal<Cipher>() { // from class: com.google.crypto.tink.subtle.AesEaxJce.1
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) EngineFactory.b.a("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e2) {
                jr3.a(e2);
                return null;
            }
        }
    };
    public final byte[] a;
    public final Prf b;
    public final SecretKeySpec c;
    public final int d;

    public AesEaxJce(byte[] bArr, int i, byte[] bArr2) throws GeneralSecurityException {
        if (!e.e()) {
            av3.a("Can not use AES-EAX in FIPS-mode.");
            throw null;
        }
        if (i != 12 && i != 16) {
            kn.a("IV size should be either 12 or 16 bytes");
            throw null;
        }
        this.d = i;
        Validators.a(bArr.length);
        this.c = new SecretKeySpec(bArr, "AES");
        this.b = d(bArr);
        this.a = bArr2;
    }

    public static Aead c(AesEaxKey aesEaxKey) throws GeneralSecurityException {
        if (!e.e()) {
            av3.a("Can not use AES-EAX in FIPS-mode.");
            return null;
        }
        if (aesEaxKey.b().e() == 16) {
            return new AesEaxJce(aesEaxKey.f().d(InsecureSecretKeyAccess.a()), aesEaxKey.b().c(), aesEaxKey.c().d());
        }
        throw new GeneralSecurityException("AesEaxJce only supports 16 byte tag size, not " + aesEaxKey.b().e());
    }

    private static Prf d(byte[] bArr) {
        return PrfAesCmac.b(AesCmacPrfKey.d(AesCmacPrfParameters.b(bArr.length), SecretBytes.a(bArr, InsecureSecretKeyAccess.a())));
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.a;
        int length2 = Integer.MAX_VALUE - bArr3.length;
        int i = this.d;
        if (length > (length2 - i) - 16) {
            av3.a("plaintext too long");
            return null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i + bArr.length + 16);
        byte[] bArrA = Random.a(this.d);
        System.arraycopy(bArrA, 0, bArrCopyOf, this.a.length, this.d);
        byte[] bArrE = e(0, bArrA, 0, bArrA.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrE2 = e(1, bArr2, 0, bArr2.length);
        Cipher cipher = (Cipher) f.get();
        cipher.init(1, this.c, new IvParameterSpec(bArrE));
        cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, this.a.length + this.d);
        byte[] bArrE3 = e(2, bArrCopyOf, this.a.length + this.d, bArr.length);
        int length3 = this.a.length + bArr.length + this.d;
        for (int i2 = 0; i2 < 16; i2++) {
            bArrCopyOf[length3 + i2] = (byte) ((bArrE2[i2] ^ bArrE[i2]) ^ bArrE3[i2]);
        }
        return bArrCopyOf;
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.a;
        int length2 = ((length - bArr3.length) - this.d) - 16;
        if (length2 < 0) {
            av3.a("ciphertext too short");
            return null;
        }
        if (!Util.e(bArr3, bArr)) {
            av3.a("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArrE = e(0, bArr, this.a.length, this.d);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrE2 = e(1, bArr2, 0, bArr2.length);
        byte[] bArrE3 = e(2, bArr, this.a.length + this.d, length2);
        int length3 = bArr.length - 16;
        byte b = 0;
        for (int i = 0; i < 16; i++) {
            b = (byte) (b | (((bArr[length3 + i] ^ bArrE2[i]) ^ bArrE[i]) ^ bArrE3[i]));
        }
        if (b != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher = (Cipher) f.get();
        cipher.init(1, this.c, new IvParameterSpec(bArrE));
        return cipher.doFinal(bArr, this.a.length + this.d, length2);
    }

    public final byte[] e(int i, byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3 + 16];
        bArr2[15] = (byte) i;
        System.arraycopy(bArr, i2, bArr2, 16, i3);
        return this.b.a(bArr2, 16);
    }
}
