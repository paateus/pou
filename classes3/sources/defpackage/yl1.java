package defpackage;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class yl1 implements HostnameVerifier {
    public static final yl1 a = new yl1();

    public final List a(X509Certificate x509Certificate) throws CertificateParsingException {
        x509Certificate.getClass();
        return bw.i0(c(x509Certificate, 7), c(x509Certificate, 2));
    }

    public final String b(String str) {
        if (!d(str)) {
            return str;
        }
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        return lowerCase;
    }

    public final List c(X509Certificate x509Certificate, int i) throws CertificateParsingException {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return tv.l();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && vz0.a(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return tv.l();
        }
    }

    public final boolean d(String str) {
        return str.length() == ((int) f23.b(str, 0, 0, 3, null));
    }

    public final boolean e(String str, X509Certificate x509Certificate) {
        str.getClass();
        x509Certificate.getClass();
        return l23.i(str) ? h(str, x509Certificate) : g(str, x509Certificate);
    }

    public final boolean f(String str, String str2) {
        if (str != null && str.length() != 0 && !as2.L(str, ".", false, 2, (Object) null) && !as2.y(str, "..", false, 2, (Object) null) && str2 != null && str2.length() != 0 && !as2.L(str2, ".", false, 2, (Object) null) && !as2.y(str2, "..", false, 2, (Object) null)) {
            if (!as2.y(str, ".", false, 2, (Object) null)) {
                str = vz0.h(str, ".");
            }
            String str3 = str;
            if (!as2.y(str2, ".", false, 2, (Object) null)) {
                str2 = vz0.h(str2, ".");
            }
            String strB = b(str2);
            if (!es2.R(strB, "*", false, 2, (Object) null)) {
                return vz0.a(str3, strB);
            }
            if (!as2.L(strB, "*.", false, 2, (Object) null) || es2.c0(strB, '*', 1, false, 4, (Object) null) != -1 || str3.length() < strB.length() || vz0.a("*.", strB)) {
                return false;
            }
            String strSubstring = strB.substring(1);
            if (!as2.y(str3, strSubstring, false, 2, (Object) null)) {
                return false;
            }
            int length = str3.length() - strSubstring.length();
            return length <= 0 || es2.i0(str3, '.', length + (-1), false, 4, (Object) null) == -1;
        }
        return false;
    }

    public final boolean g(String str, X509Certificate x509Certificate) throws CertificateParsingException {
        String strB = b(str);
        List listC = c(x509Certificate, 2);
        if ((listC instanceof Collection) && listC.isEmpty()) {
            return false;
        }
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            if (a.f(strB, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final boolean h(String str, X509Certificate x509Certificate) throws CertificateParsingException {
        String strE = aw0.e(str);
        List listC = c(x509Certificate, 7);
        if ((listC instanceof Collection) && listC.isEmpty()) {
            return false;
        }
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            if (vz0.a(strE, aw0.e((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        str.getClass();
        sSLSession.getClass();
        if (!d(str)) {
            return false;
        }
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            if (certificate != null) {
                return e(str, (X509Certificate) certificate);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (SSLException unused) {
            return false;
        }
    }
}
