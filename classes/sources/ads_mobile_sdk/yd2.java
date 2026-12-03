package ads_mobile_sdk;

import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yd2 extends lt2 implements bn0 {
    public Object a;
    public int b;
    public final /* synthetic */ h41 c;
    public final /* synthetic */ je2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd2(je2 je2Var, h41 h41Var, r10 r10Var) {
        super(2, r10Var);
        this.c = h41Var;
        this.d = je2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new yd2(this.d, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        h41 h41Var = this.c;
        return new yd2(this.d, h41Var, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        yd2 yd2Var;
        r31 r31Var;
        defpackage.lv3 lv3Var;
        Object objF = xz0.f();
        int i = this.b;
        if (i == 0) {
            n32.b(obj);
            r31 r31Var2 = this.c.a;
            je2 je2Var = this.d;
            i2 i2Var = je2Var.d;
            dg2 dg2Var = i2Var.T;
            cg2 cg2Var = dg2Var.a;
            xh2 xh2Var = dg2Var.b;
            cg2 cg2Var2 = cg2.a;
            x91 x91Var = cg2Var == cg2Var2 ? x91.b : i2Var.H == e2.e ? x91.e : x91.d;
            l40 l40Var = cg2Var == cg2Var2 ? l40.e : l40.c;
            kd2 kd2Var = je2Var.e;
            xh2 xh2Var2 = xh2.c;
            String str = i2Var.x;
            this.a = r31Var2;
            this.b = 1;
            kd2Var.getClass();
            yd2Var = this;
            obj = kd2.a(kd2Var, r31Var2, xh2Var2, x91Var, l40Var, xh2Var, str, yd2Var);
            if (obj != objF) {
                r31Var = r31Var2;
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lv3Var = (defpackage.lv3) this.a;
            n32.b(obj);
            yd2Var = this;
            yd2Var.d.i = lv3Var;
            return j03.a;
        }
        r31Var = (r31) this.a;
        n32.b(obj);
        yd2Var = this;
        defpackage.lv3 lv3Var2 = (defpackage.lv3) obj;
        if (lv3Var2 == null) {
            return j03.a;
        }
        yd2Var.d.e.a(lv3Var2, yd2Var.c);
        kd2 kd2Var2 = yd2Var.d.e;
        kd2Var2.getClass();
        JsonObject jsonObject = new JsonObject();
        yd2Var.a = lv3Var2;
        yd2Var.b = 2;
        if (r31Var.a(jsonObject, "onSdkLoaded", yd2Var) != objF) {
            lv3Var = lv3Var2;
            yd2Var.d.i = lv3Var;
            return j03.a;
        }
        return objF;
    }
}
