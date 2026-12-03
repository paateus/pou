package ads_mobile_sdk;

import defpackage.wm3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gx2 extends lt2 implements cn0 {
    public int a;
    public final /* synthetic */ a20 b;
    public final /* synthetic */ wm3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx2(a20 a20Var, wm3 wm3Var, r10 r10Var) {
        super(3, r10Var);
        this.b = a20Var;
        this.c = wm3Var;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new gx2(this.b, this.c, (r10) obj3).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            a20 a20Var = this.b;
            fx2 fx2Var = new fx2(this.c, null);
            this.a = 1;
            if (zn.g(a20Var, fx2Var, this) == objF) {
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
