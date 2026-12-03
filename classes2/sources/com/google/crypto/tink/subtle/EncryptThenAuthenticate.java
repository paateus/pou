package com.google.crypto.tink.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Mac;
import com.google.crypto.tink.aead.AesCtrHmacAeadKey;
import com.google.crypto.tink.internal.Util;
import defpackage.av3;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EncryptThenAuthenticate implements Aead {
    public final IndCpaCipher a;
    public final Mac b;
    public final int c;
    public final byte[] d;

    public EncryptThenAuthenticate(IndCpaCipher indCpaCipher, Mac mac, int i, byte[] bArr) {
        this.a = indCpaCipher;
        this.b = mac;
        this.c = i;
        this.d = bArr;
    }

    public static Aead c(AesCtrHmacAeadKey aesCtrHmacAeadKey) {
        return new EncryptThenAuthenticate(new AesCtrJceCipher(aesCtrHmacAeadKey.f().d(InsecureSecretKeyAccess.a()), aesCtrHmacAeadKey.b().f()), new PrfMac(new PrfHmacJce("HMAC" + aesCtrHmacAeadKey.b().d(), new SecretKeySpec(aesCtrHmacAeadKey.g().d(InsecureSecretKeyAccess.a()), "HMAC")), aesCtrHmacAeadKey.b().g()), aesCtrHmacAeadKey.b().g(), aesCtrHmacAeadKey.c().d());
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArrA = this.a.a(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return Bytes.a(this.d, bArrA, this.b.b(Bytes.a(bArr2, bArrA, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8))));
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i = this.c;
        byte[] bArr3 = this.d;
        if (length < i + bArr3.length) {
            av3.a("Decryption failed (ciphertext too short).");
            return null;
        }
        if (!Util.e(bArr3, bArr)) {
            av3.a("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, this.d.length, bArr.length - this.c);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - this.c, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.b.a(bArrCopyOfRange2, Bytes.a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8)));
        return this.a.b(bArrCopyOfRange);
    }
}
