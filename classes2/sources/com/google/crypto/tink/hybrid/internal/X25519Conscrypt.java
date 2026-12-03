package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.hybrid.internal.X25519;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.Util;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.KeyAgreement;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class X25519Conscrypt implements X25519 {
    public static final byte[] b = {48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 110, 4, 34, 4, 32};
    public static final byte[] c = {48, 42, 48, 5, 6, 3, 43, 101, 110, 3, 33, 0};
    public final Provider a;

    public X25519Conscrypt(Provider provider) {
        this.a = provider;
    }

    public static X25519 b() throws GeneralSecurityException {
        Provider providerA = ConscryptUtil.a();
        if (providerA == null) {
            av3.a("Conscrypt is not available.");
            return null;
        }
        KeyFactory.getInstance("XDH", providerA);
        KeyAgreement.getInstance("XDH", providerA);
        X25519Conscrypt x25519Conscrypt = new X25519Conscrypt(providerA);
        x25519Conscrypt.a();
        return x25519Conscrypt;
    }

    @Override // com.google.crypto.tink.hybrid.internal.X25519
    public X25519.KeyPair a() throws GeneralSecurityException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("XDH", this.a);
        keyPairGenerator.initialize(255);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        byte[] encoded = keyPairGenerateKeyPair.getPrivate().getEncoded();
        int length = encoded.length;
        byte[] bArr = b;
        if (length != bArr.length + 32) {
            av3.a("Invalid encoded private key length");
            return null;
        }
        if (!Util.e(bArr, encoded)) {
            av3.a("Invalid encoded private key prefix");
            return null;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(encoded, bArr.length, encoded.length);
        byte[] encoded2 = keyPairGenerateKeyPair.getPublic().getEncoded();
        int length2 = encoded2.length;
        byte[] bArr2 = c;
        if (length2 != bArr2.length + 32) {
            av3.a("Invalid encoded public key length");
            return null;
        }
        if (Util.e(bArr2, encoded2)) {
            return new X25519.KeyPair(bArrCopyOfRange, Arrays.copyOfRange(encoded2, bArr2.length, encoded2.length));
        }
        av3.a("Invalid encoded public key prefix");
        return null;
    }
}
