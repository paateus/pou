package defpackage;

import ads_mobile_sdk.h41;
import ads_mobile_sdk.i2;
import ads_mobile_sdk.km;
import ads_mobile_sdk.r31;
import ads_mobile_sdk.tk0;
import ads_mobile_sdk.zn3;
import ads_mobile_sdk.zs0;
import android.content.Context;
import android.widget.FrameLayout;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface ge3 {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Object a(ge3 ge3Var, h41 h41Var, i2 i2Var, tk0 tk0Var, r10 r10Var) {
        zs0 zs0Var;
        if (r10Var instanceof zs0) {
            zs0Var = (zs0) r10Var;
            int i = zs0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                zs0Var.f = i - Integer.MIN_VALUE;
            } else {
                zs0Var = new zs0(ge3Var, r10Var);
            }
        }
        Object obj = zs0Var.d;
        Object objF = xz0.f();
        int i2 = zs0Var.f;
        if (i2 == 0) {
            n32.b(obj);
            r31 r31Var = h41Var.a;
            zs0Var.a = h41Var;
            zs0Var.b = i2Var;
            zs0Var.c = tk0Var;
            zs0Var.f = 1;
            ge3Var.getClass();
            JsonObject jsonObject = new JsonObject();
            jsonObject.B("app_muted", String.valueOf(ge3Var.a().d));
            jsonObject.B("app_volume", String.valueOf(ge3Var.a().c));
            Object objA = r31Var.a(jsonObject, "volume", zs0Var);
            if (objA != xz0.f()) {
                objA = j03.a;
            }
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tk0Var = zs0Var.c;
            i2Var = zs0Var.b;
            h41Var = zs0Var.a;
            n32.b(obj);
        }
        h41Var.b = tk0Var;
        if (i2Var.d0) {
            Context context = h41Var.getContext();
            context.getClass();
            zn3 zn3Var = new zn3(context);
            h41Var.addView(zn3Var, new FrameLayout.LayoutParams(-2, -2, 49));
            h41Var.bringChildToFront(zn3Var);
        }
        return j03.a;
    }

    km a();
}
