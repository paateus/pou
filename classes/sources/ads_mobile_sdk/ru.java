package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.gson.JsonObject;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ru implements o54 {
    public final Context a;

    public ru(Context context) {
        context.getClass();
        this.a = context;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            xs3.a("CanOpenAppGmsgHandler not enabled on R+ devices.", null, 6);
            return j03.a;
        }
        String str = (String) map.get("package_name");
        if (str == null || str.length() == 0) {
            xs3.a("Package name missing in canOpenApp GMSG.", null, 6);
            return j03.a;
        }
        PackageManager packageManager = this.a.getPackageManager();
        boolean z = (packageManager != null ? packageManager.getLaunchIntentForPackage(str) : null) != null;
        JsonObject jsonObject = new JsonObject();
        jsonObject.y(str, fn.a(z));
        Object objA = r31Var.a(jsonObject, "openableApp", r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_CAN_OPEN_APP;
    }
}
