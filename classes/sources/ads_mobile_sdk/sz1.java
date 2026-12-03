package ads_mobile_sdk;

import android.graphics.Rect;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sz1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ tz1 b;
    public final /* synthetic */ r31 c;
    public final /* synthetic */ Rect d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz1(tz1 tz1Var, r31 r31Var, Rect rect, r10 r10Var) {
        super(2, r10Var);
        this.b = tz1Var;
        this.c = r31Var;
        this.d = rect;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new sz1(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ix1 ix1Var = this.b.a;
            r31 r31Var = this.c;
            Rect rect = this.d;
            int i2 = rect.left;
            int i3 = rect.top;
            int iWidth = rect.width();
            int iHeight = this.d.height();
            this.a = 1;
            ix1Var.getClass();
            JsonObject jsonObject = new JsonObject();
            jsonObject.z("x", fn.c(i2));
            jsonObject.z("y", fn.c(i3));
            jsonObject.z("width", fn.c(iWidth));
            jsonObject.z("height", fn.c(iHeight));
            Object objA = r31Var.a(jsonObject, "onDefaultPositionReceived", this);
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
