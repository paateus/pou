package defpackage;

import ads_mobile_sdk.i01;
import ads_mobile_sdk.kk1;
import ads_mobile_sdk.m01;
import ads_mobile_sdk.q01;
import ads_mobile_sdk.zt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ne4 {
    public static ja4 a(ja4 ja4Var) throws ok1 {
        String str;
        boolean z;
        String str2;
        List listF0;
        String strR;
        String strR2;
        String strR3;
        ja4Var.getClass();
        if (!(ja4Var instanceof q01)) {
            if (ja4Var instanceof i01) {
                return ja4Var;
            }
            iq3.a();
            return null;
        }
        JsonObject jsonObject = (JsonObject) ((q01) ja4Var).a();
        JsonElement jsonElementE = jsonObject.E("errors");
        String strR4 = jsonElementE != null ? jsonElementE.r() : null;
        JsonElement jsonElementE2 = jsonObject.E("valid");
        if (jsonElementE2 == null || jsonElementE2.g() != 1) {
            return new m01("Error building request URL: " + strR4, kk1.b);
        }
        JsonElement jsonElementE3 = jsonObject.E("url");
        String strR5 = jsonElementE3 != null ? jsonElementE3.r() : null;
        if (strR5 == null) {
            return new m01("BuildAdUrlResult url is null");
        }
        JsonElement jsonElementE4 = jsonObject.E("base_uri");
        String strR6 = jsonElementE4 != null ? jsonElementE4.r() : null;
        JsonElement jsonElementE5 = jsonObject.E("post_parameters");
        String strR7 = jsonElementE5 != null ? jsonElementE5.r() : null;
        JsonElement jsonElementE6 = jsonObject.E("cookies_include");
        if (jsonElementE6 == null || (strR3 = jsonElementE6.r()) == null || vz0.a(strR3, "1") || vz0.a(strR3, "true")) {
            str = strR7;
            z = true;
        } else {
            str = strR7;
            z = false;
        }
        JsonElement jsonElementE7 = jsonObject.E("csrb_errors");
        if (jsonElementE7 == null || (strR2 = jsonElementE7.r()) == null) {
            str2 = ",";
            listF0 = null;
        } else {
            listF0 = es2.F0(strR2, new String[]{","}, false, 0, 6, (Object) null);
            str2 = ",";
        }
        JsonElement jsonElementE8 = jsonObject.E("use_compression");
        boolean z2 = (jsonElementE8 == null || (strR = jsonElementE8.r()) == null || (!vz0.a(strR, "1") && !vz0.a(strR, "true"))) ? false : true;
        JsonElement jsonElementE9 = jsonObject.E("content_type");
        return new q01(new zt(strR4 != null ? es2.F0(strR4, new String[]{str2}, false, 0, 6, (Object) null) : null, strR6, str, z, strR5, null, listF0, z2, jsonElementE9 != null ? jsonElementE9.r() : null));
    }
}
