package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.AesCtrHmacAeadParameters;
import com.google.crypto.tink.aead.AesEaxParameters;
import com.google.crypto.tink.aead.AesGcmParameters;
import com.google.crypto.tink.aead.ChaCha20Poly1305Parameters;
import com.google.crypto.tink.aead.XAesGcmParameters;
import com.google.crypto.tink.aead.XChaCha20Poly1305Parameters;
import com.google.crypto.tink.internal.TinkBugException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PredefinedAeadParameters {
    public static final AesGcmParameters a = (AesGcmParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: su1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesGcmParameters.b().b(12).c(16).d(16).e(AesGcmParameters.Variant.b).a();
        }
    });
    public static final AesGcmParameters b = (AesGcmParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: tu1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesGcmParameters.b().b(12).c(32).d(16).e(AesGcmParameters.Variant.b).a();
        }
    });
    public static final AesEaxParameters c = (AesEaxParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: uu1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesEaxParameters.b().b(16).c(16).d(16).e(AesEaxParameters.Variant.b).a();
        }
    });
    public static final AesEaxParameters d = (AesEaxParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: vu1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesEaxParameters.b().b(16).c(32).d(16).e(AesEaxParameters.Variant.b).a();
        }
    });
    public static final AesCtrHmacAeadParameters e = (AesCtrHmacAeadParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: wu1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesCtrHmacAeadParameters.b().b(16).d(32).f(16).e(16).c(AesCtrHmacAeadParameters.HashType.d).g(AesCtrHmacAeadParameters.Variant.b).a();
        }
    });
    public static final AesCtrHmacAeadParameters f = (AesCtrHmacAeadParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: xu1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesCtrHmacAeadParameters.b().b(32).d(32).f(32).e(16).c(AesCtrHmacAeadParameters.HashType.d).g(AesCtrHmacAeadParameters.Variant.b).a();
        }
    });
    public static final ChaCha20Poly1305Parameters g = ChaCha20Poly1305Parameters.b(ChaCha20Poly1305Parameters.Variant.b);
    public static final XChaCha20Poly1305Parameters h = XChaCha20Poly1305Parameters.c(XChaCha20Poly1305Parameters.Variant.b);
    public static final XAesGcmParameters i = (XAesGcmParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: yu1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return XAesGcmParameters.b(XAesGcmParameters.Variant.b, 12);
        }
    });
    public static final XAesGcmParameters j = (XAesGcmParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: zu1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return XAesGcmParameters.b(XAesGcmParameters.Variant.c, 12);
        }
    });
    public static final XAesGcmParameters k;
    public static final XAesGcmParameters l;

    static {
        XAesGcmParameters xAesGcmParameters = (XAesGcmParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: av1
            @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
            public final Object get() {
                return XAesGcmParameters.b(XAesGcmParameters.Variant.c, 8);
            }
        });
        k = xAesGcmParameters;
        l = xAesGcmParameters;
    }

    private PredefinedAeadParameters() {
    }
}
