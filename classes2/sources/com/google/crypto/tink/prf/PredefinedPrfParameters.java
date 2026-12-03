package com.google.crypto.tink.prf;

import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.HkdfPrfParameters;
import com.google.crypto.tink.prf.HmacPrfParameters;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PredefinedPrfParameters {
    public static final HkdfPrfParameters a = (HkdfPrfParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: kv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return HkdfPrfParameters.b().c(32).b(HkdfPrfParameters.HashType.d).a();
        }
    });
    public static final HmacPrfParameters b = (HmacPrfParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: lv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return HmacPrfParameters.b().c(32).b(HmacPrfParameters.HashType.d).a();
        }
    });
    public static final HmacPrfParameters c = (HmacPrfParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: mv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return HmacPrfParameters.b().c(64).b(HmacPrfParameters.HashType.f).a();
        }
    });
    public static final AesCmacPrfParameters d = (AesCmacPrfParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: nv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesCmacPrfParameters.b(32);
        }
    });

    private PredefinedPrfParameters() {
    }
}
