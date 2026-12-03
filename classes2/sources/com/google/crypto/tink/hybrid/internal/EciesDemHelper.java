package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.aead.AesCtrHmacAeadParameters;
import com.google.crypto.tink.aead.AesGcmParameters;
import com.google.crypto.tink.daead.AesSivParameters;
import com.google.crypto.tink.hybrid.EciesParameters;
import defpackage.av3;
import defpackage.i71;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EciesDemHelper {
    public static final byte[] a = new byte[0];

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class AesCtrHmacDem implements Dem {
        public final AesCtrHmacAeadParameters a;
        public final int b;

        public AesCtrHmacDem(AesCtrHmacAeadParameters aesCtrHmacAeadParameters) {
            this.a = aesCtrHmacAeadParameters;
            this.b = aesCtrHmacAeadParameters.c() + aesCtrHmacAeadParameters.e();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class AesGcmDem implements Dem {
        public final int a;

        public AesGcmDem(AesGcmParameters aesGcmParameters) throws GeneralSecurityException {
            if (aesGcmParameters.c() != 12) {
                av3.a("invalid IV size");
                throw null;
            }
            if (aesGcmParameters.e() != 16) {
                av3.a("invalid tag size");
                throw null;
            }
            if (aesGcmParameters.f() == AesGcmParameters.Variant.d) {
                this.a = aesGcmParameters.d();
            } else {
                av3.a("invalid variant");
                throw null;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class AesSivDem implements Dem {
        public final AesSivParameters a;
        public final int b;

        public AesSivDem(AesSivParameters aesSivParameters) {
            this.a = aesSivParameters;
            this.b = aesSivParameters.c();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface Dem {
    }

    private EciesDemHelper() {
    }

    public static Dem a(EciesParameters eciesParameters) throws GeneralSecurityException {
        Parameters parametersF = eciesParameters.f();
        if (parametersF instanceof AesGcmParameters) {
            return new AesGcmDem((AesGcmParameters) parametersF);
        }
        if (parametersF instanceof AesCtrHmacAeadParameters) {
            return new AesCtrHmacDem((AesCtrHmacAeadParameters) parametersF);
        }
        if (parametersF instanceof AesSivParameters) {
            return new AesSivDem((AesSivParameters) parametersF);
        }
        i71.a("Unsupported DEM parameters: ", parametersF);
        return null;
    }
}
