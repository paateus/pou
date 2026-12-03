package defpackage;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.google.android.gms.ads.RequestConfiguration;
import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f74 {
    public static WebResourceResponse a(List list) {
        if (list.isEmpty()) {
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(new byte[0]));
        }
        StringBuilder sb = new StringBuilder("<!DOCTYPE html><html><head></head><body><p>Warmup page</p>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String path = Uri.parse(str).getPath();
            if (path == null) {
                path = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            if (as2.x(path, ".js", true)) {
                sb.append("<script src=\"" + str + "\"></script>");
            } else if (as2.x(path, ".css", true)) {
                sb.append("<link rel=\"stylesheet\" href=\"" + str + "\">");
            }
        }
        sb.append("</body></html>");
        String string = sb.toString();
        Charset charsetForName = Charset.forName("UTF-8");
        charsetForName.getClass();
        byte[] bytes = string.getBytes(charsetForName);
        bytes.getClass();
        return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(bytes));
    }

    public static boolean b(Uri uri) {
        uri.getClass();
        return as2.z("gmsg", uri.getScheme(), true) && as2.z("mobileads.google.com", uri.getHost(), true);
    }

    public static boolean c(Uri uri) {
        uri.getClass();
        return as2.z(uri.getScheme(), "http", true) || as2.z(uri.getScheme(), "https", true);
    }
}
