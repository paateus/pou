package com.google.crypto.tink.subtle;

import com.google.crypto.tink.HybridDecrypt;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.hybrid.EciesPrivateKey;
import com.google.crypto.tink.hybrid.internal.EciesDemHelper;
import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.google.crypto.tink.subtle.EllipticCurves;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPrivateKey;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EciesAeadHkdfHybridDecrypt implements HybridDecrypt {
    public final ECPrivateKey a;
    public final EciesHkdfRecipientKem b;
    public final String c;
    public final byte[] d;
    public final EllipticCurves.PointFormatType e;
    public final EciesDemHelper.Dem f;
    public final byte[] g;

    public EciesAeadHkdfHybridDecrypt(ECPrivateKey eCPrivateKey, byte[] bArr, String str, EllipticCurves.PointFormatType pointFormatType, EciesDemHelper.Dem dem, byte[] bArr2) {
        this.a = eCPrivateKey;
        this.b = new EciesHkdfRecipientKem(eCPrivateKey);
        this.d = bArr;
        this.c = str;
        this.e = pointFormatType;
        this.f = dem;
        this.g = bArr2;
    }

    public static HybridDecrypt a(EciesPrivateKey eciesPrivateKey) throws NoSuchAlgorithmException {
        ECPrivateKey eCPrivateKeyJ = EllipticCurves.j((EllipticCurves.CurveType) EciesAeadHkdfHybridEncrypt.g.c(eciesPrivateKey.b().e()), BigIntegerEncoding.b(eciesPrivateKey.h().b(InsecureSecretKeyAccess.a())));
        byte[] bArrD = new byte[0];
        if (eciesPrivateKey.b().i() != null) {
            bArrD = eciesPrivateKey.b().i().d();
        }
        return new EciesAeadHkdfHybridDecrypt(eCPrivateKeyJ, bArrD, EciesAeadHkdfHybridEncrypt.b(eciesPrivateKey.b().g()), (EllipticCurves.PointFormatType) EciesAeadHkdfHybridEncrypt.h.c(eciesPrivateKey.b().h()), EciesDemHelper.a(eciesPrivateKey.b()), eciesPrivateKey.c().d());
    }
}
