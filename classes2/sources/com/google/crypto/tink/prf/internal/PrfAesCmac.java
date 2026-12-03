package com.google.crypto.tink.prf.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.mac.internal.AesUtil;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.Validators;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class PrfAesCmac implements Prf {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility d = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public static final ThreadLocal e = new ThreadLocal<Cipher>() { // from class: com.google.crypto.tink.prf.internal.PrfAesCmac.1
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) EngineFactory.b.a("AES/ECB/NoPadding");
            } catch (GeneralSecurityException e2) {
                jr3.a(e2);
                return null;
            }
        }
    };
    public final SecretKey a;
    public byte[] b;
    public byte[] c;

    public PrfAesCmac(byte[] bArr) throws GeneralSecurityException {
        Validators.a(bArr.length);
        this.a = new SecretKeySpec(bArr, "AES");
        d();
    }

    public static int b(int i) {
        if (i == 0) {
            return 1;
        }
        return ((i - 1) / 16) + 1;
    }

    public static Prf c(AesCmacPrfKey aesCmacPrfKey) {
        return new PrfAesCmac(aesCmacPrfKey.e().d(InsecureSecretKeyAccess.a()));
    }

    public static Cipher e() throws GeneralSecurityException {
        if (d.e()) {
            return (Cipher) e.get();
        }
        av3.a("Can not use AES-CMAC in FIPS-mode.");
        return null;
    }

    public static void f(byte[] bArr, byte[] bArr2, int i, byte[] bArr3) {
        for (int i2 = 0; i2 < 16; i2++) {
            bArr3[i2] = (byte) (bArr[i2] ^ bArr2[i2 + i]);
        }
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] a(byte[] bArr, int i) throws GeneralSecurityException {
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherE = e();
        cipherE.init(1, this.a);
        int iB = b(bArr.length);
        byte[] bArrD = iB * 16 == bArr.length ? Bytes.d(bArr, (iB - 1) * 16, this.b, 0, 16) : Bytes.e(AesUtil.a(Arrays.copyOfRange(bArr, (iB - 1) * 16, bArr.length)), this.c);
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        for (int i2 = 0; i2 < iB - 1; i2++) {
            f(bArr2, bArr, i2 * 16, bArr3);
            if (cipherE.doFinal(bArr3, 0, 16, bArr2) != 16) {
                t72.a("Cipher didn't write full block");
                return null;
            }
        }
        f(bArr2, bArrD, 0, bArr3);
        if (cipherE.doFinal(bArr3, 0, 16, bArr2) == 16) {
            return 16 == i ? bArr2 : Arrays.copyOf(bArr2, i);
        }
        t72.a("Cipher didn't write full block");
        return null;
    }

    public final void d() throws GeneralSecurityException {
        Cipher cipherE = e();
        cipherE.init(1, this.a);
        byte[] bArrB = AesUtil.b(cipherE.doFinal(new byte[16]));
        this.b = bArrB;
        this.c = AesUtil.b(bArrB);
    }
}
