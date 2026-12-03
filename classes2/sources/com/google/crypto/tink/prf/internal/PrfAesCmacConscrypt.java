package com.google.crypto.tink.prf.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.Prf;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class PrfAesCmacConscrypt implements Prf {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility c = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public final Key a;
    public final Provider b;

    public PrfAesCmacConscrypt(byte[] bArr, Provider provider) throws GeneralSecurityException {
        if (!c.e()) {
            av3.a("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module is not available");
            throw null;
        }
        this.a = new SecretKeySpec(bArr, "AES");
        this.b = provider;
    }

    public static Prf b(AesCmacPrfKey aesCmacPrfKey) throws GeneralSecurityException {
        Provider providerA = ConscryptUtil.a();
        if (providerA != null) {
            Mac.getInstance("AESCMAC", providerA);
            return new PrfAesCmacConscrypt(aesCmacPrfKey.e().d(InsecureSecretKeyAccess.a()), providerA);
        }
        av3.a("Conscrypt not available");
        return null;
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] a(byte[] bArr, int i) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength must not be larger than 16");
        }
        Mac mac = Mac.getInstance("AESCMAC", this.b);
        mac.init(this.a);
        byte[] bArrDoFinal = mac.doFinal(bArr);
        return i == bArrDoFinal.length ? bArrDoFinal : Arrays.copyOf(bArrDoFinal, i);
    }
}
