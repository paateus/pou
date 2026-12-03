package ads_mobile_sdk;

import android.content.Intent;
import android.net.Uri;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hy1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ jy1 b;
    public final /* synthetic */ r31 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy1(jy1 jy1Var, r31 r31Var, r10 r10Var) {
        super(2, r10Var);
        this.b = jy1Var;
        this.c = r31Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new hy1(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new hy1(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            jy1 jy1Var = this.b;
            r31 r31Var = this.c;
            this.a = 1;
            an0 an0Var = jy1Var.f;
            an0Var.getClass();
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("sms:"));
            boolean zA = an0Var.a(intent);
            an0 an0Var2 = jy1Var.f;
            an0Var2.getClass();
            Intent intent2 = new Intent("android.intent.action.DIAL");
            intent2.setData(Uri.parse("tel:"));
            boolean zA2 = an0Var2.a(intent2);
            an0 an0Var3 = jy1Var.f;
            an0Var3.getClass();
            Intent type = new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event");
            type.getClass();
            boolean zA3 = an0Var3.a(type);
            boolean zI = jy1Var.f.i();
            jy1Var.c.getClass();
            JsonObject jsonObject = new JsonObject();
            jsonObject.y("sms", fn.a(zA));
            jsonObject.y("tel", fn.a(zA2));
            jsonObject.y("calendar", fn.a(zA3));
            jsonObject.y("storePicture", fn.a(zI));
            jsonObject.y("inlineVideo", fn.a(true));
            Object objA = r31Var.a(jsonObject, "onDeviceFeaturesReceived", this);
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
