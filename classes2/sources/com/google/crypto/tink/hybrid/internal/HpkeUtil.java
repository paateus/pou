package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.av3;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HpkeUtil {
    public static final byte[] a = c(1, 0);
    public static final byte[] b = c(1, 2);
    public static final byte[] c = c(2, 32);
    public static final byte[] d = c(2, 16);
    public static final byte[] e = c(2, 17);
    public static final byte[] f = c(2, 18);
    public static final byte[] g = c(2, 1);
    public static final byte[] h = c(2, 2);
    public static final byte[] i = c(2, 3);
    public static final byte[] j = c(2, 1);
    public static final byte[] k = c(2, 2);
    public static final byte[] l = c(2, 3);
    public static final byte[] m = new byte[0];
    public static final byte[] n;
    public static final byte[] o;
    public static final byte[] p;

    static {
        Charset charset = Util.a;
        n = "KEM".getBytes(charset);
        o = "HPKE".getBytes(charset);
        p = "HPKE-v1".getBytes(charset);
    }

    private HpkeUtil() {
    }

    public static int a(HpkeParameters.KemId kemId) throws GeneralSecurityException {
        if (kemId == HpkeParameters.KemId.f || kemId == HpkeParameters.KemId.c) {
            return 32;
        }
        if (kemId == HpkeParameters.KemId.d) {
            return 48;
        }
        if (kemId == HpkeParameters.KemId.e) {
            return 66;
        }
        av3.a("Unrecognized HPKE KEM identifier");
        return 0;
    }

    public static int b(HpkeParameters.KemId kemId) throws GeneralSecurityException {
        if (kemId == HpkeParameters.KemId.f) {
            return 32;
        }
        if (kemId == HpkeParameters.KemId.c) {
            return 65;
        }
        if (kemId == HpkeParameters.KemId.d) {
            return 97;
        }
        if (kemId == HpkeParameters.KemId.e) {
            return Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE;
        }
        av3.a("Unrecognized HPKE KEM identifier");
        return 0;
    }

    public static byte[] c(int i2, int i3) {
        if (i2 > 4 || i2 < 0) {
            kn.a("capacity must be between 0 and 4");
            return null;
        }
        if (i3 < 0 || (i2 < 4 && i3 >= (1 << (i2 * 8)))) {
            kn.a("value too large");
            return null;
        }
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) ((i3 >> (((i2 - i4) - 1) * 8)) & 255);
        }
        return bArr;
    }

    public static EllipticCurves.CurveType d(HpkeParameters.KemId kemId) throws GeneralSecurityException {
        if (kemId == HpkeParameters.KemId.c) {
            return EllipticCurves.CurveType.NIST_P256;
        }
        if (kemId == HpkeParameters.KemId.d) {
            return EllipticCurves.CurveType.NIST_P384;
        }
        if (kemId == HpkeParameters.KemId.e) {
            return EllipticCurves.CurveType.NIST_P521;
        }
        av3.a("Unrecognized NIST HPKE KEM identifier");
        return null;
    }
}
