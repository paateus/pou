package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.streamingaead.AesCtrHmacStreamingParameters;
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingParameters;
import com.google.crypto.tink.streamingaead.PredefinedStreamingAeadParameters;
import com.google.protobuf.CodedOutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PredefinedStreamingAeadParameters {
    public static final AesCtrHmacStreamingParameters a = (AesCtrHmacStreamingParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: dw1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return PredefinedStreamingAeadParameters.d();
        }
    });
    public static final AesCtrHmacStreamingParameters b = (AesCtrHmacStreamingParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: ew1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return PredefinedStreamingAeadParameters.e();
        }
    });
    public static final AesCtrHmacStreamingParameters c = (AesCtrHmacStreamingParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: fw1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return PredefinedStreamingAeadParameters.h();
        }
    });
    public static final AesCtrHmacStreamingParameters d = (AesCtrHmacStreamingParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: gw1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return PredefinedStreamingAeadParameters.g();
        }
    });
    public static final AesGcmHkdfStreamingParameters e = (AesGcmHkdfStreamingParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: hw1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesGcmHkdfStreamingParameters.b().e(16).c(16).d(AesGcmHkdfStreamingParameters.HashType.c).b(CodedOutputStream.DEFAULT_BUFFER_SIZE).a();
        }
    });
    public static final AesGcmHkdfStreamingParameters f = (AesGcmHkdfStreamingParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: iw1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesGcmHkdfStreamingParameters.b().e(16).c(16).d(AesGcmHkdfStreamingParameters.HashType.c).b(1048576).a();
        }
    });
    public static final AesGcmHkdfStreamingParameters g = (AesGcmHkdfStreamingParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: jw1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesGcmHkdfStreamingParameters.b().e(32).c(32).d(AesGcmHkdfStreamingParameters.HashType.c).b(CodedOutputStream.DEFAULT_BUFFER_SIZE).a();
        }
    });
    public static final AesGcmHkdfStreamingParameters h = (AesGcmHkdfStreamingParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: kw1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return AesGcmHkdfStreamingParameters.b().e(32).c(32).d(AesGcmHkdfStreamingParameters.HashType.c).b(1048576).a();
        }
    });

    private PredefinedStreamingAeadParameters() {
    }

    public static /* synthetic */ AesCtrHmacStreamingParameters d() {
        AesCtrHmacStreamingParameters.Builder builderC = AesCtrHmacStreamingParameters.b().g(16).c(16);
        AesCtrHmacStreamingParameters.HashType hashType = AesCtrHmacStreamingParameters.HashType.c;
        return builderC.d(hashType).e(hashType).f(32).b(CodedOutputStream.DEFAULT_BUFFER_SIZE).a();
    }

    public static /* synthetic */ AesCtrHmacStreamingParameters e() {
        AesCtrHmacStreamingParameters.Builder builderC = AesCtrHmacStreamingParameters.b().g(16).c(16);
        AesCtrHmacStreamingParameters.HashType hashType = AesCtrHmacStreamingParameters.HashType.c;
        return builderC.d(hashType).e(hashType).f(32).b(1048576).a();
    }

    public static /* synthetic */ AesCtrHmacStreamingParameters g() {
        AesCtrHmacStreamingParameters.Builder builderC = AesCtrHmacStreamingParameters.b().g(32).c(32);
        AesCtrHmacStreamingParameters.HashType hashType = AesCtrHmacStreamingParameters.HashType.c;
        return builderC.d(hashType).e(hashType).f(32).b(1048576).a();
    }

    public static /* synthetic */ AesCtrHmacStreamingParameters h() {
        AesCtrHmacStreamingParameters.Builder builderC = AesCtrHmacStreamingParameters.b().g(32).c(32);
        AesCtrHmacStreamingParameters.HashType hashType = AesCtrHmacStreamingParameters.HashType.c;
        return builderC.d(hashType).e(hashType).f(32).b(CodedOutputStream.DEFAULT_BUFFER_SIZE).a();
    }
}
