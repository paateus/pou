package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.mac.AesCmacParameters;
import com.google.crypto.tink.mac.ChunkedMac;
import com.google.crypto.tink.mac.ChunkedMacComputation;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.bv3;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class ChunkedAesCmacConscrypt implements ChunkedMac {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public final byte[] a;
    public final AesCmacParameters b;
    public final SecretKeySpec c;
    public final Provider d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class AesCmacComputation implements ChunkedMacComputation {
        public static final byte[] a = {0};
    }

    public ChunkedAesCmacConscrypt(AesCmacKey aesCmacKey, Provider provider) throws GeneralSecurityException {
        if (provider == null) {
            kn.a("conscrypt is null");
            throw null;
        }
        if (!e.e()) {
            av3.a("Cannot use AES-CMAC in FIPS-mode.");
            throw null;
        }
        try {
            Mac.getInstance("AESCMAC", provider);
            this.d = provider;
            this.a = aesCmacKey.c().d();
            this.b = aesCmacKey.b();
            this.c = b(aesCmacKey);
        } catch (NoSuchAlgorithmException e2) {
            bv3.a("AES-CMAC not available.", e2);
            throw null;
        }
    }

    public static ChunkedMac a(AesCmacKey aesCmacKey, Provider provider) {
        return new ChunkedAesCmacConscrypt(aesCmacKey, provider);
    }

    public static SecretKeySpec b(AesCmacKey aesCmacKey) {
        return new SecretKeySpec(aesCmacKey.f().d(InsecureSecretKeyAccess.a()), "AES");
    }
}
