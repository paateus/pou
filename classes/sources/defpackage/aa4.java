package defpackage;

import ads_mobile_sdk.ex0;
import ads_mobile_sdk.ss0;
import android.net.Uri;
import java.net.URL;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class aa4 {
    public static final URL a(URL url, ss0 ss0Var, ex0 ex0Var) {
        String strR;
        url.getClass();
        ss0Var.getClass();
        String string = url.toString();
        string.getClass();
        if (ex0Var == null || (strR = ex0Var.R()) == null) {
            strR = "%5Bgw_fbsaeid%5D";
        }
        Uri.Builder builderBuildUpon = Uri.parse(as2.H(string, strR, ss0Var.c, false, 4, (Object) null)).buildUpon();
        builderBuildUpon.appendQueryParameter("gmp_app_id", ss0Var.a);
        builderBuildUpon.appendQueryParameter("fbs_aiid", ss0Var.b);
        if (builderBuildUpon.build().getQueryParameter("fbs_aeid") == null) {
            builderBuildUpon.appendQueryParameter("fbs_aeid", ss0Var.c);
        }
        return new URL(builderBuildUpon.build().toString());
    }
}
