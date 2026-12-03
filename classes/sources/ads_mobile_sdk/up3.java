package ads_mobile_sdk;

import android.view.View;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class up3 extends lt2 implements bn0 {
    public final /* synthetic */ View a;
    public final /* synthetic */ vp3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up3(View view, vp3 vp3Var, r10 r10Var) {
        super(2, r10Var);
        this.a = view;
        this.b = vp3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new up3(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new up3(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        View view = this.a;
        if (view != null) {
            this.b.i.b(view);
        }
        return j03.a;
    }
}
