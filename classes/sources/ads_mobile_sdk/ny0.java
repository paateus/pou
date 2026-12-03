package ads_mobile_sdk;

import android.view.View;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ny0 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ yy0 b;
    public final /* synthetic */ View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny0(yy0 yy0Var, View view, r10 r10Var) {
        super(2, r10Var);
        this.b = yy0Var;
        this.c = view;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ny0(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ny0(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            yy0 yy0Var = this.b;
            View view = this.c;
            this.a = 1;
            if (yy0Var.a(view, (r10) this) == objF) {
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
