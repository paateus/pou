package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import com.google.gson.JsonObject;
import defpackage.hg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ix1 {
    public final Context a;
    public final f0 b;
    public final ao0 c;

    public ix1(Context context, f0 f0Var, ao0 ao0Var) {
        context.getClass();
        f0Var.getClass();
        ao0Var.getClass();
        this.a = context;
        this.b = f0Var;
        this.c = ao0Var;
    }

    public final Object a(r31 r31Var, r10 r10Var) {
        Context contextC = this.c.c(this.a);
        Display displayA = this.c.a(this.a);
        if (displayA == null) {
            f01.b("Unable to get Display in MraidAfmaDispatcher", null);
            return j03.a;
        }
        int rotation = displayA.getRotation();
        DisplayMetrics displayMetricsD = hg4.d(contextC);
        float f = displayMetricsD.density;
        int i = displayMetricsD.widthPixels;
        contextC.getClass();
        contextC.getClass();
        DisplayMetrics displayMetrics = contextC.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        int iD = dd1.d(i / displayMetrics.density);
        float f2 = displayMetricsD.heightPixels;
        DisplayMetrics displayMetrics2 = contextC.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        int iD2 = dd1.d(f2 / displayMetrics2.density);
        Activity activityG = this.b.g();
        defpackage.lo1 lo1VarF = activityG != null ? hg4.f(activityG) : new defpackage.lo1(fn.c(iD), fn.c(iD2));
        int iIntValue = ((Number) lo1VarF.a()).intValue();
        int iIntValue2 = ((Number) lo1VarF.b()).intValue();
        JsonObject jsonObject = new JsonObject();
        jsonObject.z("width", fn.c(iD));
        jsonObject.z("height", fn.c(iD2));
        jsonObject.z("maxSizeWidth", fn.c(iIntValue));
        jsonObject.z("maxSizeHeight", fn.c(iIntValue2));
        jsonObject.z("density", fn.b(f));
        jsonObject.z("rotation", fn.c(rotation));
        Object objA = r31Var.a(jsonObject, "onScreenInfoChanged", r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    public static Object a(r31 r31Var, String str, String str2, r10 r10Var) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.B("action", str2);
        jsonObject.B("message", str);
        Object objA = r31Var.a(jsonObject, "onError", r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    public static Object a(r31 r31Var, int i, int i2, int i3, int i4, xy1 xy1Var) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.z("x", fn.c(i));
        jsonObject.z("y", fn.c(i2));
        jsonObject.z("width", fn.c(i3));
        jsonObject.z("height", fn.c(i4));
        Object objA = r31Var.a(jsonObject, "onSizeChanged", xy1Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    public static Object a(r31 r31Var, String str, s10 s10Var) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.B("state", str);
        Object objA = r31Var.a(jsonObject, "onStateChanged", s10Var);
        return objA == xz0.f() ? objA : j03.a;
    }
}
