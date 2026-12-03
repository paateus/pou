package com.google.crypto.tink.daead;

import com.google.crypto.tink.daead.AesSivParameters;
import com.google.crypto.tink.internal.TinkBugException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PredefinedDeterministicAeadParameters {
    public static final AesSivParameters a = (AesSivParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: bv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesSivParameters.b().b(64).c(AesSivParameters.Variant.b).a();
        }
    });

    private PredefinedDeterministicAeadParameters() {
    }
}
