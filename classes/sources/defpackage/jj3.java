package defpackage;

import ads_mobile_sdk.f01;
import ads_mobile_sdk.r31;
import ads_mobile_sdk.u11;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jj3 implements o54 {
    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("urls");
        if (str == null || str.length() == 0) {
            f01.c("URLs missing in canOpenURLs GMSG.", null);
            return j03.a;
        }
        List<String> listF0 = es2.F0(str, new String[]{","}, false, 0, 6, (Object) null);
        JsonObject jsonObject = new JsonObject();
        PackageManager packageManager = r31Var.getContext().getPackageManager();
        for (String str2 : listF0) {
            List listF02 = es2.F0(str2, new String[]{";"}, false, 2, 2, (Object) null);
            boolean z = false;
            if (packageManager.resolveActivity(new Intent(listF02.size() > 1 ? es2.a1((String) listF02.get(1)).toString() : "android.intent.action.VIEW", Uri.parse(es2.a1((String) listF02.get(0)).toString())), 65536) != null) {
                z = true;
            }
            jsonObject.y(str2, fn.a(z));
        }
        String str3 = (String) map.get("ad_mid");
        if (str3 != null && !es2.f0(str3)) {
            jsonObject.B("ad_mid", str3);
        }
        Object objA = r31Var.a(jsonObject, "openableURLs", r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_CAN_OPEN_URLS;
    }
}
