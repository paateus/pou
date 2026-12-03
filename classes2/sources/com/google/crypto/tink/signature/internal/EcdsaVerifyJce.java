package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.EnumTypeProtoConverter;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.signature.EcdsaPublicKey;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.Enums;
import com.google.crypto.tink.subtle.SubtleUtil;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPublicKeySpec;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class EcdsaVerifyJce implements PublicKeyVerify {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility g = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    public static final byte[] h = new byte[0];
    public static final byte[] i = {0};
    public static final EnumTypeProtoConverter j = EnumTypeProtoConverter.a().a(Enums.HashType.SHA256, EcdsaParameters.HashType.b).a(Enums.HashType.SHA384, EcdsaParameters.HashType.c).a(Enums.HashType.SHA512, EcdsaParameters.HashType.d).b();
    public static final EnumTypeProtoConverter k = EnumTypeProtoConverter.a().a(EllipticCurves.EcdsaEncoding.IEEE_P1363, EcdsaParameters.SignatureEncoding.b).a(EllipticCurves.EcdsaEncoding.DER, EcdsaParameters.SignatureEncoding.c).b();
    public static final EnumTypeProtoConverter l = EnumTypeProtoConverter.a().a(EllipticCurves.CurveType.NIST_P256, EcdsaParameters.CurveType.c).a(EllipticCurves.CurveType.NIST_P384, EcdsaParameters.CurveType.d).a(EllipticCurves.CurveType.NIST_P521, EcdsaParameters.CurveType.e).b();
    public final ECPublicKey a;
    public final String b;
    public final EllipticCurves.EcdsaEncoding c;
    public final byte[] d;
    public final byte[] e;
    public final Provider f;

    public EcdsaVerifyJce(ECPublicKey eCPublicKey, Enums.HashType hashType, EllipticCurves.EcdsaEncoding ecdsaEncoding, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!g.e()) {
            av3.a("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
            throw null;
        }
        this.b = SubtleUtil.g(hashType);
        this.a = eCPublicKey;
        this.c = ecdsaEncoding;
        this.d = bArr;
        this.e = bArr2;
        this.f = provider;
    }

    public static PublicKeyVerify b(EcdsaPublicKey ecdsaPublicKey) {
        return c(ecdsaPublicKey, ConscryptUtil.a());
    }

    public static PublicKeyVerify c(EcdsaPublicKey ecdsaPublicKey, Provider provider) {
        return new EcdsaVerifyJce((ECPublicKey) (provider != null ? KeyFactory.getInstance("EC", provider) : (KeyFactory) EngineFactory.h.a("EC")).generatePublic(new ECPublicKeySpec(ecdsaPublicKey.g(), EllipticCurves.i((EllipticCurves.CurveType) l.c(ecdsaPublicKey.b().c())))), (Enums.HashType) j.c(ecdsaPublicKey.b().d()), (EllipticCurves.EcdsaEncoding) k.c(ecdsaPublicKey.b().e()), ecdsaPublicKey.c().d(), ecdsaPublicKey.b().f().equals(EcdsaParameters.Variant.d) ? i : h, provider);
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.d;
        if (bArr3.length == 0) {
            e(bArr, bArr2);
        } else if (Util.e(bArr3, bArr)) {
            e(Arrays.copyOfRange(bArr, this.d.length, bArr.length), bArr2);
        } else {
            av3.a("Invalid signature (output prefix mismatch)");
        }
    }

    public final Signature d(String str) {
        Provider provider = this.f;
        return provider != null ? Signature.getInstance(str, provider) : (Signature) EngineFactory.d.a(str);
    }

    public final void e(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        boolean zVerify;
        if (this.c == EllipticCurves.EcdsaEncoding.IEEE_P1363) {
            if (bArr.length != EllipticCurves.f(this.a.getParams().getCurve()) * 2) {
                av3.a("Invalid signature");
                return;
            }
            bArr = EllipticCurves.d(bArr);
        }
        if (!EllipticCurves.q(bArr)) {
            av3.a("Invalid signature");
            return;
        }
        Signature signatureD = d(this.b);
        signatureD.initVerify(this.a);
        signatureD.update(bArr2);
        byte[] bArr3 = this.e;
        if (bArr3.length > 0) {
            signatureD.update(bArr3);
        }
        try {
            zVerify = signatureD.verify(bArr);
        } catch (RuntimeException unused) {
            zVerify = false;
        }
        if (zVerify) {
            return;
        }
        av3.a("Invalid signature");
    }
}
