package com.google.crypto.tink;

import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@CheckReturnValue
/* loaded from: /content/classes2.dex */
public final class SecretKeyAccess {
    public static final SecretKeyAccess a = new SecretKeyAccess();

    private SecretKeyAccess() {
    }

    public static SecretKeyAccess a() {
        return a;
    }

    public static SecretKeyAccess b(SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (secretKeyAccess != null) {
            return secretKeyAccess;
        }
        av3.a("SecretKeyAccess is required");
        return null;
    }
}
