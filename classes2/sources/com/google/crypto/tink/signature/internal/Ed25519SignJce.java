package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.Ed25519PrivateKey;
import com.google.crypto.tink.subtle.Bytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PKCS8EncodedKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class Ed25519SignJce implements PublicKeySign {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public static final byte[] f = {48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 112, 4, 34, 4, 32};
    public final byte[] a;
    public final byte[] b;
    public final PrivateKey c;
    public final Provider d;

    public Ed25519SignJce(byte[] bArr, byte[] bArr2, byte[] bArr3, Provider provider) throws GeneralSecurityException {
        if (!e.e()) {
            av3.a("Can not use Ed25519 in FIPS-mode.");
            throw null;
        }
        this.a = bArr2;
        this.b = bArr3;
        this.d = provider;
        this.c = KeyFactory.getInstance("Ed25519", provider).generatePrivate(new PKCS8EncodedKeySpec(e(bArr)));
    }

    public static Provider b() throws NoSuchProviderException {
        Provider providerA = ConscryptUtil.a();
        if (providerA != null) {
            return providerA;
        }
        throw new NoSuchProviderException("Ed25519SignJce requires the Conscrypt provider.");
    }

    public static PublicKeySign c(Ed25519PrivateKey ed25519PrivateKey) {
        return d(ed25519PrivateKey, b());
    }

    public static PublicKeySign d(Ed25519PrivateKey ed25519PrivateKey, Provider provider) {
        return new Ed25519SignJce(ed25519PrivateKey.h().d(InsecureSecretKeyAccess.a()), ed25519PrivateKey.c().d(), ed25519PrivateKey.b().c().equals(Ed25519Parameters.Variant.d) ? new byte[]{0} : new byte[0], provider);
    }

    public static byte[] e(byte[] bArr) {
        if (bArr.length == 32) {
            return Bytes.a(f, bArr);
        }
        u44.a("Given private key's length is not %s", new Object[]{32});
        return null;
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        Signature signature = Signature.getInstance("Ed25519", this.d);
        signature.initSign(this.c);
        signature.update(bArr);
        signature.update(this.b);
        byte[] bArrSign = signature.sign();
        byte[] bArr2 = this.a;
        return bArr2.length == 0 ? bArrSign : Bytes.a(bArr2, bArrSign);
    }
}
