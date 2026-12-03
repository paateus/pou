package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.av3;
import defpackage.h31;
import defpackage.i71;
import defpackage.jq0;
import defpackage.mw0;
import java.security.GeneralSecurityException;
import java.security.spec.EllipticCurve;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class HpkePublicKey extends HybridPublicKey {
    public final HpkeParameters a;
    public final Bytes b;
    public final Bytes c;
    public final Integer d;

    public HpkePublicKey(HpkeParameters hpkeParameters, Bytes bytes, Bytes bytes2, Integer num) {
        this.a = hpkeParameters;
        this.b = bytes;
        this.c = bytes2;
        this.d = num;
    }

    public static HpkePublicKey e(HpkeParameters hpkeParameters, Bytes bytes, Integer num) throws GeneralSecurityException {
        k(hpkeParameters.f(), num);
        l(hpkeParameters.e(), bytes);
        return new HpkePublicKey(hpkeParameters, bytes, f(hpkeParameters.f(), num), num);
    }

    public static Bytes f(HpkeParameters.Variant variant, Integer num) {
        if (variant == HpkeParameters.Variant.d) {
            return OutputPrefixUtil.a;
        }
        if (num == null) {
            h31.a("idRequirement must be non-null for HpkeParameters.Variant ", variant);
            return null;
        }
        if (variant == HpkeParameters.Variant.c) {
            return OutputPrefixUtil.a(num.intValue());
        }
        if (variant == HpkeParameters.Variant.b) {
            return OutputPrefixUtil.b(num.intValue());
        }
        h31.a("Unknown HpkeParameters.Variant: ", variant);
        return null;
    }

    public static EllipticCurve g(HpkeParameters.KemId kemId) {
        if (kemId == HpkeParameters.KemId.c) {
            return EllipticCurves.m().getCurve();
        }
        if (kemId == HpkeParameters.KemId.d) {
            return EllipticCurves.n().getCurve();
        }
        if (kemId == HpkeParameters.KemId.e) {
            return EllipticCurves.o().getCurve();
        }
        jq0.a("Unable to determine NIST curve type for ", kemId);
        return null;
    }

    private static boolean j(HpkeParameters.KemId kemId) {
        return kemId == HpkeParameters.KemId.c || kemId == HpkeParameters.KemId.d || kemId == HpkeParameters.KemId.e;
    }

    public static void k(HpkeParameters.Variant variant, Integer num) throws GeneralSecurityException {
        HpkeParameters.Variant variant2 = HpkeParameters.Variant.d;
        if (!variant.equals(variant2) && num == null) {
            mw0.a("'idRequirement' must be non-null for ", variant, " variant.");
        } else if (variant == variant2 && num != null) {
            av3.a("'idRequirement' must be null for NO_PREFIX variant.");
        }
    }

    public static void l(HpkeParameters.KemId kemId, Bytes bytes) throws GeneralSecurityException {
        m(kemId, bytes);
        n(kemId, bytes);
    }

    public static void m(HpkeParameters.KemId kemId, Bytes bytes) throws GeneralSecurityException {
        int iC = bytes.c();
        String str = "Encoded public key byte length for " + kemId + " must be %d, not " + iC;
        if (kemId == HpkeParameters.KemId.c) {
            if (iC != 65) {
                throw new GeneralSecurityException(String.format(str, 65));
            }
            return;
        }
        if (kemId == HpkeParameters.KemId.d) {
            if (iC != 97) {
                throw new GeneralSecurityException(String.format(str, 97));
            }
        } else if (kemId == HpkeParameters.KemId.e) {
            if (iC != 133) {
                throw new GeneralSecurityException(String.format(str, Integer.valueOf(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE)));
            }
        } else if (kemId != HpkeParameters.KemId.f) {
            i71.a("Unable to validate public key length for ", kemId);
        } else if (iC != 32) {
            throw new GeneralSecurityException(String.format(str, 32));
        }
    }

    public static void n(HpkeParameters.KemId kemId, Bytes bytes) throws GeneralSecurityException {
        if (j(kemId)) {
            EllipticCurve ellipticCurveG = g(kemId);
            EllipticCurvesUtil.b(EllipticCurves.s(ellipticCurveG, EllipticCurves.PointFormatType.UNCOMPRESSED, bytes.d()), ellipticCurveG);
        }
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.d;
    }

    @Override // com.google.crypto.tink.hybrid.HybridPublicKey
    public Bytes c() {
        return this.c;
    }

    @Override // com.google.crypto.tink.hybrid.HybridPublicKey
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public HpkeParameters b() {
        return this.a;
    }

    public Bytes i() {
        return this.b;
    }
}
