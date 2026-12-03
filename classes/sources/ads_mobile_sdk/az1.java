package ads_mobile_sdk;

import android.app.Activity;
import android.view.ViewGroup;
import android.view.Window;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class az1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ bz1 b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ n53 d;
    public final /* synthetic */ Activity e;
    public final /* synthetic */ Window f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az1(bz1 bz1Var, ViewGroup viewGroup, n53 n53Var, Activity activity, Window window, r10 r10Var) {
        super(2, r10Var);
        this.b = bz1Var;
        this.c = viewGroup;
        this.d = n53Var;
        this.e = activity;
        this.f = window;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new az1(this.b, this.c, this.d, this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            bz1 bz1Var = this.b;
            ViewGroup viewGroup = this.c;
            n53 n53Var = this.d;
            Activity activity = this.e;
            Window window = this.f;
            window.getClass();
            bz1 bz1Var2 = this.b;
            r31 r31Var = bz1Var2.h;
            h41 h41Var = bz1Var2.g;
            this.a = 1;
            if (bz1Var.a(viewGroup, n53Var, activity, window, r31Var, h41Var, this) == objF) {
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
