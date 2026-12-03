package com.google.crypto.tink.util;

import com.google.crypto.tink.SecretKeyAccess;
import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class SecretBigInteger {
    public final BigInteger a;

    public SecretBigInteger(BigInteger bigInteger) {
        this.a = bigInteger;
    }

    public static SecretBigInteger a(BigInteger bigInteger, SecretKeyAccess secretKeyAccess) {
        if (secretKeyAccess != null) {
            return new SecretBigInteger(bigInteger);
        }
        vo.a("SecretKeyAccess required");
        return null;
    }

    public BigInteger b(SecretKeyAccess secretKeyAccess) {
        if (secretKeyAccess != null) {
            return this.a;
        }
        vo.a("SecretKeyAccess required");
        return null;
    }
}
