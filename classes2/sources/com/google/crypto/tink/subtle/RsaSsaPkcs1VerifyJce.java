package com.google.crypto.tink.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.EnumTypeProtoConverter;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;
import com.google.crypto.tink.signature.internal.RsaSsaPkcs1VerifyConscrypt;
import com.google.crypto.tink.subtle.Enums;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.i71;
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
public final class RsaSsaPkcs1VerifyJce implements PublicKeyVerify {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility b = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    public static final byte[] c = new byte[0];
    public static final byte[] d = {0};
    public static final EnumTypeProtoConverter e = EnumTypeProtoConverter.a().a(Enums.HashType.SHA256, RsaSsaPkcs1Parameters.HashType.b).a(Enums.HashType.SHA384, RsaSsaPkcs1Parameters.HashType.c).a(Enums.HashType.SHA512, RsaSsaPkcs1Parameters.HashType.d).b();
    public final PublicKeyVerify a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce$1, reason: invalid class name */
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

    public static PublicKeyVerify b(RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKey) {
        try {
            return RsaSsaPkcs1VerifyConscrypt.c(rsaSsaPkcs1PublicKey);
        } catch (NoSuchProviderException unused) {
            return new InternalJavaImpl((RSAPublicKey) ((KeyFactory) EngineFactory.h.a("RSA")).generatePublic(new RSAPublicKeySpec(rsaSsaPkcs1PublicKey.f(), rsaSsaPkcs1PublicKey.b().e())), (Enums.HashType) e.c(rsaSsaPkcs1PublicKey.b().c()), rsaSsaPkcs1PublicKey.c().d(), rsaSsaPkcs1PublicKey.b().f().equals(RsaSsaPkcs1Parameters.Variant.d) ? d : c, null);
        }
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] bArr, byte[] bArr2) {
        this.a.a(bArr, bArr2);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class InternalJavaImpl implements PublicKeyVerify {
        public final RSAPublicKey a;
        public final Enums.HashType b;
        public final byte[] c;
        public final byte[] d;

        public InternalJavaImpl(RSAPublicKey rSAPublicKey, Enums.HashType hashType, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (TinkFipsUtil.c()) {
                av3.a("Conscrypt is not available, and we cannot use Java Implementation of RSA-PKCS1.5 in FIPS-mode.");
                throw null;
            }
            Validators.e(hashType);
            Validators.c(rSAPublicKey.getModulus().bitLength());
            Validators.d(rSAPublicKey.getPublicExponent());
            this.a = rSAPublicKey;
            this.b = hashType;
            this.c = bArr;
            this.d = bArr2;
        }

        private void c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            BigInteger publicExponent = this.a.getPublicExponent();
            BigInteger modulus = this.a.getModulus();
            int iBitLength = (modulus.bitLength() + 7) / 8;
            if (iBitLength != bArr.length) {
                av3.a("invalid signature's length");
                return;
            }
            BigInteger bigIntegerA = SubtleUtil.a(bArr);
            if (bigIntegerA.compareTo(modulus) >= 0) {
                av3.a("signature out of range");
            } else {
                if (Bytes.b(SubtleUtil.b(bigIntegerA.modPow(publicExponent, modulus), iBitLength), b(bArr2, iBitLength, this.b))) {
                    return;
                }
                av3.a("invalid signature");
            }
        }

        @Override // com.google.crypto.tink.PublicKeyVerify
        public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            byte[] bArr3 = this.c;
            if (bArr3.length == 0) {
                c(bArr, bArr2);
            } else if (Util.e(bArr3, bArr)) {
                c(Arrays.copyOfRange(bArr, this.c.length, bArr.length), bArr2);
            } else {
                av3.a("Invalid signature (output prefix mismatch)");
            }
        }

        public final byte[] b(byte[] bArr, int i, Enums.HashType hashType) throws GeneralSecurityException {
            Validators.e(hashType);
            MessageDigest messageDigest = (MessageDigest) EngineFactory.e.a(SubtleUtil.f(this.b));
            messageDigest.update(bArr);
            byte[] bArr2 = this.d;
            if (bArr2.length != 0) {
                messageDigest.update(bArr2);
            }
            byte[] bArrDigest = messageDigest.digest();
            byte[] bArrD = d(hashType);
            if (i < bArrD.length + bArrDigest.length + 11) {
                av3.a("intended encoded message length too short");
                return null;
            }
            byte[] bArr3 = new byte[i];
            bArr3[0] = 0;
            bArr3[1] = 1;
            int i2 = 2;
            int i3 = 0;
            while (i3 < (i - r9) - 3) {
                bArr3[i2] = -1;
                i3++;
                i2++;
            }
            int i4 = i2 + 1;
            bArr3[i2] = 0;
            System.arraycopy(bArrD, 0, bArr3, i4, bArrD.length);
            System.arraycopy(bArrDigest, 0, bArr3, i4 + bArrD.length, bArrDigest.length);
            return bArr3;
        }

        public final byte[] d(Enums.HashType hashType) throws GeneralSecurityException {
            int i = AnonymousClass1.a[hashType.ordinal()];
            if (i == 1) {
                return Hex.a("3031300d060960864801650304020105000420");
            }
            if (i == 2) {
                return Hex.a("3041300d060960864801650304020205000430");
            }
            if (i == 3) {
                return Hex.a("3051300d060960864801650304020305000440");
            }
            i71.a("Unsupported hash ", hashType);
            return null;
        }

        public /* synthetic */ InternalJavaImpl(RSAPublicKey rSAPublicKey, Enums.HashType hashType, byte[] bArr, byte[] bArr2, AnonymousClass1 anonymousClass1) {
            this(rSAPublicKey, hashType, bArr, bArr2);
        }
    }
}
