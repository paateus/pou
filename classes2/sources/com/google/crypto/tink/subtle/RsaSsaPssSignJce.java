package com.google.crypto.tink.subtle;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssPrivateKey;
import com.google.crypto.tink.signature.internal.RsaSsaPssSignConscrypt;
import com.google.crypto.tink.subtle.Enums;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPublicKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class RsaSsaPssSignJce implements PublicKeySign {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility b = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    public static final byte[] c = new byte[0];
    public static final byte[] d = {0};
    public final PublicKeySign a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.subtle.RsaSsaPssSignJce$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Enums.HashType.values().length];
            a = iArr;
            try {
                iArr[Enums.HashType.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Enums.HashType.SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Enums.HashType.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static PublicKeySign b(RsaSsaPssPrivateKey rsaSsaPssPrivateKey) {
        try {
            return RsaSsaPssSignConscrypt.b(rsaSsaPssPrivateKey);
        } catch (NoSuchProviderException unused) {
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) ((KeyFactory) EngineFactory.h.a("RSA")).generatePrivate(new RSAPrivateCrtKeySpec(rsaSsaPssPrivateKey.e().f(), rsaSsaPssPrivateKey.b().e(), rsaSsaPssPrivateKey.m().b(InsecureSecretKeyAccess.a()), rsaSsaPssPrivateKey.k().b(InsecureSecretKeyAccess.a()), rsaSsaPssPrivateKey.l().b(InsecureSecretKeyAccess.a()), rsaSsaPssPrivateKey.i().b(InsecureSecretKeyAccess.a()), rsaSsaPssPrivateKey.j().b(InsecureSecretKeyAccess.a()), rsaSsaPssPrivateKey.g().b(InsecureSecretKeyAccess.a())));
            RsaSsaPssParameters rsaSsaPssParametersB = rsaSsaPssPrivateKey.b();
            return new InternalImpl(rSAPrivateCrtKey, (Enums.HashType) RsaSsaPssVerifyJce.c.c(rsaSsaPssParametersB.g()), (Enums.HashType) RsaSsaPssVerifyJce.c.c(rsaSsaPssParametersB.c()), rsaSsaPssParametersB.f(), rsaSsaPssPrivateKey.c().d(), rsaSsaPssPrivateKey.b().h().equals(RsaSsaPssParameters.Variant.d) ? d : c, null);
        }
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] bArr) {
        return this.a.a(bArr);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class InternalImpl implements PublicKeySign {
        public final RSAPrivateCrtKey a;
        public final RSAPublicKey b;
        public final Enums.HashType c;
        public final Enums.HashType d;
        public final int e;
        public final byte[] f;
        public final byte[] g;

        public InternalImpl(RSAPrivateCrtKey rSAPrivateCrtKey, Enums.HashType hashType, Enums.HashType hashType2, int i, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (TinkFipsUtil.c()) {
                av3.a("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
                throw null;
            }
            Validators.e(hashType);
            if (!hashType.equals(hashType2)) {
                av3.a("sigHash and mgf1Hash must be the same");
                throw null;
            }
            Validators.c(rSAPrivateCrtKey.getModulus().bitLength());
            Validators.d(rSAPrivateCrtKey.getPublicExponent());
            this.a = rSAPrivateCrtKey;
            this.b = (RSAPublicKey) ((KeyFactory) EngineFactory.h.a("RSA")).generatePublic(new RSAPublicKeySpec(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent()));
            this.c = hashType;
            this.d = hashType2;
            this.e = i;
            this.f = bArr;
            this.g = bArr2;
        }

        private byte[] c(byte[] bArr) {
            return d(b(bArr, this.b.getModulus().bitLength() - 1));
        }

        @Override // com.google.crypto.tink.PublicKeySign
        public byte[] a(byte[] bArr) {
            byte[] bArrC = c(bArr);
            byte[] bArr2 = this.f;
            return bArr2.length == 0 ? bArrC : Bytes.a(bArr2, bArrC);
        }

        public final byte[] b(byte[] bArr, int i) throws GeneralSecurityException {
            Validators.e(this.c);
            MessageDigest messageDigest = (MessageDigest) EngineFactory.e.a(SubtleUtil.f(this.c));
            messageDigest.update(bArr);
            byte[] bArr2 = this.g;
            if (bArr2.length != 0) {
                messageDigest.update(bArr2);
            }
            byte[] bArrDigest = messageDigest.digest();
            int digestLength = messageDigest.getDigestLength();
            int i2 = ((i - 1) / 8) + 1;
            int i3 = this.e;
            if (i2 < digestLength + i3 + 2) {
                av3.a("encoding error");
                return null;
            }
            byte[] bArrA = Random.a(i3);
            int i4 = digestLength + 8;
            byte[] bArr3 = new byte[this.e + i4];
            System.arraycopy(bArrDigest, 0, bArr3, 8, digestLength);
            System.arraycopy(bArrA, 0, bArr3, i4, bArrA.length);
            byte[] bArrDigest2 = messageDigest.digest(bArr3);
            int i5 = (i2 - digestLength) - 1;
            byte[] bArr4 = new byte[i5];
            int i6 = this.e;
            bArr4[((i2 - i6) - digestLength) - 2] = 1;
            System.arraycopy(bArrA, 0, bArr4, ((i2 - i6) - digestLength) - 1, bArrA.length);
            byte[] bArrD = SubtleUtil.d(bArrDigest2, i5, this.d);
            byte[] bArr5 = new byte[i5];
            for (int i7 = 0; i7 < i5; i7++) {
                bArr5[i7] = (byte) (bArr4[i7] ^ bArrD[i7]);
            }
            for (int i8 = 0; i8 < (i2 * 8) - i; i8++) {
                int i9 = i8 / 8;
                bArr5[i9] = (byte) ((~(1 << (7 - (i8 % 8)))) & bArr5[i9]);
            }
            int i10 = digestLength + i5;
            byte[] bArr6 = new byte[i10 + 1];
            System.arraycopy(bArr5, 0, bArr6, 0, i5);
            System.arraycopy(bArrDigest2, 0, bArr6, i5, bArrDigest2.length);
            bArr6[i10] = -68;
            return bArr6;
        }

        public final byte[] d(byte[] bArr) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException {
            EngineFactory engineFactory = EngineFactory.b;
            Cipher cipher = (Cipher) engineFactory.a("RSA/ECB/NOPADDING");
            cipher.init(2, this.a);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            Cipher cipher2 = (Cipher) engineFactory.a("RSA/ECB/NOPADDING");
            cipher2.init(1, this.b);
            if (new BigInteger(1, bArr).equals(new BigInteger(1, cipher2.doFinal(bArrDoFinal)))) {
                return bArrDoFinal;
            }
            t72.a("Security bug: RSA signature computation error");
            return null;
        }

        public /* synthetic */ InternalImpl(RSAPrivateCrtKey rSAPrivateCrtKey, Enums.HashType hashType, Enums.HashType hashType2, int i, byte[] bArr, byte[] bArr2, AnonymousClass1 anonymousClass1) {
            this(rSAPrivateCrtKey, hashType, hashType2, i, bArr, bArr2);
        }
    }
}
