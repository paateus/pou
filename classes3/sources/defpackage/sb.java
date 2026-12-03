package defpackage;

import android.util.Log;
import java.util.Collection;
import org.chromium.net.CronetException;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlResponseInfo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class sb extends w22 {
    public static final String g = w22.class.getSimpleName();
    public static boolean h;

    public sb(String str, Collection collection, RequestFinishedInfo.Metrics metrics, int i, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        super(str, collection, metrics, i, urlResponseInfo, cronetException);
    }

    public static void a(cb cbVar, String str, Collection collection, y23 y23Var, int i, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        cbVar.g(new sb(str, collection, u30.a(), i, urlResponseInfo, cronetException), y23Var);
    }

    @Override // defpackage.w22, org.chromium.net.RequestFinishedInfo
    public RequestFinishedInfo.Metrics getMetrics() {
        if (!h) {
            Log.i(g, "RequestFinishedInfo.getMetrics() is unsupported when HttpEngineNativeProvider is used. The Metrics object will return null values.");
            h = true;
        }
        return super.getMetrics();
    }
}
