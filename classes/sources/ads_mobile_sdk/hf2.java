package ads_mobile_sdk;

import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hf2 extends lt2 implements bn0 {
    public defpackage.lv3 a;
    public int b;
    public final /* synthetic */ vf2 c;
    public final /* synthetic */ r31 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ e12 f;
    public final /* synthetic */ x91 g;
    public final /* synthetic */ e12 h;
    public final /* synthetic */ boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf2(vf2 vf2Var, r31 r31Var, String str, e12 e12Var, x91 x91Var, e12 e12Var2, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.c = vf2Var;
        this.d = r31Var;
        this.e = str;
        this.f = e12Var;
        this.g = x91Var;
        this.h = e12Var2;
        this.i = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new hf2(this.c, this.d, this.e, this.f, this.g, this.h, this.i, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        l40 l40Var;
        xh2 xh2Var;
        hf2 hf2Var;
        Object objF = xz0.f();
        int i = this.b;
        if (i == 0) {
            n32.b(obj);
            vf2 vf2Var = this.c;
            kd2 kd2Var = vf2Var.f;
            r31 r31Var = this.d;
            String str = this.e;
            String str2 = vf2Var.e.x;
            Object obj2 = this.f.a;
            if (obj2 == null) {
                vz0.l("creativeType");
                l40Var = null;
            } else {
                l40Var = (l40) obj2;
            }
            x91 x91Var = this.g;
            xh2 xh2Var2 = xh2.c;
            Object obj3 = this.h.a;
            if (obj3 == null) {
                vz0.l("videoEventsOwner");
                xh2Var = null;
            } else {
                xh2Var = (xh2) obj3;
            }
            this.b = 1;
            kd2Var.getClass();
            hf2Var = this;
            obj = kd2.a(kd2Var, r31Var, str, str2, l40Var, x91Var, xh2Var2, xh2Var, hf2Var);
            if (obj != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            defpackage.lv3 lv3Var = this.a;
            n32.b(obj);
            return lv3Var;
        }
        n32.b(obj);
        hf2Var = this;
        defpackage.lv3 lv3Var2 = (defpackage.lv3) obj;
        if (lv3Var2 == null) {
            return null;
        }
        vf2 vf2Var2 = hf2Var.c;
        r31 r31Var2 = hf2Var.d;
        boolean z = hf2Var.i;
        if (vf2Var2.m) {
            vf2Var2.f.a(lv3Var2, r31Var2);
        }
        if (z) {
            kd2 kd2Var2 = vf2Var2.f;
            kd2Var2.getClass();
            JsonObject jsonObject = new JsonObject();
            hf2Var.a = lv3Var2;
            hf2Var.b = 2;
            if (r31Var2.a(jsonObject, "onSdkLoaded", hf2Var) == objF) {
                return objF;
            }
        }
        return lv3Var2;
    }
}
