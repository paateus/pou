package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.aead.AesCtrHmacAeadParameters;
import com.google.crypto.tink.aead.AesGcmParameters;
import com.google.crypto.tink.hybrid.EciesParameters;
import com.google.crypto.tink.internal.TinkBugException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PredefinedHybridParameters {
    public static final EciesParameters a = (EciesParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: cv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return EciesParameters.d().b(EciesParameters.CurveType.b).d(EciesParameters.HashType.d).e(EciesParameters.PointFormat.c).g(EciesParameters.Variant.b).c(AesGcmParameters.b().b(12).c(16).d(16).e(AesGcmParameters.Variant.d).a()).a();
        }
    });
    public static final EciesParameters b = (EciesParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: dv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return EciesParameters.d().b(EciesParameters.CurveType.b).d(EciesParameters.HashType.d).e(EciesParameters.PointFormat.b).g(EciesParameters.Variant.d).c(AesGcmParameters.b().b(12).c(16).d(16).e(AesGcmParameters.Variant.d).a()).a();
        }
    });
    public static final EciesParameters c = (EciesParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: ev1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return EciesParameters.d().b(EciesParameters.CurveType.b).d(EciesParameters.HashType.d).e(EciesParameters.PointFormat.c).g(EciesParameters.Variant.b).c(AesCtrHmacAeadParameters.b().b(16).d(32).f(16).e(16).c(AesCtrHmacAeadParameters.HashType.d).g(AesCtrHmacAeadParameters.Variant.d).a()).a();
        }
    });

    private PredefinedHybridParameters() {
    }
}
