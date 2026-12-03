package com.google.crypto.tink.subtle;

import com.google.crypto.tink.DeterministicAead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.daead.AesSivKey;
import com.google.crypto.tink.daead.subtle.DeterministicAeads;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.Cipher;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesSiv implements DeterministicAead, DeterministicAeads {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility d = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public static final byte[] e = new byte[16];
    public static final byte[] f = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};
    public static final ThreadLocal g = new ThreadLocal<Cipher>() { // from class: com.google.crypto.tink.subtle.AesSiv.1
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) EngineFactory.b.a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e2) {
                jr3.a(e2);
                return null;
            }
        }
    };
    public final Prf a;
    public final byte[] b;
    public final byte[] c;

    public AesSiv(byte[] bArr, com.google.crypto.tink.util.Bytes bytes) throws GeneralSecurityException {
        if (!d.e()) {
            av3.a("Can not use AES-SIV in FIPS-mode.");
            throw null;
        }
        if (bArr.length == 32 || bArr.length == 64) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
            this.b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
            this.a = b(bArrCopyOfRange);
            this.c = bytes.d();
            return;
        }
        throw new InvalidKeyException("invalid key size: " + bArr.length + " bytes; key must have 32 or 64 bytes");
    }

    public static DeterministicAeads a(AesSivKey aesSivKey) {
        return new AesSiv(aesSivKey.f().d(InsecureSecretKeyAccess.a()), aesSivKey.c());
    }

    public static Prf b(byte[] bArr) {
        return PrfAesCmac.b(AesCmacPrfKey.d(AesCmacPrfParameters.b(bArr.length), SecretBytes.a(bArr, InsecureSecretKeyAccess.a())));
    }
}
