package defpackage;

import ads_mobile_sdk.bo;
import ads_mobile_sdk.wh1;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class gd4 {
    public static void a(Uri uri) {
        try {
            String queryParameter = uri.getQueryParameter("method");
            if (TextUtils.isEmpty(queryParameter)) {
                uri.toString();
                return;
            }
            if (queryParameter.hashCode() == -1407254715 && queryParameter.equals("attest")) {
                HashMap map = new HashMap();
                for (String str : uri.getQueryParameterNames()) {
                    map.put(str, uri.getQueryParameter(str));
                }
                try {
                    fo3.a(wh1.b.a.getApplicationContext(), (String) map.get("mechanism"), new bo(map));
                } catch (Exception e) {
                    Log.e("OMIDLIB", "Error processing attestation request in OmidNativeUrlHandler", e);
                }
            }
        } catch (Exception e2) {
            Log.e("OMIDLIB", "OmidNativeUrlHandler failed to handle url [" + uri.toString() + "]", e2);
        }
    }
}
