package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.hybrid.internal.X25519;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
final class X25519HpkeKem implements HpkeKem {
    public final HkdfHpkeKdf a;
    public final X25519 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class X25519Java implements X25519 {
        private X25519Java() {
        }

        @Override // com.google.crypto.tink.hybrid.internal.X25519
        public X25519.KeyPair a() {
            byte[] bArrB = com.google.crypto.tink.subtle.X25519.b();
            return new X25519.KeyPair(bArrB, com.google.crypto.tink.subtle.X25519.c(bArrB));
        }
    }

    public X25519HpkeKem(HkdfHpkeKdf hkdfHpkeKdf) {
        X25519 x25519Java;
        this.a = hkdfHpkeKdf;
        try {
            x25519Java = X25519Conscrypt.b();
        } catch (GeneralSecurityException unused) {
            x25519Java = new X25519Java();
        }
        this.b = x25519Java;
    }
}
