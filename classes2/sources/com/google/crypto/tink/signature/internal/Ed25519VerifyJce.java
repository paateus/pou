package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.Ed25519PublicKey;
import com.google.crypto.tink.subtle.Bytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class Ed25519VerifyJce implements PublicKeyVerify {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public static final byte[] f = {48, 42, 48, 5, 6, 3, 43, 101, 112, 3, 33, 0};
    public final PublicKey a;
    public final byte[] b;
    public final byte[] c;
    public final Provider d;

    public Ed25519VerifyJce(byte[] bArr, byte[] bArr2, byte[] bArr3, Provider provider) throws GeneralSecurityException {
        if (!e.e()) {
            av3.a("Can not use Ed25519 in FIPS-mode.");
            throw null;
        }
        this.a = KeyFactory.getInstance("Ed25519", provider).generatePublic(new X509EncodedKeySpec(e(bArr)));
        this.b = bArr2;
        this.c = bArr3;
        this.d = provider;
    }

    public static Provider b() throws NoSuchProviderException {
        Provider providerA = ConscryptUtil.a();
        if (providerA != null) {
            return providerA;
        }
        throw new NoSuchProviderException("Ed25519VerifyJce requires the Conscrypt provider.");
    }

    public static PublicKeyVerify c(Ed25519PublicKey ed25519PublicKey) {
        return d(ed25519PublicKey, b());
    }

    public static PublicKeyVerify d(Ed25519PublicKey ed25519PublicKey, Provider provider) throws GeneralSecurityException {
        if (e.e()) {
            return new Ed25519VerifyJce(ed25519PublicKey.h().d(), ed25519PublicKey.c().d(), ed25519PublicKey.b().c().equals(Ed25519Parameters.Variant.d) ? new byte[]{0} : new byte[0], provider);
        }
        av3.a("Can not use Ed25519 in FIPS-mode.");
        return null;
    }

    public static byte[] e(byte[] bArr) {
        if (bArr.length == 32) {
            return Bytes.a(f, bArr);
        }
        u44.a("Given public key's length is not %s.", new Object[]{32});
        return null;
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        boolean zVerify;
        int length = bArr.length;
        byte[] bArr3 = this.b;
        if (length != bArr3.length + 64) {
            throw new GeneralSecurityException(String.format("Invalid signature length: %s", 64));
        }
        if (!Util.e(bArr3, bArr)) {
            av3.a("Invalid signature (output prefix mismatch)");
            return;
        }
        Signature signature = Signature.getInstance("Ed25519", this.d);
        signature.initVerify(this.a);
        signature.update(bArr2);
        signature.update(this.c);
        try {
            zVerify = signature.verify(bArr, this.b.length, 64);
        } catch (RuntimeException unused) {
            zVerify = false;
        }
        if (zVerify) {
            return;
        }
        av3.a("Signature check failed.");
    }
}
