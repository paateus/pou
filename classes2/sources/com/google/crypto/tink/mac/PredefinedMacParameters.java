package com.google.crypto.tink.mac;

import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.mac.AesCmacParameters;
import com.google.crypto.tink.mac.HmacParameters;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PredefinedMacParameters {
    public static final HmacParameters a = (HmacParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: fv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return HmacParameters.b().c(32).d(16).e(HmacParameters.Variant.b).b(HmacParameters.HashType.d).a();
        }
    });
    public static final HmacParameters b = (HmacParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: gv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return HmacParameters.b().c(32).d(32).e(HmacParameters.Variant.b).b(HmacParameters.HashType.d).a();
        }
    });
    public static final HmacParameters c = (HmacParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: hv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return HmacParameters.b().c(64).d(32).e(HmacParameters.Variant.b).b(HmacParameters.HashType.f).a();
        }
    });
    public static final HmacParameters d = (HmacParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: iv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return HmacParameters.b().c(64).d(64).e(HmacParameters.Variant.b).b(HmacParameters.HashType.f).a();
        }
    });
    public static final AesCmacParameters e = (AesCmacParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: jv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesCmacParameters.b().b(32).c(16).d(AesCmacParameters.Variant.b).a();
        }
    });

    private PredefinedMacParameters() {
    }
}
