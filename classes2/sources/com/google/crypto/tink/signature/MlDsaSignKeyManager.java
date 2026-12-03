package com.google.crypto.tink.signature;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.signature.internal.MlDsaVerifyConscrypt;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Provider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class MlDsaSignKeyManager {
    public static final KeyCreator a = new KeyCreator() { // from class: com.google.crypto.tink.signature.a
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return MlDsaSignKeyManager.b((MlDsaParameters) parameters, num);
        }
    };
    public static final TinkFipsUtil.AlgorithmFipsCompatibility b = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;

    private MlDsaSignKeyManager() {
    }

    public static MlDsaPrivateKey b(MlDsaParameters mlDsaParameters, Integer num) throws GeneralSecurityException {
        Provider providerA = ConscryptUtil.a();
        if (providerA == null) {
            av3.a("Obtaining Conscrypt provider failed");
            return null;
        }
        KeyPair keyPairGenerateKeyPair = KeyPairGenerator.getInstance("ML-DSA-65", providerA).generateKeyPair();
        KeyFactory keyFactory = KeyFactory.getInstance("ML-DSA-65", providerA);
        return MlDsaPrivateKey.f(MlDsaPublicKey.e().e(Bytes.a(((MlDsaVerifyConscrypt.RawKeySpec) keyFactory.getKeySpec(keyPairGenerateKeyPair.getPublic(), MlDsaVerifyConscrypt.RawKeySpec.class)).getEncoded())).d(mlDsaParameters).c(num).a(), SecretBytes.a(((MlDsaVerifyConscrypt.RawKeySpec) keyFactory.getKeySpec(keyPairGenerateKeyPair.getPrivate(), MlDsaVerifyConscrypt.RawKeySpec.class)).getEncoded(), InsecureSecretKeyAccess.a()));
    }
}
