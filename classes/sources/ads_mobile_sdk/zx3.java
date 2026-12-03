package ads_mobile_sdk;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.google.gson.JsonObject;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zx3 implements o54 {
    public final Context a;
    public final f0 b;

    public zx3(Context context, f0 f0Var) {
        context.getClass();
        f0Var.getClass();
        this.a = context;
        this.b = f0Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        int iWidth;
        int iHeight;
        WindowMetrics currentWindowMetrics;
        JsonObject jsonObject = new JsonObject();
        int[] iArr = new int[2];
        r31Var.getLocationInWindow(iArr);
        jsonObject.z("xInPixels", fn.c(iArr[0]));
        jsonObject.z("yInPixels", fn.c(iArr[1]));
        Context contextG = this.b.g();
        if (contextG == null) {
            contextG = this.a;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            WindowManager windowManager = (WindowManager) contextG.getSystemService(WindowManager.class);
            if (windowManager == null || (currentWindowMetrics = windowManager.getCurrentWindowMetrics()) == null) {
                return j03.a;
            }
            iWidth = currentWindowMetrics.getBounds().width();
            iHeight = currentWindowMetrics.getBounds().height();
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager2 = (WindowManager) contextG.getSystemService(WindowManager.class);
            Display defaultDisplay = windowManager2 != null ? windowManager2.getDefaultDisplay() : null;
            if (defaultDisplay == null) {
                return j03.a;
            }
            defaultDisplay.getMetrics(displayMetrics);
            iWidth = displayMetrics.widthPixels;
            iHeight = displayMetrics.heightPixels;
        }
        jsonObject.z("windowWidthInPixels", fn.c(iWidth));
        jsonObject.z("windowHeightInPixels", fn.c(iHeight));
        Object objA = r31Var.a(jsonObject, "locationReady", r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_VIEW_LOCATION;
    }
}
