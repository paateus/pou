package com.google.crypto.tink.subtle;

import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.hybrid.EciesParameters;
import com.google.crypto.tink.hybrid.EciesPublicKey;
import com.google.crypto.tink.hybrid.internal.EciesDemHelper;
import com.google.crypto.tink.internal.EnumTypeProtoConverter;
import com.google.crypto.tink.subtle.EllipticCurves;
import defpackage.i71;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EciesAeadHkdfHybridEncrypt implements HybridEncrypt {
    public static final EnumTypeProtoConverter g = EnumTypeProtoConverter.a().a(EllipticCurves.CurveType.NIST_P256, EciesParameters.CurveType.b).a(EllipticCurves.CurveType.NIST_P384, EciesParameters.CurveType.c).a(EllipticCurves.CurveType.NIST_P521, EciesParameters.CurveType.d).b();
    public static final EnumTypeProtoConverter h = EnumTypeProtoConverter.a().a(EllipticCurves.PointFormatType.UNCOMPRESSED, EciesParameters.PointFormat.c).a(EllipticCurves.PointFormatType.COMPRESSED, EciesParameters.PointFormat.b).a(EllipticCurves.PointFormatType.DO_NOT_USE_CRUNCHY_UNCOMPRESSED, EciesParameters.PointFormat.d).b();
    public final EciesHkdfSenderKem a;
    public final String b;
    public final byte[] c;
    public final EllipticCurves.PointFormatType d;
    public final EciesDemHelper.Dem e;
    public final byte[] f;

    public EciesAeadHkdfHybridEncrypt(ECPublicKey eCPublicKey, byte[] bArr, String str, EllipticCurves.PointFormatType pointFormatType, EciesDemHelper.Dem dem, byte[] bArr2) throws GeneralSecurityException {
        EllipticCurves.a(eCPublicKey);
        this.a = new EciesHkdfSenderKem(eCPublicKey);
        this.c = bArr;
        this.b = str;
        this.d = pointFormatType;
        this.e = dem;
        this.f = bArr2;
    }

    public static HybridEncrypt a(EciesPublicKey eciesPublicKey) throws GeneralSecurityException {
        ECPublicKey eCPublicKeyK = EllipticCurves.k((EllipticCurves.CurveType) g.c(eciesPublicKey.b().e()), eciesPublicKey.h().getAffineX().toByteArray(), eciesPublicKey.h().getAffineY().toByteArray());
        byte[] bArrD = new byte[0];
        if (eciesPublicKey.b().i() != null) {
            bArrD = eciesPublicKey.b().i().d();
        }
        return new EciesAeadHkdfHybridEncrypt(eCPublicKeyK, bArrD, b(eciesPublicKey.b().g()), (EllipticCurves.PointFormatType) h.c(eciesPublicKey.b().h()), EciesDemHelper.a(eciesPublicKey.b()), eciesPublicKey.c().d());
    }

    public static final String b(EciesParameters.HashType hashType) throws GeneralSecurityException {
        if (hashType.equals(EciesParameters.HashType.b)) {
            return "HmacSha1";
        }
        if (hashType == EciesParameters.HashType.c) {
            return "HmacSha224";
        }
        if (hashType == EciesParameters.HashType.d) {
            return "HmacSha256";
        }
        if (hashType == EciesParameters.HashType.e) {
            return "HmacSha384";
        }
        if (hashType == EciesParameters.HashType.f) {
            return "HmacSha512";
        }
        i71.a("hash unsupported for EciesAeadHkdf: ", hashType);
        return null;
    }
}
