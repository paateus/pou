package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.MlDsaParameters;
import com.google.crypto.tink.signature.MlDsaPublicKey;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.EncodedKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class MlDsaVerifyConscrypt implements PublicKeyVerify {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public final byte[] a;
    public final PublicKey b;
    public final String c;
    public final int d;
    public final Provider e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class RawKeySpec extends EncodedKeySpec {
        public RawKeySpec(byte[] bArr) {
            super(bArr);
        }

        @Override // java.security.spec.EncodedKeySpec
        public String getFormat() {
            return "raw";
        }
    }

    public MlDsaVerifyConscrypt(byte[] bArr, PublicKey publicKey, String str, int i, Provider provider) {
        this.a = bArr;
        this.b = publicKey;
        this.c = str;
        this.d = i;
        this.e = provider;
    }

    public static PublicKeyVerify b(MlDsaPublicKey mlDsaPublicKey) throws GeneralSecurityException {
        if (!f.e()) {
            av3.a("Can not use ML-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
            return null;
        }
        Provider providerA = ConscryptUtil.a();
        if (providerA != null) {
            return c(mlDsaPublicKey, providerA);
        }
        av3.a("Obtaining Conscrypt provider failed");
        return null;
    }

    public static PublicKeyVerify c(MlDsaPublicKey mlDsaPublicKey, Provider provider) throws GeneralSecurityException {
        if (provider == null) {
            vo.a("provider must not be null");
            return null;
        }
        if (!f.e()) {
            av3.a("Can not use ML-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
            return null;
        }
        if (mlDsaPublicKey.b().c() == MlDsaParameters.MlDsaInstance.b) {
            return new MlDsaVerifyConscrypt(mlDsaPublicKey.c().d(), KeyFactory.getInstance("ML-DSA-65", provider).generatePublic(new RawKeySpec(mlDsaPublicKey.g().d())), "ML-DSA-65", 3309, provider);
        }
        av3.a("Only ML-DSA-65 currently supported");
        return null;
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!Util.e(this.a, bArr)) {
            av3.a("Invalid signature (output prefix mismatch)");
            return;
        }
        if (bArr.length != this.a.length + this.d) {
            av3.a("Invalid signature length");
            return;
        }
        Signature signature = Signature.getInstance(this.c, this.e);
        signature.initVerify(this.b);
        signature.update(bArr2);
        if (signature.verify(bArr, this.a.length, this.d)) {
            return;
        }
        av3.a("Invalid signature");
    }
}
