package ads_mobile_sdk;

import java.security.cert.X509Certificate;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zj extends ak {
    public final byte[] b;

    public zj(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.b = bArr;
    }

    public final byte[] getEncoded() {
        return this.b;
    }
}
