package ads_mobile_sdk;

import android.os.Build;
import defpackage.fe4;
import defpackage.og3;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jy3 {
    public static final byte[] a = {61, 122, 18, 35, 1, -102, -93, -99, -98, -96, -29, 67, 106, -73, -64, -119, 107, -5, 79, -74, 121, -12, -34, 95, -25, -62, 63, 50, 108, -113, -103, 74};
    public static final byte[] b = {-110, -13, -34, 70, -83, 43, 97, 21, -44, 16, -54, -125, -28, -57, -125, -127, -7, 17, 102, -69, 116, -121, -79, 43, -13, 120, 58, 55, -29, -108, 95, 83};

    public static boolean a(File file) {
        try {
            X509Certificate[][] x509CertificateArrI = og3.i(file.getAbsolutePath());
            if (x509CertificateArrI.length == 1) {
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(x509CertificateArrI[0][0].getEncoded());
                return Arrays.equals(a, bArrDigest) || (!"user".equals(Build.TYPE) && Arrays.equals(b, bArrDigest));
            }
            av3.a("APK has more than one signature.");
            return false;
        } catch (fe4 e) {
            bv3.a("Package is not signed", e);
            return false;
        } catch (IOException e2) {
            e = e2;
            bv3.a("Failed to verify signatures", e);
            return false;
        } catch (RuntimeException e3) {
            e = e3;
            bv3.a("Failed to verify signatures", e);
            return false;
        }
    }
}
