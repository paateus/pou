package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.subtle.X25519;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.i71;
import defpackage.jq0;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class HpkePrivateKey extends HybridPrivateKey {
    public final HpkePublicKey a;
    public final SecretBytes b;

    public HpkePrivateKey(HpkePublicKey hpkePublicKey, SecretBytes secretBytes) {
        this.a = hpkePublicKey;
        this.b = secretBytes;
    }

    public static HpkePrivateKey f(HpkePublicKey hpkePublicKey, SecretBytes secretBytes) throws GeneralSecurityException {
        if (hpkePublicKey == null) {
            av3.a("HPKE private key cannot be constructed without an HPKE public key");
            return null;
        }
        if (secretBytes == null) {
            av3.a("HPKE private key cannot be constructed without secret");
            return null;
        }
        m(hpkePublicKey.b().e(), secretBytes);
        l(hpkePublicKey.b().e(), hpkePublicKey.i().d(), secretBytes.d(InsecureSecretKeyAccess.a()));
        return new HpkePrivateKey(hpkePublicKey, secretBytes);
    }

    public static ECParameterSpec g(HpkeParameters.KemId kemId) {
        if (kemId == HpkeParameters.KemId.c) {
            return EllipticCurves.m();
        }
        if (kemId == HpkeParameters.KemId.d) {
            return EllipticCurves.n();
        }
        if (kemId == HpkeParameters.KemId.e) {
            return EllipticCurves.o();
        }
        jq0.a("Unable to determine NIST curve params for ", kemId);
        return null;
    }

    public static boolean k(HpkeParameters.KemId kemId) {
        return kemId == HpkeParameters.KemId.c || kemId == HpkeParameters.KemId.d || kemId == HpkeParameters.KemId.e;
    }

    public static void l(HpkeParameters.KemId kemId, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!k(kemId)) {
            if (kemId != HpkeParameters.KemId.f) {
                jq0.a("Unable to validate key pair for ", kemId);
                return;
            } else {
                if (Arrays.equals(X25519.c(bArr2), bArr)) {
                    return;
                }
                av3.a("Invalid private key for public key.");
                return;
            }
        }
        ECParameterSpec eCParameterSpecG = g(kemId);
        BigInteger order = eCParameterSpecG.getOrder();
        BigInteger bigIntegerA = BigIntegerEncoding.a(bArr2);
        if (bigIntegerA.signum() <= 0 || bigIntegerA.compareTo(order) >= 0) {
            av3.a("Invalid private key.");
        } else {
            if (EllipticCurvesUtil.k(bigIntegerA, eCParameterSpecG).equals(EllipticCurves.s(eCParameterSpecG.getCurve(), EllipticCurves.PointFormatType.UNCOMPRESSED, bArr))) {
                return;
            }
            av3.a("Invalid private key for public key.");
        }
    }

    public static void m(HpkeParameters.KemId kemId, SecretBytes secretBytes) throws GeneralSecurityException {
        int iC = secretBytes.c();
        String str = "Encoded private key byte length for " + kemId + " must be %d, not " + iC;
        if (kemId == HpkeParameters.KemId.c) {
            if (iC != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
            return;
        }
        if (kemId == HpkeParameters.KemId.d) {
            if (iC != 48) {
                throw new GeneralSecurityException(String.format(str, 48));
            }
        } else if (kemId == HpkeParameters.KemId.e) {
            if (iC != 66) {
                throw new GeneralSecurityException(String.format(str, 66));
            }
        } else if (kemId != HpkeParameters.KemId.f) {
            i71.a("Unable to validate private key length for ", kemId);
        } else if (iC != 32) {
            throw new GeneralSecurityException(String.format(str, 32));
        }
    }

    @Override // com.google.crypto.tink.hybrid.HybridPrivateKey
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public HpkeParameters b() {
        return this.a.b();
    }

    public SecretBytes i() {
        return this.b;
    }

    @Override // com.google.crypto.tink.hybrid.HybridPrivateKey
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public HpkePublicKey e() {
        return this.a;
    }
}
