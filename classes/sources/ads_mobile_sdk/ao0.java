package ads_mobile_sdk;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.PowerManager;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import com.google.common.base.Splitter;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ao0 {
    public final f0 a;
    public final ex0 b;
    public final PowerManager c;
    public final KeyguardManager d;

    public ao0(Context context, f0 f0Var, ex0 ex0Var) {
        context.getClass();
        f0Var.getClass();
        ex0Var.getClass();
        this.a = f0Var;
        this.b = ex0Var;
        this.c = (PowerManager) context.getSystemService(PowerManager.class);
        this.d = (KeyguardManager) context.getSystemService(KeyguardManager.class);
    }

    public final boolean a(j53 j53Var, i2 i2Var) {
        j53Var.getClass();
        i2Var.getClass();
        ex0 ex0Var = this.b;
        ex0Var.getClass();
        defpackage.aq3 aq3Var = j53.b;
        List listE = sv.e("native");
        listE.getClass();
        if (((List) ex0Var.a("gads:lock_screen_viewable_formats", listE, yr.g)).contains(j53Var.a)) {
            return true;
        }
        ex0 ex0Var2 = this.b;
        ex0Var2.getClass();
        return ((Boolean) ex0Var2.a("gads:lockscreen_display_allowlist", Boolean.TRUE, yr.b)).booleanValue() && i2Var.B;
    }

    public final WindowManager b(Context context) {
        context.getClass();
        Object systemService = c(context).getSystemService((Class<Object>) WindowManager.class);
        systemService.getClass();
        return (WindowManager) systemService;
    }

    public final Context c(Context context) {
        context.getClass();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            return activity;
        }
        Activity activityG = this.a.g();
        return activityG != null ? activityG : context;
    }

    public final Display a(Context context) {
        context.getClass();
        Context contextC = c(context);
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                return contextC.getDisplay();
            } catch (Exception e) {
                Splitter splitter = f01.a;
                f01.a("Unable to get display: " + e.getMessage(), null, null, 6);
            }
        }
        return this.b(contextC).getDefaultDisplay();
    }

    public final boolean a(View view, boolean z) {
        view.getClass();
        if (this.c.isInteractive() && view.getVisibility() == 0 && view.isShown() && view.getLocalVisibleRect(new Rect()) && view.getGlobalVisibleRect(new Rect())) {
            return z || !this.d.isKeyguardLocked();
        }
        return false;
    }
}
