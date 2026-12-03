package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.hybrid.EciesParameters;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.subtle.X25519;
import com.google.crypto.tink.util.SecretBigInteger;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.jq0;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class EciesPrivateKey extends HybridPrivateKey {
    public final EciesPublicKey a;
    public final SecretBigInteger b;
    public final SecretBytes c;

    public EciesPrivateKey(EciesPublicKey eciesPublicKey, SecretBigInteger secretBigInteger, SecretBytes secretBytes) {
        this.a = eciesPublicKey;
        this.b = secretBigInteger;
        this.c = secretBytes;
    }

    public static EciesPrivateKey f(EciesPublicKey eciesPublicKey, SecretBytes secretBytes) throws GeneralSecurityException {
        if (eciesPublicKey == null) {
            av3.a("ECIES private key cannot be constructed without an ECIES public key");
            return null;
        }
        if (eciesPublicKey.k() == null) {
            av3.a("ECIES private key for X25519 curve cannot be constructed with NIST-curve public key");
            return null;
        }
        if (secretBytes != null) {
            n(secretBytes.d(InsecureSecretKeyAccess.a()), eciesPublicKey.k().d());
            return new EciesPrivateKey(eciesPublicKey, null, secretBytes);
        }
        av3.a("ECIES private key cannot be constructed without secret");
        return null;
    }

    public static EciesPrivateKey g(EciesPublicKey eciesPublicKey, SecretBigInteger secretBigInteger) throws GeneralSecurityException {
        if (eciesPublicKey == null) {
            av3.a("ECIES private key cannot be constructed without an ECIES public key");
            return null;
        }
        if (eciesPublicKey.h() == null) {
            av3.a("ECIES private key for NIST curve cannot be constructed with X25519-curve public key");
            return null;
        }
        if (secretBigInteger != null) {
            m(secretBigInteger.b(InsecureSecretKeyAccess.a()), eciesPublicKey.h(), eciesPublicKey.b().e());
            return new EciesPrivateKey(eciesPublicKey, secretBigInteger, null);
        }
        av3.a("ECIES private key cannot be constructed without secret");
        return null;
    }

    public static ECParameterSpec l(EciesParameters.CurveType curveType) {
        if (curveType == EciesParameters.CurveType.b) {
            return EllipticCurves.m();
        }
        if (curveType == EciesParameters.CurveType.c) {
            return EllipticCurves.n();
        }
        if (curveType == EciesParameters.CurveType.d) {
            return EllipticCurves.o();
        }
        jq0.a("Unable to determine NIST curve type for ", curveType);
        return null;
    }

    public static void m(BigInteger bigInteger, ECPoint eCPoint, EciesParameters.CurveType curveType) throws GeneralSecurityException {
        BigInteger order = l(curveType).getOrder();
        if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
            av3.a("Invalid private value");
        } else {
            if (EllipticCurvesUtil.k(bigInteger, l(curveType)).equals(eCPoint)) {
                return;
            }
            av3.a("Invalid private value");
        }
    }

    public static void n(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length != 32) {
            av3.a("Private key bytes length for X25519 curve must be 32");
        } else {
            if (Arrays.equals(X25519.c(bArr), bArr2)) {
                return;
            }
            av3.a("Invalid private key for public key.");
        }
    }

    public SecretBigInteger h() {
        return this.b;
    }

    @Override // com.google.crypto.tink.hybrid.HybridPrivateKey
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public EciesParameters b() {
        return this.a.b();
    }

    @Override // com.google.crypto.tink.hybrid.HybridPrivateKey
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public EciesPublicKey e() {
        return this.a;
    }

    public SecretBytes k() {
        return this.c;
    }
}
