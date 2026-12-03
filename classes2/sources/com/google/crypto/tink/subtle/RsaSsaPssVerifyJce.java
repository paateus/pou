package com.google.crypto.tink.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.EnumTypeProtoConverter;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssPublicKey;
import com.google.crypto.tink.signature.internal.RsaSsaPssVerifyConscrypt;
import com.google.crypto.tink.subtle.Enums;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class RsaSsaPssVerifyJce implements PublicKeyVerify {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility b = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    public static final EnumTypeProtoConverter c = EnumTypeProtoConverter.a().a(Enums.HashType.SHA256, RsaSsaPssParameters.HashType.b).a(Enums.HashType.SHA384, RsaSsaPssParameters.HashType.c).a(Enums.HashType.SHA512, RsaSsaPssParameters.HashType.d).b();
    public static final byte[] d = new byte[0];
    public static final byte[] e = {0};
    public final PublicKeyVerify a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.subtle.RsaSsaPssVerifyJce$1, reason: invalid class name */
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

    public static PublicKeyVerify b(RsaSsaPssPublicKey rsaSsaPssPublicKey) {
        try {
            return RsaSsaPssVerifyConscrypt.c(rsaSsaPssPublicKey);
        } catch (NoSuchProviderException unused) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) ((KeyFactory) EngineFactory.h.a("RSA")).generatePublic(new RSAPublicKeySpec(rsaSsaPssPublicKey.f(), rsaSsaPssPublicKey.b().e()));
            RsaSsaPssParameters rsaSsaPssParametersB = rsaSsaPssPublicKey.b();
            return new InternalImpl(rSAPublicKey, (Enums.HashType) c.c(rsaSsaPssParametersB.g()), (Enums.HashType) c.c(rsaSsaPssParametersB.c()), rsaSsaPssParametersB.f(), rsaSsaPssPublicKey.c().d(), rsaSsaPssPublicKey.b().h().equals(RsaSsaPssParameters.Variant.d) ? e : d, null);
        }
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] bArr, byte[] bArr2) {
        this.a.a(bArr, bArr2);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class InternalImpl implements PublicKeyVerify {
        public final RSAPublicKey a;
        public final Enums.HashType b;
        public final Enums.HashType c;
        public final int d;
        public final byte[] e;
        public final byte[] f;

        public InternalImpl(RSAPublicKey rSAPublicKey, Enums.HashType hashType, Enums.HashType hashType2, int i, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (TinkFipsUtil.c()) {
                av3.a("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
                throw null;
            }
            Validators.e(hashType);
            if (!hashType.equals(hashType2)) {
                av3.a("sigHash and mgf1Hash must be the same");
                throw null;
            }
            Validators.c(rSAPublicKey.getModulus().bitLength());
            Validators.d(rSAPublicKey.getPublicExponent());
            this.a = rSAPublicKey;
            this.b = hashType;
            this.c = hashType2;
            this.d = i;
            this.e = bArr;
            this.f = bArr2;
        }

        private void c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            BigInteger publicExponent = this.a.getPublicExponent();
            BigInteger modulus = this.a.getModulus();
            int iBitLength = (modulus.bitLength() + 7) / 8;
            int iBitLength2 = (modulus.bitLength() + 6) / 8;
            if (iBitLength != bArr.length) {
                av3.a("invalid signature's length");
                return;
            }
            BigInteger bigIntegerA = SubtleUtil.a(bArr);
            if (bigIntegerA.compareTo(modulus) < 0) {
                b(bArr2, SubtleUtil.b(bigIntegerA.modPow(publicExponent, modulus), iBitLength2), modulus.bitLength() - 1);
            } else {
                av3.a("signature out of range");
            }
        }

        @Override // com.google.crypto.tink.PublicKeyVerify
        public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            byte[] bArr3 = this.e;
            if (bArr3.length == 0) {
                c(bArr, bArr2);
            } else if (Util.e(bArr3, bArr)) {
                c(Arrays.copyOfRange(bArr, this.e.length, bArr.length), bArr2);
            } else {
                av3.a("Invalid signature (output prefix mismatch)");
            }
        }

        public final void b(byte[] bArr, byte[] bArr2, int i) throws GeneralSecurityException {
            Validators.e(this.b);
            MessageDigest messageDigest = (MessageDigest) EngineFactory.e.a(SubtleUtil.f(this.b));
            messageDigest.update(bArr);
            byte[] bArr3 = this.f;
            if (bArr3.length != 0) {
                messageDigest.update(bArr3);
            }
            byte[] bArrDigest = messageDigest.digest();
            int digestLength = messageDigest.getDigestLength();
            int length = bArr2.length;
            if (length < this.d + digestLength + 2) {
                av3.a("inconsistent");
                return;
            }
            byte b = 1;
            if (bArr2[bArr2.length - 1] != -68) {
                av3.a("inconsistent");
                return;
            }
            int i2 = (length - digestLength) - 1;
            byte[] bArrCopyOf = Arrays.copyOf(bArr2, i2);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, bArrCopyOf.length, bArrCopyOf.length + digestLength);
            int i3 = 0;
            while (true) {
                int i4 = i3;
                byte b2 = b;
                int i5 = i2;
                long j = (length * 8) - i;
                if (i3 < j) {
                    if (((bArrCopyOf[i4 / 8] >> (7 - (i4 % 8))) & 1) != 0) {
                        av3.a("inconsistent");
                        return;
                    } else {
                        i3 = i4 + 1;
                        b = b2;
                        i2 = i5;
                    }
                } else {
                    byte[] bArrD = SubtleUtil.d(bArrCopyOfRange, i5, this.c);
                    int length2 = bArrD.length;
                    byte[] bArr4 = new byte[length2];
                    for (int i6 = 0; i6 < length2; i6++) {
                        bArr4[i6] = (byte) (bArrD[i6] ^ bArrCopyOf[i6]);
                    }
                    for (int i7 = 0; i7 <= j; i7++) {
                        int i8 = i7 / 8;
                        bArr4[i8] = (byte) ((~(b2 << (7 - (i7 % 8)))) & bArr4[i8]);
                    }
                    int i9 = 0;
                    while (true) {
                        int i10 = this.d;
                        if (i9 >= (r6 - i10) - 2) {
                            if (bArr4[(r6 - i10) - 2] != b2) {
                                av3.a("inconsistent");
                                return;
                            }
                            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr4, length2 - i10, length2);
                            int i11 = digestLength + 8;
                            byte[] bArr5 = new byte[this.d + i11];
                            System.arraycopy(bArrDigest, 0, bArr5, 8, bArrDigest.length);
                            System.arraycopy(bArrCopyOfRange2, 0, bArr5, i11, bArrCopyOfRange2.length);
                            if (Bytes.b(messageDigest.digest(bArr5), bArrCopyOfRange)) {
                                return;
                            }
                            av3.a("inconsistent");
                            return;
                        }
                        if (bArr4[i9] != 0) {
                            av3.a("inconsistent");
                            return;
                        }
                        i9++;
                    }
                }
            }
        }

        public /* synthetic */ InternalImpl(RSAPublicKey rSAPublicKey, Enums.HashType hashType, Enums.HashType hashType2, int i, byte[] bArr, byte[] bArr2, AnonymousClass1 anonymousClass1) {
            this(rSAPublicKey, hashType, hashType2, i, bArr, bArr2);
        }
    }
}
