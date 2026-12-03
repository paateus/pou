package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import com.google.gson.JsonObject;
import defpackage.hg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gy1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ jy1 b;
    public final /* synthetic */ r31 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy1(jy1 jy1Var, r31 r31Var, r10 r10Var) {
        super(2, r10Var);
        this.b = jy1Var;
        this.c = r31Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new gy1(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new gy1(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            jy1 jy1Var = this.b;
            r31 r31Var = this.c;
            this.a = 1;
            jy1Var.getClass();
            int[] iArr = new int[2];
            r31Var.getLocationOnScreen(iArr);
            Activity activityG = jy1Var.b.g();
            int iIntValue = activityG != null ? ((Number) hg4.b(activityG).c()).intValue() : 0;
            int i2 = iArr[0];
            int i3 = iArr[1] - iIntValue;
            Context context = jy1Var.a;
            int width = r31Var.getWidth();
            context.getClass();
            context.getClass();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            displayMetrics.getClass();
            Integer numC = fn.c(dd1.d(width / displayMetrics.density));
            Context context2 = jy1Var.a;
            int height = r31Var.getHeight();
            context2.getClass();
            context2.getClass();
            DisplayMetrics displayMetrics2 = context2.getResources().getDisplayMetrics();
            displayMetrics2.getClass();
            defpackage.lo1 lo1Var = new defpackage.lo1(numC, fn.c(dd1.d(height / displayMetrics2.density)));
            int iIntValue2 = ((Number) lo1Var.a()).intValue();
            int iIntValue3 = ((Number) lo1Var.b()).intValue();
            jy1Var.c.getClass();
            JsonObject jsonObject = new JsonObject();
            jsonObject.z("x", fn.c(i2));
            jsonObject.z("y", fn.c(i3));
            jsonObject.z("width", fn.c(iIntValue2));
            jsonObject.z("height", fn.c(iIntValue3));
            Object objA = r31Var.a(jsonObject, "onDefaultPositionReceived", this);
            if (objA != xz0.f()) {
                objA = j03.a;
            }
            if (objA != xz0.f()) {
                objA = j03.a;
            }
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
