package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.hybrid.EciesParameters;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.h31;
import defpackage.jq0;
import defpackage.mw0;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class EciesPublicKey extends HybridPublicKey {
    public final EciesParameters a;
    public final ECPoint b;
    public final Bytes c;
    public final Bytes d;
    public final Integer e;

    public EciesPublicKey(EciesParameters eciesParameters, ECPoint eCPoint, Bytes bytes, Bytes bytes2, Integer num) {
        this.a = eciesParameters;
        this.b = eCPoint;
        this.c = bytes;
        this.d = bytes2;
        this.e = num;
    }

    public static EciesPublicKey e(EciesParameters eciesParameters, Bytes bytes, Integer num) throws GeneralSecurityException {
        if (!eciesParameters.e().equals(EciesParameters.CurveType.e)) {
            av3.a("createForCurveX25519 may only be called with parameters for curve X25519");
            return null;
        }
        l(eciesParameters.j(), num);
        if (bytes.c() == 32) {
            return new EciesPublicKey(eciesParameters, null, bytes, g(eciesParameters.j(), num), num);
        }
        av3.a("Encoded public point byte length for X25519 curve must be 32");
        return null;
    }

    public static EciesPublicKey f(EciesParameters eciesParameters, ECPoint eCPoint, Integer num) throws GeneralSecurityException {
        if (eciesParameters.e().equals(EciesParameters.CurveType.e)) {
            av3.a("createForNistCurve may only be called with parameters for NIST curve");
            return null;
        }
        l(eciesParameters.j(), num);
        EllipticCurvesUtil.b(eCPoint, i(eciesParameters.e()));
        return new EciesPublicKey(eciesParameters, eCPoint, null, g(eciesParameters.j(), num), num);
    }

    public static Bytes g(EciesParameters.Variant variant, Integer num) {
        if (variant == EciesParameters.Variant.d) {
            return OutputPrefixUtil.a;
        }
        if (num == null) {
            h31.a("idRequirement must be non-null for EciesParameters.Variant: ", variant);
            return null;
        }
        if (variant == EciesParameters.Variant.c) {
            return OutputPrefixUtil.a(num.intValue());
        }
        if (variant == EciesParameters.Variant.b) {
            return OutputPrefixUtil.b(num.intValue());
        }
        h31.a("Unknown EciesParameters.Variant: ", variant);
        return null;
    }

    public static EllipticCurve i(EciesParameters.CurveType curveType) {
        if (curveType == EciesParameters.CurveType.b) {
            return EllipticCurves.m().getCurve();
        }
        if (curveType == EciesParameters.CurveType.c) {
            return EllipticCurves.n().getCurve();
        }
        if (curveType == EciesParameters.CurveType.d) {
            return EllipticCurves.o().getCurve();
        }
        jq0.a("Unable to determine NIST curve type for ", curveType);
        return null;
    }

    public static void l(EciesParameters.Variant variant, Integer num) throws GeneralSecurityException {
        EciesParameters.Variant variant2 = EciesParameters.Variant.d;
        if (!variant.equals(variant2) && num == null) {
            mw0.a("'idRequirement' must be non-null for ", variant, " variant.");
        } else if (variant == variant2 && num != null) {
            av3.a("'idRequirement' must be null for NO_PREFIX variant.");
        }
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.e;
    }

    @Override // com.google.crypto.tink.hybrid.HybridPublicKey
    public Bytes c() {
        return this.d;
    }

    public ECPoint h() {
        return this.b;
    }

    @Override // com.google.crypto.tink.hybrid.HybridPublicKey
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public EciesParameters b() {
        return this.a;
    }

    public Bytes k() {
        return this.c;
    }
}
