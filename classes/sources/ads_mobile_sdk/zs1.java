package ads_mobile_sdk;

import android.view.WindowManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zs1 extends lt2 implements bn0 {
    public final /* synthetic */ WindowManager a;
    public final /* synthetic */ r31 b;
    public final /* synthetic */ WindowManager.LayoutParams c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs1(WindowManager windowManager, r31 r31Var, WindowManager.LayoutParams layoutParams, r10 r10Var) {
        super(2, r10Var);
        this.a = windowManager;
        this.b = r31Var;
        this.c = layoutParams;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new zs1(this.a, this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        this.a.updateViewLayout(this.b, this.c);
        return j03.a;
    }
}
