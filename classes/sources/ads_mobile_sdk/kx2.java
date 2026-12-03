package ads_mobile_sdk;

import defpackage.bg4;
import defpackage.wm3;
import defpackage.y74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kx2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ wm3 b;
    public final /* synthetic */ y74 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx2(wm3 wm3Var, y74 y74Var, r10 r10Var) {
        super(2, r10Var);
        this.b = wm3Var;
        this.c = y74Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new kx2(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new kx2(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            wm3 wm3Var = this.b;
            bg4 bg4Var = (bg4) ((rx2) this.c).a;
            this.a = 1;
            if (wm3Var.a(bg4Var, this) == objF) {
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
