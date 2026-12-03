package com.google.crypto.tink.subtle;

import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import defpackage.av3;
import defpackage.i71;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EllipticCurves {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum CurveType {
        NIST_P256,
        NIST_P384,
        NIST_P521
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum EcdsaEncoding {
        IEEE_P1363,
        DER
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum PointFormatType {
        UNCOMPRESSED,
        COMPRESSED,
        DO_NOT_USE_CRUNCHY_UNCOMPRESSED
    }

    private EllipticCurves() {
    }

    public static void a(ECPublicKey eCPublicKey) throws GeneralSecurityException {
        EllipticCurvesUtil.b(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
    }

    public static BigInteger b(BigInteger bigInteger, boolean z, EllipticCurve ellipticCurve) throws GeneralSecurityException {
        BigInteger bigIntegerL = l(ellipticCurve);
        BigInteger bigIntegerR = r(bigInteger.multiply(bigInteger).add(ellipticCurve.getA()).multiply(bigInteger).add(ellipticCurve.getB()).mod(bigIntegerL), bigIntegerL);
        return z != bigIntegerR.testBit(0) ? bigIntegerL.subtract(bigIntegerR).mod(bigIntegerL) : bigIntegerR;
    }

    public static byte[] c(byte[] bArr, int i) throws GeneralSecurityException {
        if (!q(bArr)) {
            av3.a("Invalid DER encoding");
            return null;
        }
        byte[] bArr2 = new byte[i];
        int i2 = (bArr[1] & 255) >= 128 ? 3 : 2;
        int i3 = i2 + 1;
        int i4 = i2 + 2;
        int i5 = bArr[i3];
        int i6 = bArr[i4] == 0 ? 1 : 0;
        System.arraycopy(bArr, i4 + i6, bArr2, ((i / 2) - i5) + i6, i5 - i6);
        int i7 = i4 + i5 + 1;
        int i8 = i7 + 1;
        int i9 = bArr[i7];
        int i10 = bArr[i8] != 0 ? 0 : 1;
        System.arraycopy(bArr, i8 + i10, bArr2, (i - i9) + i10, i9 - i10);
        return bArr2;
    }

    public static byte[] d(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2;
        int i;
        if (bArr.length % 2 != 0 || bArr.length == 0 || bArr.length > 132) {
            av3.a("Invalid IEEE_P1363 encoding");
            return null;
        }
        byte[] bArrV = v(Arrays.copyOf(bArr, bArr.length / 2));
        byte[] bArrV2 = v(Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length));
        int length = bArrV.length + 4 + bArrV2.length;
        if (length >= 128) {
            bArr2 = new byte[length + 3];
            bArr2[0] = 48;
            bArr2[1] = -127;
            bArr2[2] = (byte) length;
            i = 3;
        } else {
            bArr2 = new byte[length + 2];
            bArr2[0] = 48;
            bArr2[1] = (byte) length;
            i = 2;
        }
        int i2 = i + 1;
        bArr2[i] = 2;
        int i3 = i + 2;
        bArr2[i2] = (byte) bArrV.length;
        System.arraycopy(bArrV, 0, bArr2, i3, bArrV.length);
        int length2 = i3 + bArrV.length;
        bArr2[length2] = 2;
        bArr2[length2 + 1] = (byte) bArrV2.length;
        System.arraycopy(bArrV2, 0, bArr2, length2 + 2, bArrV2.length);
        return bArr2;
    }

    public static int e(EllipticCurve ellipticCurve) {
        return l(ellipticCurve).subtract(BigInteger.ONE).bitLength();
    }

    public static int f(EllipticCurve ellipticCurve) {
        return (e(ellipticCurve) + 7) / 8;
    }

    public static KeyPair g(CurveType curveType) {
        return h(i(curveType));
    }

    public static KeyPair h(ECParameterSpec eCParameterSpec) throws InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) EngineFactory.g.a("EC");
        keyPairGenerator.initialize(eCParameterSpec);
        return keyPairGenerator.generateKeyPair();
    }

    public static ECParameterSpec i(CurveType curveType) throws NoSuchAlgorithmException {
        int iOrdinal = curveType.ordinal();
        if (iOrdinal == 0) {
            return m();
        }
        if (iOrdinal == 1) {
            return n();
        }
        if (iOrdinal == 2) {
            return o();
        }
        throw new NoSuchAlgorithmException("curve not implemented:" + curveType);
    }

    public static ECPrivateKey j(CurveType curveType, byte[] bArr) throws NoSuchAlgorithmException {
        return (ECPrivateKey) ((KeyFactory) EngineFactory.h.a("EC")).generatePrivate(new ECPrivateKeySpec(BigIntegerEncoding.a(bArr), i(curveType)));
    }

    public static ECPublicKey k(CurveType curveType, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ECParameterSpec eCParameterSpecI = i(curveType);
        ECPoint eCPoint = new ECPoint(new BigInteger(1, bArr), new BigInteger(1, bArr2));
        EllipticCurvesUtil.b(eCPoint, eCParameterSpecI.getCurve());
        return (ECPublicKey) ((KeyFactory) EngineFactory.h.a("EC")).generatePublic(new ECPublicKeySpec(eCPoint, eCParameterSpecI));
    }

    public static BigInteger l(EllipticCurve ellipticCurve) {
        return EllipticCurvesUtil.d(ellipticCurve);
    }

    public static ECParameterSpec m() {
        return EllipticCurvesUtil.a;
    }

    public static ECParameterSpec n() {
        return EllipticCurvesUtil.b;
    }

    public static ECParameterSpec o() {
        return EllipticCurvesUtil.c;
    }

    public static boolean p(ECParameterSpec eCParameterSpec) {
        return EllipticCurvesUtil.i(eCParameterSpec);
    }

    public static boolean q(byte[] bArr) {
        int i;
        int i2;
        int i3;
        int i4;
        if (bArr.length < 8 || bArr[0] != 48) {
            return false;
        }
        int i5 = bArr[1] & 255;
        if (i5 == 129) {
            i5 = bArr[2] & 255;
            if (i5 < 128) {
                return false;
            }
            i = 2;
        } else {
            if (i5 == 128 || i5 > 129) {
                return false;
            }
            i = 1;
        }
        if (i5 != (bArr.length - 1) - i || bArr[i + 1] != 2 || (i4 = (i3 = i + 3 + (i2 = bArr[i + 2] & 255)) + 1) >= bArr.length || i2 == 0) {
            return false;
        }
        int i6 = i + 3;
        byte b = bArr[i6];
        if ((b & 255) >= 128) {
            return false;
        }
        if ((i2 > 1 && b == 0 && (bArr[i + 4] & 255) < 128) || bArr[i6 + i2] != 2) {
            return false;
        }
        int i7 = bArr[i4] & 255;
        if (i3 + 2 + i7 != bArr.length || i7 == 0) {
            return false;
        }
        byte b2 = bArr[i + 5 + i2];
        if ((b2 & 255) >= 128) {
            return false;
        }
        return i7 <= 1 || b2 != 0 || (bArr[(i + 6) + i2] & 255) >= 128;
    }

    public static BigInteger r(BigInteger bigInteger, BigInteger bigInteger2) throws GeneralSecurityException {
        BigInteger bigIntegerModPow;
        if (bigInteger2.signum() != 1) {
            throw new InvalidAlgorithmParameterException("p must be positive");
        }
        BigInteger bigIntegerMod = bigInteger.mod(bigInteger2);
        BigInteger bigInteger3 = BigInteger.ZERO;
        if (bigIntegerMod.equals(bigInteger3)) {
            return bigInteger3;
        }
        int i = 0;
        if (bigInteger2.testBit(0) && bigInteger2.testBit(1)) {
            bigIntegerModPow = bigIntegerMod.modPow(bigInteger2.add(BigInteger.ONE).shiftRight(2), bigInteger2);
        } else if (!bigInteger2.testBit(0) || bigInteger2.testBit(1)) {
            bigIntegerModPow = null;
        } else {
            BigInteger bigIntegerAdd = BigInteger.ONE;
            BigInteger bigIntegerShiftRight = bigInteger2.subtract(bigIntegerAdd).shiftRight(1);
            while (true) {
                BigInteger bigIntegerMod2 = bigIntegerAdd.multiply(bigIntegerAdd).subtract(bigIntegerMod).mod(bigInteger2);
                if (bigIntegerMod2.equals(BigInteger.ZERO)) {
                    return bigIntegerAdd;
                }
                BigInteger bigIntegerModPow2 = bigIntegerMod2.modPow(bigIntegerShiftRight, bigInteger2);
                BigInteger bigIntegerMod3 = BigInteger.ONE;
                if (bigIntegerModPow2.add(bigIntegerMod3).equals(bigInteger2)) {
                    BigInteger bigIntegerShiftRight2 = bigInteger2.add(bigIntegerMod3).shiftRight(1);
                    BigInteger bigIntegerMod4 = bigIntegerAdd;
                    for (int iBitLength = bigIntegerShiftRight2.bitLength() - 2; iBitLength >= 0; iBitLength--) {
                        BigInteger bigIntegerMultiply = bigIntegerMod4.multiply(bigIntegerMod3);
                        bigIntegerMod4 = bigIntegerMod4.multiply(bigIntegerMod4).add(bigIntegerMod3.multiply(bigIntegerMod3).mod(bigInteger2).multiply(bigIntegerMod2)).mod(bigInteger2);
                        BigInteger bigIntegerMod5 = bigIntegerMultiply.add(bigIntegerMultiply).mod(bigInteger2);
                        if (bigIntegerShiftRight2.testBit(iBitLength)) {
                            BigInteger bigIntegerMod6 = bigIntegerMod4.multiply(bigIntegerAdd).add(bigIntegerMod5.multiply(bigIntegerMod2)).mod(bigInteger2);
                            bigIntegerMod3 = bigIntegerAdd.multiply(bigIntegerMod5).add(bigIntegerMod4).mod(bigInteger2);
                            bigIntegerMod4 = bigIntegerMod6;
                        } else {
                            bigIntegerMod3 = bigIntegerMod5;
                        }
                    }
                    bigIntegerModPow = bigIntegerMod4;
                } else {
                    if (!bigIntegerModPow2.equals(bigIntegerMod3)) {
                        throw new InvalidAlgorithmParameterException("p is not prime");
                    }
                    bigIntegerAdd = bigIntegerAdd.add(bigIntegerMod3);
                    i++;
                    if (i == 128 && !bigInteger2.isProbablePrime(80)) {
                        throw new InvalidAlgorithmParameterException("p is not prime");
                    }
                }
            }
        }
        if (bigIntegerModPow == null || bigIntegerModPow.multiply(bigIntegerModPow).mod(bigInteger2).compareTo(bigIntegerMod) == 0) {
            return bigIntegerModPow;
        }
        av3.a("Could not find a modular square root");
        return null;
    }

    public static ECPoint s(EllipticCurve ellipticCurve, PointFormatType pointFormatType, byte[] bArr) throws GeneralSecurityException {
        int iF = f(ellipticCurve);
        int iOrdinal = pointFormatType.ordinal();
        boolean z = false;
        if (iOrdinal == 0) {
            if (bArr.length != (iF * 2) + 1) {
                av3.a("invalid point size");
                return null;
            }
            if (bArr[0] != 4) {
                av3.a("invalid point format");
                return null;
            }
            int i = iF + 1;
            ECPoint eCPoint = new ECPoint(new BigInteger(1, Arrays.copyOfRange(bArr, 1, i)), new BigInteger(1, Arrays.copyOfRange(bArr, i, bArr.length)));
            EllipticCurvesUtil.b(eCPoint, ellipticCurve);
            return eCPoint;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                i71.a("invalid format:", pointFormatType);
                return null;
            }
            if (bArr.length != iF * 2) {
                av3.a("invalid point size");
                return null;
            }
            ECPoint eCPoint2 = new ECPoint(new BigInteger(1, Arrays.copyOf(bArr, iF)), new BigInteger(1, Arrays.copyOfRange(bArr, iF, bArr.length)));
            EllipticCurvesUtil.b(eCPoint2, ellipticCurve);
            return eCPoint2;
        }
        BigInteger bigIntegerL = l(ellipticCurve);
        if (bArr.length != iF + 1) {
            av3.a("compressed point has wrong length");
            return null;
        }
        byte b = bArr[0];
        if (b != 2) {
            if (b != 3) {
                av3.a("invalid format");
                return null;
            }
            z = true;
        }
        BigInteger bigInteger = new BigInteger(1, Arrays.copyOfRange(bArr, 1, bArr.length));
        if (bigInteger.signum() != -1 && bigInteger.compareTo(bigIntegerL) < 0) {
            return new ECPoint(bigInteger, b(bigInteger, z, ellipticCurve));
        }
        av3.a("x is out of range");
        return null;
    }

    public static byte[] t(CurveType curveType, PointFormatType pointFormatType, ECPoint eCPoint) {
        return u(i(curveType).getCurve(), pointFormatType, eCPoint);
    }

    public static byte[] u(EllipticCurve ellipticCurve, PointFormatType pointFormatType, ECPoint eCPoint) throws GeneralSecurityException {
        EllipticCurvesUtil.b(eCPoint, ellipticCurve);
        int iF = f(ellipticCurve);
        int iOrdinal = pointFormatType.ordinal();
        if (iOrdinal == 0) {
            int i = (iF * 2) + 1;
            byte[] bArr = new byte[i];
            byte[] bArrB = BigIntegerEncoding.b(eCPoint.getAffineX());
            byte[] bArrB2 = BigIntegerEncoding.b(eCPoint.getAffineY());
            System.arraycopy(bArrB2, 0, bArr, i - bArrB2.length, bArrB2.length);
            System.arraycopy(bArrB, 0, bArr, (iF + 1) - bArrB.length, bArrB.length);
            bArr[0] = 4;
            return bArr;
        }
        if (iOrdinal == 1) {
            int i2 = iF + 1;
            byte[] bArr2 = new byte[i2];
            byte[] bArrB3 = BigIntegerEncoding.b(eCPoint.getAffineX());
            System.arraycopy(bArrB3, 0, bArr2, i2 - bArrB3.length, bArrB3.length);
            bArr2[0] = (byte) (eCPoint.getAffineY().testBit(0) ? 3 : 2);
            return bArr2;
        }
        if (iOrdinal != 2) {
            i71.a("invalid format:", pointFormatType);
            return null;
        }
        int i3 = iF * 2;
        byte[] bArr3 = new byte[i3];
        byte[] bArrB4 = BigIntegerEncoding.b(eCPoint.getAffineX());
        if (bArrB4.length > iF) {
            bArrB4 = Arrays.copyOfRange(bArrB4, bArrB4.length - iF, bArrB4.length);
        }
        byte[] bArrB5 = BigIntegerEncoding.b(eCPoint.getAffineY());
        if (bArrB5.length > iF) {
            bArrB5 = Arrays.copyOfRange(bArrB5, bArrB5.length - iF, bArrB5.length);
        }
        System.arraycopy(bArrB5, 0, bArr3, i3 - bArrB5.length, bArrB5.length);
        System.arraycopy(bArrB4, 0, bArr3, iF - bArrB4.length, bArrB4.length);
        return bArr3;
    }

    public static byte[] v(byte[] bArr) {
        int length = 0;
        while (length < bArr.length && bArr[length] == 0) {
            length++;
        }
        if (length == bArr.length) {
            length = bArr.length - 1;
        }
        int i = (bArr[length] & 128) == 128 ? 1 : 0;
        byte[] bArr2 = new byte[(bArr.length - length) + i];
        System.arraycopy(bArr, length, bArr2, i, bArr.length - length);
        return bArr2;
    }
}
