package com.google.crypto.tink.signature;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.util.SecretBigInteger;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class EcdsaPrivateKey extends SignaturePrivateKey {
    public final EcdsaPublicKey a;
    public final SecretBigInteger b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public EcdsaPublicKey a;
        public SecretBigInteger b;

        private Builder() {
            this.a = null;
            this.b = null;
        }

        public static void d(BigInteger bigInteger, ECPoint eCPoint, EcdsaParameters.CurveType curveType) throws GeneralSecurityException {
            BigInteger order = curveType.a().getOrder();
            if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
                av3.a("Invalid private value");
            } else {
                if (EllipticCurvesUtil.k(bigInteger, curveType.a()).equals(eCPoint)) {
                    return;
                }
                av3.a("Invalid private value");
            }
        }

        public EcdsaPrivateKey a() throws GeneralSecurityException {
            if (this.a == null) {
                av3.a("Cannot build without a ecdsa public key");
                return null;
            }
            SecretBigInteger secretBigInteger = this.b;
            if (secretBigInteger != null) {
                d(secretBigInteger.b(InsecureSecretKeyAccess.a()), this.a.g(), this.a.b().c());
                return new EcdsaPrivateKey(this.a, this.b);
            }
            av3.a("Cannot build without a private value");
            return null;
        }

        public Builder b(SecretBigInteger secretBigInteger) {
            this.b = secretBigInteger;
            return this;
        }

        public Builder c(EcdsaPublicKey ecdsaPublicKey) {
            this.a = ecdsaPublicKey;
            return this;
        }
    }

    public EcdsaPrivateKey(EcdsaPublicKey ecdsaPublicKey, SecretBigInteger secretBigInteger) {
        this.a = ecdsaPublicKey;
        this.b = secretBigInteger;
    }

    public static Builder f() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public EcdsaParameters b() {
        return this.a.b();
    }

    public SecretBigInteger h() {
        return this.b;
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public EcdsaPublicKey e() {
        return this.a;
    }
}
