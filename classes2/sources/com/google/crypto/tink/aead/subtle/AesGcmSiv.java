package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.aead.AesGcmSivKey;
import com.google.crypto.tink.aead.internal.AesGcmSiv;
import com.google.crypto.tink.subtle.EngineFactory;
import defpackage.bv3;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesGcmSiv implements Aead {
    public static final ThreadLocal b = new ThreadLocal<Cipher>() { // from class: com.google.crypto.tink.aead.subtle.AesGcmSiv.1
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                Cipher cipher = (Cipher) EngineFactory.b.a("AES/GCM-SIV/NoPadding");
                if (com.google.crypto.tink.aead.internal.AesGcmSiv.f(cipher)) {
                    return cipher;
                }
                return null;
            } catch (GeneralSecurityException e) {
                jr3.a(e);
                return null;
            }
        }
    };
    public final Aead a;

    public static Cipher d() throws GeneralSecurityException {
        try {
            Cipher cipher = (Cipher) b.get();
            if (cipher != null) {
                return cipher;
            }
            throw new GeneralSecurityException("AES GCM SIV cipher is invalid.");
        } catch (IllegalStateException e) {
            bv3.a("AES GCM SIV cipher is not available or is invalid.", e);
            return null;
        }
    }

    public static Aead e(AesGcmSivKey aesGcmSivKey) {
        return com.google.crypto.tink.aead.internal.AesGcmSiv.c(aesGcmSivKey, new AesGcmSiv.ThrowingSupplier() { // from class: u5
            @Override // com.google.crypto.tink.aead.internal.AesGcmSiv.ThrowingSupplier
            public final Object get() {
                return com.google.crypto.tink.aead.subtle.AesGcmSiv.d();
            }
        });
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] bArr, byte[] bArr2) {
        return this.a.a(bArr, bArr2);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] bArr, byte[] bArr2) {
        return this.a.b(bArr, bArr2);
    }
}
