package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.mac.ChunkedMac;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.Provider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class ChunkedAesCmacImpl implements ChunkedMac {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility b = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public final AesCmacKey a;

    public ChunkedAesCmacImpl(AesCmacKey aesCmacKey) {
        this.a = aesCmacKey;
    }

    public static ChunkedMac a(AesCmacKey aesCmacKey) throws GeneralSecurityException {
        if (!b.e()) {
            av3.a("Cannot use AES-CMAC in FIPS-mode.");
            return null;
        }
        Provider providerA = ConscryptUtil.a();
        if (providerA != null) {
            try {
                return ChunkedAesCmacConscrypt.a(aesCmacKey, providerA);
            } catch (GeneralSecurityException unused) {
            }
        }
        return new ChunkedAesCmacImpl(aesCmacKey);
    }
}
