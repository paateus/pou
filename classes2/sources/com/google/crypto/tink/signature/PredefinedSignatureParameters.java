package com.google.crypto.tink.signature;

import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.MlDsaParameters;
import com.google.crypto.tink.signature.PredefinedSignatureParameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.protobuf.CodedOutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PredefinedSignatureParameters {
    public static final EcdsaParameters a = (EcdsaParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: ov1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return EcdsaParameters.b().c(EcdsaParameters.HashType.b).b(EcdsaParameters.CurveType.c).d(EcdsaParameters.SignatureEncoding.c).e(EcdsaParameters.Variant.b).a();
        }
    });
    public static final EcdsaParameters b = (EcdsaParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: zv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return EcdsaParameters.b().c(EcdsaParameters.HashType.d).b(EcdsaParameters.CurveType.d).d(EcdsaParameters.SignatureEncoding.c).e(EcdsaParameters.Variant.b).a();
        }
    });
    public static final EcdsaParameters c = (EcdsaParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: aw1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return EcdsaParameters.b().c(EcdsaParameters.HashType.d).b(EcdsaParameters.CurveType.e).d(EcdsaParameters.SignatureEncoding.c).e(EcdsaParameters.Variant.b).a();
        }
    });
    public static final EcdsaParameters d = (EcdsaParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: bw1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return EcdsaParameters.b().d(EcdsaParameters.SignatureEncoding.b).b(EcdsaParameters.CurveType.c).c(EcdsaParameters.HashType.b).e(EcdsaParameters.Variant.b).a();
        }
    });
    public static final EcdsaParameters e = (EcdsaParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: cw1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return EcdsaParameters.b().d(EcdsaParameters.SignatureEncoding.b).b(EcdsaParameters.CurveType.d).c(EcdsaParameters.HashType.d).e(EcdsaParameters.Variant.b).a();
        }
    });
    public static final EcdsaParameters f = (EcdsaParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: pv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return EcdsaParameters.b().d(EcdsaParameters.SignatureEncoding.b).b(EcdsaParameters.CurveType.c).c(EcdsaParameters.HashType.b).e(EcdsaParameters.Variant.e).a();
        }
    });
    public static final EcdsaParameters g = (EcdsaParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: qv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return EcdsaParameters.b().c(EcdsaParameters.HashType.d).b(EcdsaParameters.CurveType.e).d(EcdsaParameters.SignatureEncoding.b).e(EcdsaParameters.Variant.b).a();
        }
    });
    public static final Ed25519Parameters h = (Ed25519Parameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: rv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return Ed25519Parameters.b(Ed25519Parameters.Variant.b);
        }
    });
    public static final Ed25519Parameters i = (Ed25519Parameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: sv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return Ed25519Parameters.b(Ed25519Parameters.Variant.e);
        }
    });
    public static final RsaSsaPkcs1Parameters j = (RsaSsaPkcs1Parameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: tv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return RsaSsaPkcs1Parameters.b().b(RsaSsaPkcs1Parameters.HashType.b).c(3072).d(RsaSsaPkcs1Parameters.e).e(RsaSsaPkcs1Parameters.Variant.b).a();
        }
    });
    public static final RsaSsaPkcs1Parameters k = (RsaSsaPkcs1Parameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: uv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return RsaSsaPkcs1Parameters.b().b(RsaSsaPkcs1Parameters.HashType.b).c(3072).d(RsaSsaPkcs1Parameters.e).e(RsaSsaPkcs1Parameters.Variant.e).a();
        }
    });
    public static final RsaSsaPkcs1Parameters l = (RsaSsaPkcs1Parameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: vv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return RsaSsaPkcs1Parameters.b().b(RsaSsaPkcs1Parameters.HashType.d).c(CodedOutputStream.DEFAULT_BUFFER_SIZE).d(RsaSsaPkcs1Parameters.e).e(RsaSsaPkcs1Parameters.Variant.b).a();
        }
    });
    public static final RsaSsaPssParameters m = (RsaSsaPssParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: wv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return PredefinedSignatureParameters.h();
        }
    });
    public static final RsaSsaPssParameters n = (RsaSsaPssParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: xv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return PredefinedSignatureParameters.m();
        }
    });
    public static final MlDsaParameters o = (MlDsaParameters) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: yv1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return MlDsaParameters.b(MlDsaParameters.MlDsaInstance.b, MlDsaParameters.Variant.b);
        }
    });

    private PredefinedSignatureParameters() {
    }

    public static /* synthetic */ RsaSsaPssParameters h() {
        RsaSsaPssParameters.Builder builderB = RsaSsaPssParameters.b();
        RsaSsaPssParameters.HashType hashType = RsaSsaPssParameters.HashType.b;
        return builderB.f(hashType).b(hashType).e(32).c(3072).d(RsaSsaPssParameters.g).g(RsaSsaPssParameters.Variant.b).a();
    }

    public static /* synthetic */ RsaSsaPssParameters m() {
        RsaSsaPssParameters.Builder builderB = RsaSsaPssParameters.b();
        RsaSsaPssParameters.HashType hashType = RsaSsaPssParameters.HashType.d;
        return builderB.f(hashType).b(hashType).e(64).c(CodedOutputStream.DEFAULT_BUFFER_SIZE).d(RsaSsaPssParameters.g).g(RsaSsaPssParameters.Variant.b).a();
    }
}
